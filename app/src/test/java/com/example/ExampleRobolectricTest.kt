package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.repository.DocumentExportProvider
import com.example.data.repository.TrainingDataProvider
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `read string from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("CLE Energy Regs 2026", appName)
    }

    @Test
    fun `verify training presentation data loaded`() {
        val slides = TrainingDataProvider.masterSlides
        assertEquals(14, slides.size)
        assertTrue(slides.any { it.title.contains("SI 128") || it.subtitle.contains("SI 128") || it.title.contains("Backbone") })
        assertTrue(slides.any { it.title.contains("SI 122") || it.subtitle.contains("SI 122") || it.title.contains("Energy Management") })
        assertTrue(slides.any { it.title.contains("SI 120") || it.subtitle.contains("SI 120") || it.title.contains("EV") })
        assertTrue(slides.any { it.title.contains("SI 129") || it.subtitle.contains("SI 129") || it.title.contains("Designated") })
    }

    @Test
    fun `verify case studies and deal structuring data loaded`() {
        val caseStudies = TrainingDataProvider.caseStudiesList
        assertEquals(4, caseStudies.size)

        val dealGuides = TrainingDataProvider.dealStructuringGuides
        assertEquals(4, dealGuides.size)

        val quiz = TrainingDataProvider.cleQuizQuestions
        assertEquals(10, quiz.size)
    }

    @Test
    fun `verify export documents generated properly`() {
        val wordDoc = DocumentExportProvider.getFullWordDocumentTrainingNotes()
        assertNotNull(wordDoc)
        assertTrue(wordDoc.contains("Tinetariro B. Mushoriwa"))
        assertTrue(wordDoc.contains("SI 120"))

        val pptDoc = DocumentExportProvider.getPowerPointSlideDeckScript()
        assertNotNull(pptDoc)
        assertTrue(pptDoc.contains("SLIDE 1"))

        val pdfDoc = DocumentExportProvider.getExecutiveCleBriefingPdfText()
        assertNotNull(pdfDoc)
        assertTrue(pdfDoc.contains("EXECUTIVE CLE BRIEFING"))
    }
}
