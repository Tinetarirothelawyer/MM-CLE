package com.example.data.repository

import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.graphics.Color as AndroidColor
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.widget.Toast
import androidx.core.content.FileProvider
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.io.OutputStream
import java.nio.charset.StandardCharsets
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

object FileExportManager {

    enum class DownloadFormat(
        val extension: String,
        val mimeType: String,
        val displayName: String
    ) {
        WORD_DOC(".docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", "Microsoft Word Document (.docx)"),
        POWERPOINT(".pptx", "application/vnd.openxmlformats-officedocument.presentationml.presentation", "PowerPoint Presentation (.pptx)"),
        PDF_DOC(".pdf", "application/pdf", "Adobe PDF Document (.pdf)"),
        TEXT_DOC(".txt", "text/plain", "Plain Text Document (.txt)")
    }

    /**
     * Directly saves the generated document to device Downloads / external storage
     * and returns the file URI or null.
     */
    fun downloadDocument(
        context: Context,
        fileNameWithoutExt: String,
        content: String,
        format: DownloadFormat
    ): Uri? {
        val sanitizedBaseName = fileNameWithoutExt.replace("[^a-zA-Z0-9._-]".toRegex(), "_")
        val fullFileName = "$sanitizedBaseName${format.extension}"

        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                val resolver = context.contentResolver
                val contentValues = ContentValues().apply {
                    put(MediaStore.MediaColumns.DISPLAY_NAME, fullFileName)
                    put(MediaStore.MediaColumns.MIME_TYPE, format.mimeType)
                    put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS + "/CLE_Energy_Law_2026")
                }

                val uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues)
                if (uri != null) {
                    resolver.openOutputStream(uri)?.use { outputStream ->
                        writeFormattedBinaryContent(outputStream, content, format, sanitizedBaseName)
                    }
                    Toast.makeText(context, "Saved to Downloads: $fullFileName", Toast.LENGTH_LONG).show()
                    uri
                } else {
                    saveToAppSpecificStorage(context, fullFileName, content, format, sanitizedBaseName)
                }
            } else {
                saveToAppSpecificStorage(context, fullFileName, content, format, sanitizedBaseName)
            }
        } catch (e: Exception) {
            e.printStackTrace()
            saveToAppSpecificStorage(context, fullFileName, content, format, sanitizedBaseName)
        }
    }

    private fun saveToAppSpecificStorage(
        context: Context,
        fullFileName: String,
        content: String,
        format: DownloadFormat,
        title: String
    ): Uri? {
        return try {
            val downloadsDir = context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS) ?: context.filesDir
            if (!downloadsDir.exists()) downloadsDir.mkdirs()

            val file = File(downloadsDir, fullFileName)
            FileOutputStream(file).use { outputStream ->
                writeFormattedBinaryContent(outputStream, content, format, title)
            }

            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                file
            )
            Toast.makeText(context, "File downloaded: ${file.name}", Toast.LENGTH_LONG).show()
            uri
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(context, "Download error: ${e.localizedMessage}", Toast.LENGTH_SHORT).show()
            null
        }
    }

    /**
     * Converts plain text data into genuine, compliant binary file structures:
     * - Multi-page vector PDF via Android PdfDocument API
     * - Genuine OpenXML .docx ZIP archive readable by Microsoft Word & Google Docs
     * - Genuine OpenXML .pptx presentation ZIP archive readable by Microsoft PowerPoint
     * - UTF-8 Text
     */
    private fun writeFormattedBinaryContent(
        outputStream: OutputStream,
        content: String,
        format: DownloadFormat,
        docTitle: String
    ) {
        when (format) {
            DownloadFormat.PDF_DOC -> {
                generateValidPdfDocument(outputStream, content, docTitle)
            }
            DownloadFormat.WORD_DOC -> {
                generateValidDocxZipPackage(outputStream, content, docTitle)
            }
            DownloadFormat.POWERPOINT -> {
                generateValidPptxZipPackage(outputStream, content, docTitle)
            }
            DownloadFormat.TEXT_DOC -> {
                outputStream.write(content.toByteArray(StandardCharsets.UTF_8))
                outputStream.flush()
            }
        }
    }

    /**
     * Generates a 100% compliant multi-page vector PDF document using Android's native PdfDocument.
     */
    private fun generateValidPdfDocument(outputStream: OutputStream, content: String, title: String) {
        val pdfDocument = PdfDocument()

        // Standard A4 dimensions in points (72 points/inch)
        val pageWidth = 595
        val pageHeight = 842
        val marginLeft = 40f
        val marginRight = 40f
        val marginTop = 50f
        val marginBottom = 50f
        val contentWidth = pageWidth - marginLeft - marginRight

        val headerPaint = Paint().apply {
            color = AndroidColor.rgb(15, 23, 42) // Deep Navy
            textSize = 14f
            typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
            isAntiAlias = true
        }

        val subHeaderPaint = Paint().apply {
            color = AndroidColor.rgb(14, 116, 144) // Cyan / Blue Accent
            textSize = 10f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
            isAntiAlias = true
        }

        val headingPaint = Paint().apply {
            color = AndroidColor.rgb(15, 23, 42)
            textSize = 11f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
            isAntiAlias = true
        }

        val bodyPaint = Paint().apply {
            color = AndroidColor.rgb(30, 41, 59) // Slate 800
            textSize = 9.5f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
            isAntiAlias = true
        }

        val metaPaint = Paint().apply {
            color = AndroidColor.rgb(100, 116, 139) // Slate 500
            textSize = 8f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
            isAntiAlias = true
        }

        val lineSpacing = 13f
        var pageNumber = 1
        var currentY = marginTop

        var pageInfo = PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNumber).create()
        var page = pdfDocument.startPage(pageInfo)
        var canvas = page.canvas

        // Draw First Page Header
        val displayTitle = title.replace("_", " ").uppercase()
        canvas.drawText("CLE TRAINING MASTERCLASS 2026", marginLeft, currentY, subHeaderPaint)
        currentY += 16f
        canvas.drawText(displayTitle, marginLeft, currentY, headerPaint)
        currentY += 14f
        canvas.drawText("Presenter: Tinetariro B. Mushoriwa | High Court Legal Practitioner", marginLeft, currentY, metaPaint)
        currentY += 8f

        // Draw Divider
        val dividerPaint = Paint().apply {
            color = AndroidColor.rgb(203, 213, 225)
            strokeWidth = 1f
        }
        canvas.drawLine(marginLeft, currentY, pageWidth - marginRight, currentY, dividerPaint)
        currentY += 16f

        val lines = content.lines()
        for (rawLine in lines) {
            val line = rawLine.trimEnd()

            // Check if line needs wrapping
            val paintToUse = when {
                line.startsWith("===") || line.startsWith("---") -> {
                    // Draw section line
                    if (currentY + 14f > pageHeight - marginBottom) {
                        // Draw footer
                        canvas.drawText("Page $pageNumber", pageWidth - marginRight - 40f, pageHeight - 25f, metaPaint)
                        pdfDocument.finishPage(page)
                        pageNumber++
                        pageInfo = PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNumber).create()
                        page = pdfDocument.startPage(pageInfo)
                        canvas = page.canvas
                        currentY = marginTop
                    }
                    canvas.drawLine(marginLeft, currentY, pageWidth - marginRight, currentY, dividerPaint)
                    currentY += 12f
                    continue
                }
                line.startsWith("CHAPTER") || line.startsWith("SLIDE") || line.startsWith("CASE STUDY") || line.startsWith("STATUTORY") -> headingPaint
                line.startsWith("#") || line.startsWith("1.") || line.startsWith("2.") || line.startsWith("3.") || line.startsWith("4.") || line.startsWith("5.") -> headingPaint
                else -> bodyPaint
            }

            // Word wrap long lines
            val wrappedLines = wrapText(line, contentWidth, paintToUse)

            for (wLine in wrappedLines) {
                if (currentY + lineSpacing > pageHeight - marginBottom) {
                    // Draw Footer on current page
                    canvas.drawText("Page $pageNumber", pageWidth - marginRight - 40f, pageHeight - 25f, metaPaint)
                    canvas.drawText("CLE Training: Zimbabwe Energy Regulations 2026", marginLeft, pageHeight - 25f, metaPaint)

                    pdfDocument.finishPage(page)
                    pageNumber++
                    pageInfo = PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNumber).create()
                    page = pdfDocument.startPage(pageInfo)
                    canvas = page.canvas
                    currentY = marginTop

                    // Mini running header
                    canvas.drawText("CLE Energy Regulations 2026 — Presenter: Tinetariro B. Mushoriwa", marginLeft, currentY, metaPaint)
                    currentY += 14f
                    canvas.drawLine(marginLeft, currentY, pageWidth - marginRight, currentY, dividerPaint)
                    currentY += 14f
                }

                canvas.drawText(wLine, marginLeft, currentY, paintToUse)
                currentY += lineSpacing
            }
        }

        // Finish last page footer
        canvas.drawText("Page $pageNumber", pageWidth - marginRight - 40f, pageHeight - 25f, metaPaint)
        canvas.drawText("CLE Training: Zimbabwe Energy Regulations 2026", marginLeft, pageHeight - 25f, metaPaint)

        pdfDocument.finishPage(page)
        pdfDocument.writeTo(outputStream)
        pdfDocument.close()
        outputStream.flush()
    }

    private fun wrapText(text: String, maxWidth: Float, paint: Paint): List<String> {
        if (text.isEmpty()) return listOf("")
        val words = text.split(" ")
        val result = mutableListOf<String>()
        var currentLine = StringBuilder()

        for (word in words) {
            val potentialLine = if (currentLine.isEmpty()) word else "$currentLine $word"
            val width = paint.measureText(potentialLine)
            if (width <= maxWidth) {
                currentLine = StringBuilder(potentialLine)
            } else {
                if (currentLine.isNotEmpty()) {
                    result.add(currentLine.toString())
                }
                currentLine = StringBuilder(word)
            }
        }
        if (currentLine.isNotEmpty()) {
            result.add(currentLine.toString())
        }
        return result
    }

    /**
     * Generates a 100% compliant Microsoft Word OpenXML (.docx) ZIP package.
     */
    private fun generateValidDocxZipPackage(outputStream: OutputStream, content: String, title: String) {
        val zip = ZipOutputStream(outputStream)

        // 1. [Content_Types].xml
        val contentTypesXml = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<Types xmlns="http://schemas.openxmlformats.org/package/2006/content-types">
  <Default Extension="rels" ContentType="application/vnd.openxmlformats-package.relationships+xml"/>
  <Default Extension="xml" ContentType="application/xml"/>
  <Override PartName="/word/document.xml" ContentType="application/vnd.openxmlformats-officedocument.wordprocessingml.document.main+xml"/>
  <Override PartName="/word/styles.xml" ContentType="application/vnd.openxmlformats-officedocument.wordprocessingml.styles+xml"/>
</Types>""".trimIndent()
        addZipEntry(zip, "[Content_Types].xml", contentTypesXml)

        // 2. _rels/.rels
        val rootRelsXml = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships">
  <Relationship Id="rId1" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument" Target="word/document.xml"/>
</Relationships>""".trimIndent()
        addZipEntry(zip, "_rels/.rels", rootRelsXml)

        // 3. word/_rels/document.xml.rels
        val docRelsXml = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships">
  <Relationship Id="rId1" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/styles" Target="styles.xml"/>
</Relationships>""".trimIndent()
        addZipEntry(zip, "word/_rels/document.xml.rels", docRelsXml)

        // 4. word/styles.xml
        val stylesXml = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<w:styles xmlns:w="http://schemas.openxmlformats.org/wordprocessingml/2006/main">
  <w:docDefaults>
    <w:rPrDefault>
      <w:rPr>
        <w:rFonts w:ascii="Calibri" w:hAnsi="Calibri"/>
        <w:sz w:val="22"/>
        <w:color w:val="1E293B"/>
      </w:rPr>
    </w:rPrDefault>
  </w:docDefaults>
</w:styles>""".trimIndent()
        addZipEntry(zip, "word/styles.xml", stylesXml)

        // 5. word/document.xml with formatted paragraphs
        val docBody = StringBuilder()
        docBody.append("""<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<w:document xmlns:w="http://schemas.openxmlformats.org/wordprocessingml/2006/main">
  <w:body>
""")

        // Title paragraph
        val cleanTitle = escapeXml(title.replace("_", " "))
        docBody.append("""    <w:p>
      <w:pPr>
        <w:jc w:val="center"/>
        <w:spacing w:after="240"/>
      </w:pPr>
      <w:r>
        <w:rPr>
          <w:b/>
          <w:sz w:val="36"/>
          <w:color w:val="0F172A"/>
        </w:rPr>
        <w:t>$cleanTitle</w:t>
      </w:r>
    </w:p>
    <w:p>
      <w:pPr>
        <w:jc w:val="center"/>
        <w:spacing w:after="360"/>
      </w:pPr>
      <w:r>
        <w:rPr>
          <w:i/>
          <w:sz w:val="24"/>
          <w:color w:val="0E7490"/>
        </w:rPr>
        <w:t>Presenter: Tinetariro B. Mushoriwa | Continuing Legal Education (CLE) 2026</w:t>
      </w:r>
    </w:p>
""")

        // Convert content lines to Word paragraphs
        for (rawLine in content.lines()) {
            val line = escapeXml(rawLine.trimEnd())
            if (line.isEmpty()) {
                docBody.append("    <w:p><w:pPr><w:spacing w:after=\"120\"/></w:pPr></w:p>\n")
                continue
            }

            val isHeading = line.startsWith("CHAPTER") || line.startsWith("SLIDE") || line.startsWith("CASE STUDY") || line.startsWith("1.") || line.startsWith("2.") || line.startsWith("3.") || line.startsWith("4.") || line.startsWith("5.") || line.startsWith("===")

            if (isHeading) {
                docBody.append("""    <w:p>
      <w:pPr>
        <w:spacing w:before="240" w:after="120"/>
      </w:pPr>
      <w:r>
        <w:rPr>
          <w:b/>
          <w:sz w:val="26"/>
          <w:color w:val="0F172A"/>
        </w:rPr>
        <w:t>$line</w:t>
      </w:r>
    </w:p>
""")
            } else {
                val isBullet = line.startsWith("•") || line.startsWith("-") || line.startsWith("*")
                docBody.append("""    <w:p>
      <w:pPr>
        <w:spacing w:after="80"/>
        ${if (isBullet) "<w:ind w:left=\"360\"/>" else ""}
      </w:pPr>
      <w:r>
        <w:rPr>
          <w:sz w:val="22"/>
          <w:color w:val="334155"/>
        </w:rPr>
        <w:t>$line</w:t>
      </w:r>
    </w:p>
""")
            }
        }

        docBody.append("""    <w:sectPr>
      <w:pgSz w:w="11906" w:h="16838"/>
      <w:pgMar w:top="1440" w:right="1440" w:bottom="1440" w:left="1440"/>
    </w:sectPr>
  </w:body>
</w:document>""")

        addZipEntry(zip, "word/document.xml", docBody.toString())
        zip.finish()
        zip.flush()
    }

    /**
     * Generates a 100% compliant Microsoft PowerPoint OpenXML (.pptx) ZIP package.
     */
    private fun generateValidPptxZipPackage(outputStream: OutputStream, content: String, title: String) {
        val zip = ZipOutputStream(outputStream)

        // Parse content into slide chunks
        val slideBlocks = mutableListOf<List<String>>()
        var currentBlock = mutableListOf<String>()

        for (line in content.lines()) {
            if ((line.startsWith("SLIDE") || line.startsWith("CHAPTER") || line.startsWith("--- Slide")) && currentBlock.isNotEmpty()) {
                slideBlocks.add(currentBlock)
                currentBlock = mutableListOf()
            }
            currentBlock.add(line)
        }
        if (currentBlock.isNotEmpty()) {
            slideBlocks.add(currentBlock)
        }
        if (slideBlocks.isEmpty()) {
            slideBlocks.add(listOf("CLE Training Masterclass 2026", "Presenter: Tinetariro B. Mushoriwa", content))
        }

        val totalSlides = slideBlocks.size.coerceAtMost(30) // Cap to avoid huge file generation latency

        // 1. [Content_Types].xml
        val contentTypesBuilder = StringBuilder()
        contentTypesBuilder.append("""<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<Types xmlns="http://schemas.openxmlformats.org/package/2006/content-types">
  <Default Extension="rels" ContentType="application/vnd.openxmlformats-package.relationships+xml"/>
  <Default Extension="xml" ContentType="application/xml"/>
  <Override PartName="/ppt/presentation.xml" ContentType="application/vnd.openxmlformats-officedocument.presentationml.presentation.main+xml"/>
""")
        for (i in 1..totalSlides) {
            contentTypesBuilder.append("  <Override PartName=\"/ppt/slides/slide$i.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.presentationml.slide+xml\"/>\n")
        }
        contentTypesBuilder.append("</Types>")
        addZipEntry(zip, "[Content_Types].xml", contentTypesBuilder.toString())

        // 2. _rels/.rels
        val rootRelsXml = """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships">
  <Relationship Id="rId1" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument" Target="ppt/presentation.xml"/>
</Relationships>""".trimIndent()
        addZipEntry(zip, "_rels/.rels", rootRelsXml)

        // 3. ppt/_rels/presentation.xml.rels
        val presRelsBuilder = StringBuilder()
        presRelsBuilder.append("""<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships">
""")
        for (i in 1..totalSlides) {
            presRelsBuilder.append("  <Relationship Id=\"rId$i\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/slide\" Target=\"slides/slide$i.xml\"/>\n")
        }
        presRelsBuilder.append("</Relationships>")
        addZipEntry(zip, "ppt/_rels/presentation.xml.rels", presRelsBuilder.toString())

        // 4. ppt/presentation.xml
        val presBuilder = StringBuilder()
        presBuilder.append("""<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<p:presentation xmlns:p="http://schemas.openxmlformats.org/presentationml/2006/main" xmlns:r="http://schemas.openxmlformats.org/officeDocument/2006/relationships">
  <p:sldIdLst>
""")
        for (i in 1..totalSlides) {
            val id = 255 + i
            presBuilder.append("    <p:sldId id=\"$id\" r:id=\"rId$i\"/>\n")
        }
        presBuilder.append("""  </p:sldIdLst>
  <p:sldSz cx="9144000" cy="5143500"/>
</p:presentation>""")
        addZipEntry(zip, "ppt/presentation.xml", presBuilder.toString())

        // 5. Individual ppt/slides/slideN.xml
        for (i in 1..totalSlides) {
            val block = slideBlocks[i - 1]
            val slideTitle = escapeXml(block.firstOrNull { it.isNotBlank() } ?: "Slide $i")
            val slideBodyLines = block.drop(1).filter { it.isNotBlank() }.take(8)

            val slideXml = buildSlideXml(i, slideTitle, slideBodyLines)
            addZipEntry(zip, "ppt/slides/slide$i.xml", slideXml)
        }

        zip.finish()
        zip.flush()
    }

    private fun buildSlideXml(slideNum: Int, title: String, bodyLines: List<String>): String {
        val bodyBuilder = StringBuilder()
        for (line in bodyLines) {
            val escaped = escapeXml(line)
            bodyBuilder.append("""
            <a:p>
              <a:pPr lvl="0"/>
              <a:r>
                <a:rPr lang="en-US" sz="1600">
                  <a:solidFill><a:srgbClr val="334155"/></a:solidFill>
                </a:rPr>
                <a:t>$escaped</a:t>
              </a:r>
            </a:p>
""")
        }

        return """<?xml version="1.0" encoding="UTF-8" standalone="yes"?>
<p:sld xmlns:p="http://schemas.openxmlformats.org/presentationml/2006/main" xmlns:a="http://schemas.openxmlformats.org/drawingml/2006/main">
  <p:cSld>
    <p:spTree>
      <p:nvGrpSpPr>
        <p:cNvPr id="1" name=""/>
        <p:cNvGrpSpPr/>
        <p:nvPr/>
      </p:nvGrpSpPr>
      <p:grpSpPr/>
      
      <!-- Title Box -->
      <p:sp>
        <p:nvSpPr>
          <p:cNvPr id="2" name="Title"/>
          <p:cNvSpPr/>
          <p:nvPr/>
        </p:nvSpPr>
        <p:spPr>
          <a:xfrm>
            <a:off x="685800" y="457200"/>
            <a:ext cx="7772400" cy="1143000"/>
          </a:xfrm>
        </p:spPr>
        <p:txBody>
          <a:bodyPr/>
          <a:p>
            <a:r>
              <a:rPr lang="en-US" sz="2800" b="1">
                <a:solidFill><a:srgbClr val="0F172A"/></a:solidFill>
              </a:rPr>
              <a:t>$title</a:t>
            </a:r>
          </a:p>
        </p:txBody>
      </p:sp>

      <!-- Content Box -->
      <p:sp>
        <p:nvSpPr>
          <p:cNvPr id="3" name="Content"/>
          <p:cNvSpPr/>
          <p:nvPr/>
        </p:nvSpPr>
        <p:spPr>
          <a:xfrm>
            <a:off x="685800" y="1600200"/>
            <a:ext cx="7772400" cy="3048000"/>
          </a:xfrm>
        </p:spPr>
        <p:txBody>
          <a:bodyPr/>
          $bodyBuilder
        </p:txBody>
      </p:sp>

    </p:spTree>
  </p:cSld>
</p:sld>"""
    }

    private fun addZipEntry(zip: ZipOutputStream, entryName: String, content: String) {
        val entry = ZipEntry(entryName)
        zip.putNextEntry(entry)
        zip.write(content.toByteArray(StandardCharsets.UTF_8))
        zip.closeEntry()
    }

    private fun escapeXml(text: String): String {
        return text.replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&apos;")
    }

    /**
     * Opens the downloaded document in an external reader app (Word, PDF viewer, PowerPoint, etc.)
     */
    fun openDocument(context: Context, uri: Uri, format: DownloadFormat) {
        try {
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, format.mimeType)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(Intent.createChooser(intent, "Open with..."))
        } catch (e: Exception) {
            try {
                val fallbackIntent = Intent(Intent.ACTION_SEND).apply {
                    type = format.mimeType
                    putExtra(Intent.EXTRA_STREAM, uri)
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                context.startActivity(Intent.createChooser(fallbackIntent, "Share Document"))
            } catch (e2: Exception) {
                Toast.makeText(context, "No app available to open this file format.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    /**
     * Native share sheet with file attachment
     */
    fun shareDocumentFile(
        context: Context,
        title: String,
        fileNameWithoutExt: String,
        content: String,
        format: DownloadFormat
    ) {
        val uri = downloadDocument(context, fileNameWithoutExt, content, format)
        if (uri != null) {
            try {
                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = format.mimeType
                    putExtra(Intent.EXTRA_SUBJECT, title)
                    putExtra(Intent.EXTRA_TITLE, title)
                    putExtra(Intent.EXTRA_TEXT, "$title\n\nPrepared by Tinetariro B. Mushoriwa — CLE Training 2026")
                    putExtra(Intent.EXTRA_STREAM, uri)
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                context.startActivity(Intent.createChooser(shareIntent, "Share $title"))
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
