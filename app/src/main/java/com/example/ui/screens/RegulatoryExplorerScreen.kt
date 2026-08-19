package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.KeyProvision
import com.example.data.model.StatutoryInstrumentInfo
import com.example.data.repository.FileExportManager
import com.example.data.repository.TrainingDataProvider
import com.example.ui.theme.*
import com.example.ui.viewmodel.TrainingUiState
import com.example.ui.viewmodel.TrainingViewModel

@Composable
fun RegulatoryExplorerScreen(
    uiState: TrainingUiState,
    viewModel: TrainingViewModel,
    modifier: Modifier = Modifier
) {
    val instruments = TrainingDataProvider.statutoryInstrumentsList
    var selectedSiIndex by remember { mutableIntStateOf(0) }
    val currentSi = instruments[selectedSiIndex]
    val clipboardManager = LocalClipboardManager.current
    val context = LocalContext.current
    var showMepsCalculator by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Header
        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "Statutory Instruments Explorer",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            "Full Text Analysis • Section Mandates • Calculator",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    // Direct Download Current SI PDF
                    FilledTonalButton(
                        onClick = {
                            val siDocumentText = buildString {
                                appendLine("================================================================================")
                                appendLine("STATUTORY INSTRUMENT ANALYSIS & PRACTICE GUIDE")
                                appendLine("${currentSi.number.uppercase()}: ${currentSi.title.uppercase()}")
                                appendLine("PARENT ACT: ${currentSi.chapter}")
                                appendLine("GAZETTE DATE: ${currentSi.gazetteDate}")
                                appendLine("================================================================================\n")
                                appendLine("1. EXECUTIVE SUMMARY:\n${currentSi.summary}\n")
                                appendLine("2. KEY STATUTORY SECTIONS & COMPLIANCE MANDATES:")
                                currentSi.keyProvisions.forEach { p ->
                                    appendLine("• ${p.section} (${p.heading}):")
                                    appendLine("  ${p.summary}")
                                    appendLine("  [Mandate]: ${p.complianceMandate}\n")
                                }
                                appendLine("3. PRACTICAL IMPLICATIONS FOR INDUSTRY:\n${currentSi.practicalImplications.joinToString("\n• ", "• ")}\n")
                                appendLine("4. STATUTORY RISKS & PENALTIES:\n${currentSi.risksAndPenalties.joinToString("\n• ", "• ")}\n")
                                appendLine("5. COMMERCIAL OPPORTUNITIES:\n${currentSi.commercialOpportunities.joinToString("\n• ", "• ")}\n")
                                appendLine("6. NDS2 & VISION 2030 ALIGNMENT:\n${currentSi.nds2Alignment}\n")
                            }
                            viewModel.downloadDocument(
                                context,
                                "${currentSi.number.replace(" ", "_")}_Analysis_2026",
                                siDocumentText,
                                FileExportManager.DownloadFormat.PDF_DOC
                            )
                        },
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Icon(Icons.Default.Download, contentDescription = null, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Download SI PDF", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Toggle Calculator Button
                FilledTonalButton(
                    onClick = { showMepsCalculator = !showMepsCalculator },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth().testTag("toggle_calculator_button"),
                    contentPadding = PaddingValues(vertical = 4.dp)
                ) {
                    Icon(
                        if (showMepsCalculator) Icons.Default.Close else Icons.Default.Calculate,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        if (showMepsCalculator) "Close Calculator" else "SI 122 Facility Rating & MEPS Calculator",
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        // SI Tab Selector
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp),
            contentPadding = PaddingValues(horizontal = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            items(instruments.indices.toList()) { idx ->
                val si = instruments[idx]
                val isSelected = idx == selectedSiIndex
                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { selectedSiIndex = idx },
                    color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        si.number,
                        color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
        }

        // Main Content Area
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            // Calculator Section if toggled
            if (showMepsCalculator) {
                item {
                    FacilityRatingCalculatorCard(
                        capacity = uiState.calcInstalledCapacityKva,
                        epi = uiState.calcEnergyPerformanceIndex,
                        calculatedResult = uiState.calculatedRatingCategory,
                        onUpdate = { cap, ep -> viewModel.updateCalcInputs(cap, ep) }
                    )
                }
            }

            // Current Statutory Instrument Card
            item {
                StatutoryOverviewCard(
                    si = currentSi,
                    onCopySummary = {
                        val text = buildString {
                            appendLine("${currentSi.number}: ${currentSi.title}")
                            appendLine("Parent Act: ${currentSi.chapter}")
                            appendLine("Gazette Date: ${currentSi.gazetteDate}")
                            appendLine("\nSummary:\n${currentSi.summary}")
                            appendLine("\nKey Provisions:")
                            currentSi.keyProvisions.forEach { p ->
                                appendLine("• ${p.section} (${p.heading}): ${p.summary} [Mandate: ${p.complianceMandate}]")
                            }
                            appendLine("\nPractical Implications:\n${currentSi.practicalImplications.joinToString("\n• ", "• ")}")
                            appendLine("\nRisks & Penalties:\n${currentSi.risksAndPenalties.joinToString("\n• ", "• ")}")
                            appendLine("\nCommercial Opportunities:\n${currentSi.commercialOpportunities.joinToString("\n• ", "• ")}")
                            appendLine("\nNDS2 Alignment:\n${currentSi.nds2Alignment}")
                        }
                        clipboardManager.setText(AnnotatedString(text))
                        viewModel.showSnackbar("${currentSi.number} details copied!")
                    }
                )
            }

            // Key Provisions List
            item {
                Text(
                    "KEY SECTIONS & COMPLIANCE MANDATES",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(top = 6.dp)
                )
            }

            items(currentSi.keyProvisions) { provision ->
                ProvisionCard(provision = provision)
            }

            // Practical Implications & Commercial Opportunities
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(14.dp),
                    border = CardDefaults.outlinedCardBorder()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            "Practical Implications for Lawyers & Clients",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        currentSi.practicalImplications.forEach { imp ->
                            Row(modifier = Modifier.padding(vertical = 2.dp), verticalAlignment = Alignment.Top) {
                                Text("•", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, modifier = Modifier.padding(end = 6.dp))
                                Text(imp, fontSize = 12.sp, lineHeight = 16.sp, color = MaterialTheme.colorScheme.onSurface)
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            "Risks & Penalties",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = ErrorRed
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        currentSi.risksAndPenalties.forEach { risk ->
                            Row(modifier = Modifier.padding(vertical = 2.dp), verticalAlignment = Alignment.Top) {
                                Text("⚠️", modifier = Modifier.padding(end = 6.dp), fontSize = 11.sp)
                                Text(risk, fontSize = 12.sp, lineHeight = 16.sp, color = MaterialTheme.colorScheme.onSurface)
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            "Commercial Opportunities",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = EmeraldAccent
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        currentSi.commercialOpportunities.forEach { opp ->
                            Row(modifier = Modifier.padding(vertical = 2.dp), verticalAlignment = Alignment.Top) {
                                Text("✓", color = EmeraldAccent, fontWeight = FontWeight.Bold, modifier = Modifier.padding(end = 6.dp))
                                Text(opp, fontSize = 12.sp, lineHeight = 16.sp, color = MaterialTheme.colorScheme.onSurface)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StatutoryOverviewCard(
    si: StatutoryInstrumentInfo,
    onCopySummary: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(14.dp),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        si.number,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                IconButton(onClick = onCopySummary, modifier = Modifier.size(32.dp)) {
                    Icon(Icons.Default.ContentCopy, contentDescription = "Copy Summary", modifier = Modifier.size(16.dp))
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(si.title, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = MaterialTheme.colorScheme.onSurface)

            Spacer(modifier = Modifier.height(4.dp))
            Text("Gazetted: ${si.gazetteDate}", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text("Enabling Act: ${si.chapter}", fontSize = 11.sp, color = MaterialTheme.colorScheme.primary)

            Spacer(modifier = Modifier.height(10.dp))
            Text(si.summary, fontSize = 12.sp, lineHeight = 17.sp, color = MaterialTheme.colorScheme.onSurface)
        }
    }
}

@Composable
private fun ProvisionCard(provision: KeyProvision) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(10.dp),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(provision.section, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.primary)
                Text(provision.heading, fontWeight = FontWeight.Medium, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(provision.summary, fontSize = 12.sp, lineHeight = 16.sp, color = MaterialTheme.colorScheme.onSurface)

            Spacer(modifier = Modifier.height(8.dp))
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                shape = RoundedCornerShape(6.dp)
            ) {
                Text(
                    "Mandate: ${provision.complianceMandate}",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }
    }
}

@Composable
private fun FacilityRatingCalculatorCard(
    capacity: String,
    epi: String,
    calculatedResult: String,
    onUpdate: (String, String) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        shape = RoundedCornerShape(14.dp),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                "SI 122 Designated Facility & MEPS Rating Calculator",
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                "Check if facility meets 100kVA threshold & calculate Energy Performance (EP) category",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = capacity,
                    onValueChange = { onUpdate(it, epi) },
                    label = { Text("Capacity (kVA)", fontSize = 11.sp) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
                OutlinedTextField(
                    value = epi,
                    onValueChange = { onUpdate(capacity, it) },
                    label = { Text("EP Index (Benchmark=1.0)", fontSize = 11.sp) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
            }

            Spacer(modifier = Modifier.height(10.dp))
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(8.dp),
                border = CardDefaults.outlinedCardBorder(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    calculatedResult,
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }
    }
}
