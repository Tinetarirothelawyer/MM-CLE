package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.CaseStudy
import com.example.data.repository.FileExportManager
import com.example.data.repository.TrainingDataProvider
import com.example.ui.theme.*
import com.example.ui.viewmodel.TrainingUiState
import com.example.ui.viewmodel.TrainingViewModel

@Composable
fun CaseStudiesScreen(
    uiState: TrainingUiState,
    viewModel: TrainingViewModel,
    modifier: Modifier = Modifier
) {
    val cases = TrainingDataProvider.caseStudiesList
    var selectedCaseIndex by remember { mutableIntStateOf(0) }
    val currentCase = cases[selectedCaseIndex]
    val clipboardManager = LocalClipboardManager.current
    val context = LocalContext.current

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
                            "Practical Applied Case Studies",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            "Real-World Scenarios • Statutory Disputes • Precedent Solutions",
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    // Direct Download All Cases PDF Button
                    FilledTonalButton(
                        onClick = {
                            val allCasesText = buildString {
                                appendLine("================================================================================")
                                appendLine("PRACTICAL CASE STUDIES & PRECEDENTS: ZIMBABWE ENERGY STATUTORY INSTRUMENTS 2026")
                                appendLine("PRESENTER: Tinetariro B. Mushoriwa | CLE Training Masterclass")
                                appendLine("================================================================================\n")
                                cases.forEachIndexed { idx, cs ->
                                    appendLine("--------------------------------------------------------------------------------")
                                    appendLine("CASE STUDY ${idx + 1}: ${cs.title.uppercase()}")
                                    appendLine("ID: ${cs.id} | SIs: ${cs.relevantSIs.joinToString(", ")}")
                                    appendLine("STATUTORY INSTRUMENTS: ${cs.relevantSIs.joinToString(", ")}")
                                    appendLine("--------------------------------------------------------------------------------")
                                    appendLine("\n1. PRACTICAL SCENARIO:\n${cs.scenario}")
                                    appendLine("\n2. LEGAL & REGULATORY ISSUES:\n${cs.legalAndCommercialIssues.joinToString("\n• ", "• ")}")
                                    appendLine("\n3. STATUTORY RISK EXPOSURE:\n${cs.riskExposure}")
                                    appendLine("\n4. RECOMMENDED TRANSACTIONAL STRUCTURING:\n${cs.recommendedStructuring.joinToString("\n• ", "• ")}")
                                    appendLine("\n5. DRAFTED PRECEDENT CONTRACT CLAUSE:\n${cs.draftedContractClause}\n\n")
                                }
                            }
                            viewModel.downloadDocument(
                                context,
                                "Zimbabwe_Energy_CLE_Case_Studies_2026",
                                allCasesText,
                                FileExportManager.DownloadFormat.PDF_DOC
                            )
                        },
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Icon(Icons.Default.PictureAsPdf, contentDescription = null, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("PDF", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // Case Selector Strip
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp),
            contentPadding = PaddingValues(horizontal = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            itemsIndexed(cases) { idx, cs ->
                val isSelected = idx == selectedCaseIndex
                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { selectedCaseIndex = idx },
                    color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        "Case ${idx + 1}: ${cs.id}",
                        color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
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
            // Title & Sector Card
            item {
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
                                    currentCase.id,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }

                            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                IconButton(
                                    onClick = {
                                        val singleCaseText = buildString {
                                            appendLine("CASE STUDY: ${currentCase.title}")
                                            appendLine("ID: ${currentCase.id}")
                                            appendLine("Relevant SIs: ${currentCase.relevantSIs.joinToString(", ")}")
                                            appendLine("\n1. Practical Scenario:\n${currentCase.scenario}")
                                            appendLine("\n2. Legal & Commercial Issues:\n${currentCase.legalAndCommercialIssues.joinToString("\n• ", "• ")}")
                                            appendLine("\n3. Statutory Risk Exposure:\n${currentCase.riskExposure}")
                                            appendLine("\n4. Recommended Structuring:\n${currentCase.recommendedStructuring.joinToString("\n• ", "• ")}")
                                            appendLine("\n5. Precedent Contract Clause:\n${currentCase.draftedContractClause}")
                                        }
                                        viewModel.downloadDocument(
                                            context,
                                            "Case_Study_${currentCase.id.replace(" ", "_")}_2026",
                                            singleCaseText,
                                            FileExportManager.DownloadFormat.PDF_DOC
                                        )
                                    },
                                    modifier = Modifier.size(32.dp)
                                ) {
                                    Icon(Icons.Default.Download, contentDescription = "Download Case Study PDF", modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.primary)
                                }

                                IconButton(
                                    onClick = {
                                        val text = buildString {
                                            appendLine("CASE STUDY: ${currentCase.title}")
                                            appendLine("ID: ${currentCase.id}")
                                            appendLine("Relevant SIs: ${currentCase.relevantSIs.joinToString(", ")}")
                                            appendLine("\nScenario:\n${currentCase.scenario}")
                                            appendLine("\nLegal and Commercial Issues:\n${currentCase.legalAndCommercialIssues.joinToString("\n• ", "• ")}")
                                            appendLine("\nStatutory Risk Exposure:\n${currentCase.riskExposure}")
                                            appendLine("\nRecommended Structuring:\n${currentCase.recommendedStructuring.joinToString("\n• ", "• ")}")
                                            appendLine("\nDrafted Contract Clause:\n${currentCase.draftedContractClause}")
                                        }
                                        clipboardManager.setText(AnnotatedString(text))
                                        viewModel.showSnackbar("Case Study details copied!")
                                    },
                                    modifier = Modifier.size(32.dp)
                                ) {
                                    Icon(Icons.Default.ContentCopy, contentDescription = "Copy Case Study", modifier = Modifier.size(16.dp))
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))
                        Text(currentCase.title, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = MaterialTheme.colorScheme.onSurface)

                        Spacer(modifier = Modifier.height(4.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            currentCase.relevantSIs.forEach { trigger ->
                                Surface(
                                    color = MaterialTheme.colorScheme.surfaceVariant,
                                    shape = RoundedCornerShape(4.dp)
                                ) {
                                    Text(
                                        trigger,
                                        fontSize = 10.sp,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Medium,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Scenario & Legal Issues Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(14.dp),
                    border = CardDefaults.outlinedCardBorder()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Description, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("1. Practical Scenario", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.primary)
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(currentCase.scenario, fontSize = 12.sp, lineHeight = 17.sp, color = MaterialTheme.colorScheme.onSurface)

                        Spacer(modifier = Modifier.height(12.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Gavel, contentDescription = null, tint = ErrorRed, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("2. Legal & Commercial Issues", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = ErrorRed)
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        currentCase.legalAndCommercialIssues.forEach { issue ->
                            Row(modifier = Modifier.padding(vertical = 2.dp), verticalAlignment = Alignment.Top) {
                                Text("•", color = ErrorRed, fontWeight = FontWeight.Bold, modifier = Modifier.padding(end = 6.dp))
                                Text(issue, fontSize = 12.sp, lineHeight = 16.sp, color = MaterialTheme.colorScheme.onSurface)
                            }
                        }
                    }
                }
            }

            // Risk Exposure Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.3f)),
                    shape = RoundedCornerShape(14.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.5f))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Warning, contentDescription = null, tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("3. Statutory Risk Exposure", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.error)
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(currentCase.riskExposure, fontSize = 12.sp, lineHeight = 17.sp, color = MaterialTheme.colorScheme.onSurface)
                    }
                }
            }

            // Recommended Structuring Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(14.dp),
                    border = CardDefaults.outlinedCardBorder()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = EmeraldAccent, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("4. Recommended Legal Structuring", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = EmeraldAccent)
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        currentCase.recommendedStructuring.forEach { struct ->
                            Row(modifier = Modifier.padding(vertical = 2.dp), verticalAlignment = Alignment.Top) {
                                Text("✓", color = EmeraldAccent, fontWeight = FontWeight.Bold, modifier = Modifier.padding(end = 6.dp))
                                Text(struct, fontSize = 12.sp, lineHeight = 16.sp, color = MaterialTheme.colorScheme.onSurface)
                            }
                        }
                    }
                }
            }

            // Contract Clause Precedent Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
                    shape = RoundedCornerShape(14.dp),
                    border = CardDefaults.outlinedCardBorder()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Code, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("5. Precedent Contract Clause", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.primary)
                            }
                            IconButton(
                                onClick = {
                                    clipboardManager.setText(AnnotatedString(currentCase.draftedContractClause))
                                    viewModel.showSnackbar("Contract clause copied!")
                                },
                                modifier = Modifier.size(28.dp)
                            ) {
                                Icon(Icons.Default.ContentCopy, contentDescription = "Copy Clause", modifier = Modifier.size(16.dp))
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Surface(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(8.dp),
                            border = CardDefaults.outlinedCardBorder()
                        ) {
                            Text(
                                currentCase.draftedContractClause,
                                fontFamily = FontFamily.Monospace,
                                fontSize = 11.sp,
                                lineHeight = 16.sp,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
