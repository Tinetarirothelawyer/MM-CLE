package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.PresentationSlide
import com.example.data.repository.DocumentExportProvider
import com.example.data.repository.FileExportManager
import com.example.data.repository.TrainingDataProvider
import com.example.ui.components.SlideVisualDiagram
import com.example.ui.theme.*
import com.example.ui.viewmodel.TrainingUiState
import com.example.ui.viewmodel.TrainingViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SlidePlayerScreen(
    uiState: TrainingUiState,
    viewModel: TrainingViewModel,
    modifier: Modifier = Modifier
) {
    val currentSlide = uiState.slides.getOrNull(uiState.currentSlideIndex) ?: uiState.slides.first()
    val isBookmarked = uiState.bookmarkedSlideIds.contains(currentSlide.id)
    val clipboardManager = LocalClipboardManager.current
    val context = LocalContext.current
    var showSlidePickerModal by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Slide Progress Bar & Category Tracking Strip
        SophisticatedSlideProgress(
            currentSlideIndex = uiState.currentSlideIndex,
            totalSlides = uiState.slides.size,
            categoryName = currentSlide.category.displayName,
            isPresentationMode = uiState.isPresentationMode,
            isSpeakerNotesVisible = uiState.isSpeakerNotesVisible,
            isAutoPlaying = uiState.isAutoPlaying,
            isBookmarked = isBookmarked,
            onTogglePresentation = { viewModel.togglePresentationMode() },
            onToggleNotes = { viewModel.toggleSpeakerNotes() },
            onToggleAutoPlay = { viewModel.toggleAutoPlay() },
            onToggleBookmark = { viewModel.toggleBookmark(currentSlide.id) },
            onOpenSlidePicker = { showSlidePickerModal = true },
            onDownloadSlides = {
                val pptScript = DocumentExportProvider.getPowerPointSlideDeckScript()
                viewModel.downloadDocument(
                    context,
                    "Zimbabwe_Energy_CLE_Slide_Deck_2026",
                    pptScript,
                    FileExportManager.DownloadFormat.POWERPOINT
                )
            }
        )

        // Slide Thumbnail Quick-Jump Strip
        if (!uiState.isPresentationMode) {
            SlideThumbnailStrip(
                slides = uiState.slides,
                currentIndex = uiState.currentSlideIndex,
                onSelectSlide = { viewModel.goToSlide(it) }
            )
        }

        // Main Slide Card Canvas
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = if (uiState.isPresentationMode) 8.dp else 12.dp, vertical = 4.dp)
        ) {
            SlideContentCard(
                slide = currentSlide,
                isPresentationMode = uiState.isPresentationMode,
                isSpeakerNotesVisible = uiState.isSpeakerNotesVisible,
                onCopySlide = {
                    val slideText = buildString {
                        appendLine("SLIDE ${currentSlide.slideNumber}: ${currentSlide.title}")
                        appendLine("Subtitle: ${currentSlide.subtitle}")
                        appendLine("Statutory References: ${currentSlide.statutoryReferences.joinToString(", ")}")
                        appendLine("\nKey Points:")
                        currentSlide.bulletPoints.forEach { pt ->
                            appendLine("• ${pt.title}: ${pt.description}")
                        }
                        appendLine("\nPractical Implication:\n${currentSlide.practicalImplication}")
                        appendLine("\nKey Takeaway:\n${currentSlide.keyTakeaway}")
                        appendLine("\nPresenter Speaking Notes (${TrainingDataProvider.PRESENTER_NAME}):\n${currentSlide.speakerNotes}")
                    }
                    clipboardManager.setText(AnnotatedString(slideText))
                    viewModel.showSnackbar("Slide ${currentSlide.slideNumber} text copied to clipboard!")
                },
                onShareSlide = {
                    viewModel.shareContent(
                        context,
                        "Slide ${currentSlide.slideNumber}: ${currentSlide.title}",
                        "SLIDE ${currentSlide.slideNumber}: ${currentSlide.title}\n\n${currentSlide.bulletPoints.joinToString("\n") { "• ${it.title}: ${it.description}" }}\n\nKey Takeaway: ${currentSlide.keyTakeaway}\n\nPresenter: ${TrainingDataProvider.PRESENTER_NAME}"
                    )
                },
                onPrevious = { viewModel.previousSlide() },
                onNext = { viewModel.nextSlide() },
                hasPrevious = uiState.currentSlideIndex > 0,
                hasNext = uiState.currentSlideIndex < uiState.slides.size - 1
            )
        }
    }

    // Modal Sheet for Slide Selection Grid
    if (showSlidePickerModal) {
        ModalBottomSheet(
            onDismissRequest = { showSlidePickerModal = false },
            containerColor = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
        ) {
            SlidePickerSheetContent(
                slides = uiState.slides,
                currentIndex = uiState.currentSlideIndex,
                onSelectSlide = {
                    viewModel.goToSlide(it)
                    showSlidePickerModal = false
                }
            )
        }
    }
}

@Composable
fun SophisticatedSlideProgress(
    currentSlideIndex: Int,
    totalSlides: Int,
    categoryName: String,
    isPresentationMode: Boolean,
    isSpeakerNotesVisible: Boolean,
    isAutoPlaying: Boolean,
    isBookmarked: Boolean,
    onTogglePresentation: () -> Unit,
    onToggleNotes: () -> Unit,
    onToggleAutoPlay: () -> Unit,
    onToggleBookmark: () -> Unit,
    onOpenSlidePicker: () -> Unit,
    onDownloadSlides: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 4.dp)
    ) {
        // Progress Bar
        val progressFraction = (currentSlideIndex + 1).toFloat() / totalSlides.toFloat()
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .clip(RoundedCornerShape(50))
                .background(MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(progressFraction)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(50))
                    .background(MaterialTheme.colorScheme.primary)
            )
        }

        Spacer(modifier = Modifier.height(4.dp))

        // Progress Metadata & Quick Controls
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .clickable { onOpenSlidePicker() }
                    .testTag("slide_counter_button")
            ) {
                Text(
                    "SLIDE ${String.format("%02d", currentSlideIndex + 1)} / ${String.format("%02d", totalSlides)}",
                    fontFamily = FontFamily.Monospace,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    "•",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 10.sp
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    categoryName.substringBefore(":"),
                    fontFamily = FontFamily.Monospace,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary,
                    letterSpacing = 0.5.sp
                )
            }

            // Quick Toolbar Icons
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = onDownloadSlides,
                    modifier = Modifier.size(30.dp).testTag("download_slides_action")
                ) {
                    Icon(
                        Icons.Default.Download,
                        contentDescription = "Download Slides PPTX",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                }

                IconButton(
                    onClick = onToggleAutoPlay,
                    modifier = Modifier.size(30.dp).testTag("autoplay_button")
                ) {
                    Icon(
                        if (isAutoPlaying) Icons.Default.PauseCircle else Icons.Default.PlayCircle,
                        contentDescription = "Auto-play Slideshow",
                        tint = if (isAutoPlaying) EnergyAmber else MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                }

                IconButton(
                    onClick = onToggleNotes,
                    modifier = Modifier.size(30.dp).testTag("toggle_speaker_notes")
                ) {
                    Icon(
                        if (isSpeakerNotesVisible) Icons.Default.SpeakerNotesOff else Icons.Default.SpeakerNotes,
                        contentDescription = "Speaker Notes",
                        tint = if (isSpeakerNotesVisible) EmeraldAccent else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                }

                IconButton(
                    onClick = onTogglePresentation,
                    modifier = Modifier.size(30.dp).testTag("toggle_presentation_mode")
                ) {
                    Icon(
                        if (isPresentationMode) Icons.Default.FullscreenExit else Icons.Default.Fullscreen,
                        contentDescription = "Presentation Mode",
                        tint = if (isPresentationMode) GoldAccent else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                }

                IconButton(
                    onClick = onToggleBookmark,
                    modifier = Modifier.size(30.dp).testTag("bookmark_slide_button")
                ) {
                    Icon(
                        if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                        contentDescription = "Bookmark Slide",
                        tint = if (isBookmarked) GoldAccent else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun SlideThumbnailStrip(
    slides: List<PresentationSlide>,
    currentIndex: Int,
    onSelectSlide: (Int) -> Unit
) {
    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        contentPadding = PaddingValues(horizontal = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        itemsIndexed(slides) { idx, slide ->
            val isSelected = idx == currentIndex
            Surface(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { onSelectSlide(idx) },
                color = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(8.dp),
                border = if (isSelected) androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.primary) else androidx.compose.foundation.BorderStroke(0.8.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "${idx + 1}",
                        color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        slide.category.displayName.substringBefore(":"),
                        color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface,
                        fontSize = 10.sp,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Composable
fun SlideContentCard(
    slide: PresentationSlide,
    isPresentationMode: Boolean,
    isSpeakerNotesVisible: Boolean,
    onCopySlide: () -> Unit,
    onShareSlide: () -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    hasPrevious: Boolean,
    hasNext: Boolean
) {
    val scrollState = rememberScrollState()

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .testTag("active_slide_card"),
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(22.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shadowElevation = 4.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(16.dp)
        ) {
            // Header Row: Category Badge & Share/Copy
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(50),
                    border = androidx.compose.foundation.BorderStroke(0.8.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Text(
                        slide.category.displayName,
                        color = MaterialTheme.colorScheme.primary,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = 0.5.sp,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onCopySlide, modifier = Modifier.size(28.dp)) {
                        Icon(Icons.Default.ContentCopy, contentDescription = "Copy Slide", tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(16.dp))
                    }
                    IconButton(onClick = onShareSlide, modifier = Modifier.size(28.dp)) {
                        Icon(Icons.Default.Share, contentDescription = "Share Slide", tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(16.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Slide Title (Serif Italic Display)
            Text(
                slide.title,
                fontFamily = FontFamily.Serif,
                fontStyle = FontStyle.Italic,
                fontSize = 20.sp,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Normal,
                lineHeight = 26.sp
            )

            Spacer(modifier = Modifier.height(3.dp))

            Text(
                slide.subtitle,
                fontSize = 12.5.sp,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Medium
            )

            // Statutory Reference Badges
            if (slide.statutoryReferences.isNotEmpty()) {
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    slide.statutoryReferences.forEach { ref ->
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(6.dp),
                            border = androidx.compose.foundation.BorderStroke(0.8.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Text(
                                ref,
                                fontSize = 10.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(modifier = Modifier.height(10.dp))

            // Visual Diagram Container
            SlideVisualDiagram(type = slide.visualType)

            Spacer(modifier = Modifier.height(12.dp))

            // Core Bullet Points with Vertical Primary Bars
            Text(
                "KEY STATUTORY PRINCIPLES",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace,
                color = MaterialTheme.colorScheme.primary,
                letterSpacing = 1.sp
            )
            Spacer(modifier = Modifier.height(6.dp))

            slide.bulletPoints.forEach { bullet ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Vertical accent bar
                    Box(
                        modifier = Modifier
                            .width(3.5.dp)
                            .height(18.dp)
                            .clip(RoundedCornerShape(50))
                            .background(MaterialTheme.colorScheme.primary)
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            bullet.title,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 12.5.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(1.dp))
                        Text(
                            bullet.description,
                            fontSize = 11.5.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            lineHeight = 16.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Practical Implication / Case Note Box
            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(14.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        "PRACTICAL IMPLICATION",
                        fontSize = 9.5.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace,
                        color = GoldAccent,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        "\"${slide.practicalImplication}\"",
                        fontStyle = FontStyle.Italic,
                        fontSize = 11.5.sp,
                        color = MaterialTheme.colorScheme.onSurface,
                        lineHeight = 16.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Key Takeaway Badge
            Surface(
                color = MaterialTheme.colorScheme.tertiaryContainer,
                shape = RoundedCornerShape(12.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.3f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Lightbulb, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        slide.keyTakeaway,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                        lineHeight = 15.sp
                    )
                }
            }

            // Speaker Notes Transcript if visible
            if (isSpeakerNotesVisible) {
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                    shape = RoundedCornerShape(12.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.RecordVoiceOver, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(15.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                "PRESENTER TRANSCRIPT | ${TrainingDataProvider.PRESENTER_NAME}",
                                color = MaterialTheme.colorScheme.primary,
                                fontSize = 9.5.sp,
                                fontFamily = FontFamily.Monospace,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.5.sp
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            slide.speakerNotes,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 11.5.sp,
                            lineHeight = 17.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Navigation Buttons (Pill Actions)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Previous Button
                OutlinedButton(
                    onClick = onPrevious,
                    enabled = hasPrevious,
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp)
                        .testTag("prev_slide_button"),
                    shape = RoundedCornerShape(50),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        if (hasPrevious) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.outlineVariant
                    ),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = if (hasPrevious) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(15.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Previous", fontSize = 12.sp, fontWeight = FontWeight.Medium)
                }

                // Next Button
                Button(
                    onClick = onNext,
                    enabled = hasNext,
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp)
                        .testTag("next_slide_button"),
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary,
                        disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                        disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                ) {
                    Text("Next Slide", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(15.dp))
                }
            }
        }
    }
}

@Composable
fun SlidePickerSheetContent(
    slides: List<PresentationSlide>,
    currentIndex: Int,
    onSelectSlide: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(18.dp)
    ) {
        Text(
            "Slide Index & Navigator",
            fontFamily = FontFamily.Serif,
            fontStyle = FontStyle.Italic,
            fontSize = 19.sp,
            fontWeight = FontWeight.Normal,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            "Presenter: ${TrainingDataProvider.PRESENTER_NAME} • 22 Master Slides",
            fontSize = 11.5.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            itemsIndexed(slides) { idx, slide ->
                val isSelected = idx == currentIndex
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .clickable { onSelectSlide(idx) },
                    color = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(10.dp),
                    border = if (isSelected) androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.primary) else null
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Surface(
                            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                            shape = CircleShape,
                            modifier = Modifier.size(28.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    "${idx + 1}",
                                    color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                slide.title,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                slide.category.displayName,
                                fontSize = 10.sp,
                                color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f) else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}
