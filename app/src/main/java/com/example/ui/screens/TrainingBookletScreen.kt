package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.repository.DocumentExportProvider
import com.example.data.repository.TrainingDataProvider
import com.example.ui.theme.*
import com.example.ui.viewmodel.TrainingUiState
import com.example.ui.viewmodel.TrainingViewModel

@Composable
fun TrainingBookletScreen(
    uiState: TrainingUiState,
    viewModel: TrainingViewModel,
    modifier: Modifier = Modifier
) {
    val clipboardManager = LocalClipboardManager.current
    val context = LocalContext.current
    var selectedChapterIndex by remember { mutableIntStateOf(0) }
    var searchQuery by remember { mutableStateOf("") }

    val chapters = listOf(
        "1. Executive Summary" to "Foundational overview of the 31 July 2026 quad-regulatory shift, legal bases under the Electricity Act and Energy Regulatory Act, and macro implications.",
        "2. SI 129: Designated Sources" to "Section 7 notice designating 12 energy sources (CBM, Nuclear, Waste-to-Energy, Geothermal, Biogas, Solar, Wind) and unlocking formal PPAs.",
        "3. SI 128: Backbone Infrastructure" to "Developer 100% capex mandate, non-recoverable costs, zero-cost vesting to ZETDC, mandatory 5-year warranty, stand disposal bar, and 25-year private distribution concessions.",
        "4. SI 122: Energy Management" to "Designated Facilities (100kVA+), Category A-E ratings, mandatory ZWS ISO 50001 policies, licensed Energy Managers, 3-year audits, and the enforceable 50% savings mandate.",
        "5. SI 120: EV Charging Safety" to "Technical safety architecture, IP65 ingress, RCD >6mA DC isolation, multi-source changeover switches, OCPP/V2G smart grid upgrades, and annual ZERA recertifications.",
        "6. NDS2 & Vision 2030 Alignment" to "Macro-economic anchoring in Zimbabwe's National Development Strategy 2, energy security, industrial decarbonization, and green capital mobilization.",
        "7. Legal Risks & Penalties" to "Level 5 criminal penalties, 6 months imprisonment, municipal development permit revocation, 5-year developer warranty exposure, and contract nullity.",
        "8. Deal Structuring Playbook" to "Contractual templates for Property EPCs, ESCO Energy Performance Contracts, 25-year Mini-Grid Concession SPVs, and MEPS equipment procurement covenants.",
        "9. Case Studies & Precedents" to "Applied scenario analysis covering Gated Township Backbone disputes, 4.5 MVA Mining Complex audits, Highway EV Plazas, and Agricultural Micro-Grids.",
        "10. Practitioner Action Checklist" to "Immediate step-by-step guidance for auditing corporate clients, updating conveyancing precedents, and structuring clean energy deals."
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Top Header
        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            "CLE Training Manual & Notes",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Presenter: ${TrainingDataProvider.PRESENTER_NAME} • Comprehensive Legal Guide",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        FilledTonalButton(
                            onClick = {
                                val fullNotes = DocumentExportProvider.getFullWordDocumentTrainingNotes()
                                viewModel.downloadDocument(
                                    context,
                                    "Zimbabwe_Energy_CLE_Training_Manual_2026",
                                    fullNotes,
                                    com.example.data.repository.FileExportManager.DownloadFormat.WORD_DOC
                                )
                            },
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                            modifier = Modifier.testTag("download_word_manual_button")
                        ) {
                            Icon(Icons.Default.Download, contentDescription = null, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("DOCX", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }

                        IconButton(
                            onClick = {
                                val fullNotes = DocumentExportProvider.getFullWordDocumentTrainingNotes()
                                clipboardManager.setText(AnnotatedString(fullNotes))
                                viewModel.showSnackbar("Entire Training Booklet copied to clipboard!")
                            },
                            modifier = Modifier.testTag("copy_full_booklet_button").size(34.dp)
                        ) {
                            Icon(Icons.Default.ContentCopy, contentDescription = "Copy Full Booklet", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                        }

                        IconButton(
                            onClick = {
                                viewModel.shareContent(
                                    context,
                                    "CLE Training Booklet: Energy Regulations 2026",
                                    DocumentExportProvider.getFullWordDocumentTrainingNotes()
                                )
                            },
                            modifier = Modifier.testTag("share_full_booklet_button").size(34.dp)
                        ) {
                            Icon(Icons.Default.Share, contentDescription = "Share Booklet", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Search Bar
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search clauses, sections, SIs, penalties...", fontSize = 13.sp) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Default.Clear, contentDescription = "Clear")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("booklet_search_input")
                )
            }
        }

        // Chapter Tab Pills
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp),
            contentPadding = PaddingValues(horizontal = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            items(chapters.indices.toList()) { idx ->
                val isSelected = idx == selectedChapterIndex
                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .clickable { selectedChapterIndex = idx },
                    color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        "Chapter ${idx + 1}",
                        color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }
        }

        // Chapter Content View
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            val (chapTitle, chapSummary) = chapters[selectedChapterIndex]

            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(14.dp),
                    border = CardDefaults.outlinedCardBorder()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                chapTitle,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            IconButton(
                                onClick = {
                                    val fullNotes = DocumentExportProvider.getFullWordDocumentTrainingNotes()
                                    clipboardManager.setText(AnnotatedString(fullNotes))
                                    viewModel.showSnackbar("Chapter text copied!")
                                },
                                modifier = Modifier.size(28.dp)
                            ) {
                                Icon(Icons.Default.ContentCopy, contentDescription = "Copy Chapter", modifier = Modifier.size(16.dp))
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            chapSummary,
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            lineHeight = 16.sp
                        )

                        Spacer(modifier = Modifier.height(12.dp))
                        HorizontalDivider()
                        Spacer(modifier = Modifier.height(12.dp))

                        // Render Detailed Statutory Breakdown according to Chapter Index
                        when (selectedChapterIndex) {
                            0 -> ExecutiveSummaryChapterContent()
                            1 -> Si129ChapterContent()
                            2 -> Si128ChapterContent()
                            3 -> Si122ChapterContent()
                            4 -> Si120ChapterContent()
                            5 -> Nds2ChapterContent()
                            6 -> LegalRisksChapterContent()
                            7 -> DealStructuringChapterContent()
                            8 -> CaseStudiesChapterContent()
                            9 -> ActionChecklistChapterContent()
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ExecutiveSummaryChapterContent() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionSubheader("The Statutory Matrix")
        Text(
            "On 31 July 2026, the Government of Zimbabwe gazetted a suite of four complementary Statutory Instruments that reshape the energy and infrastructure economy. These regulations establish rigorous engineering standards, assign infrastructure capex to private developers, mandate corporate energy efficiency, and prepare the grid for clean technologies.",
            fontSize = 13.sp,
            lineHeight = 18.sp
        )
        DetailItemCard("Statutory Nexus", "Electricity Act [Chapter 13:19] (Section 65) & Energy Regulatory Act [Chapter 13:23] (Section 7).")
        DetailItemCard("Lead Presenter", "${TrainingDataProvider.PRESENTER_NAME} (${TrainingDataProvider.PRESENTER_TITLE})")
        DetailItemCard("Target Audience", "Corporate Counsel, Real Estate Attorneys, Energy Project Financiers, Regulatory Compliance Officers.")
    }
}

@Composable
fun Si129ChapterContent() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionSubheader("Statutory Recognition of 12 Energy Sources")
        Text(
            "Section 2 of SI 129 of 2026 formally declares 12 energy sources under the jurisdiction of ZERA. This statutory designation is essential because under Section 7 of the Energy Regulatory Act [Chapter 13:23], ZERA's licensing, tariff oversight, and dispute resolution powers are formally activated only for designated energy sources.",
            fontSize = 13.sp,
            lineHeight = 18.sp
        )
        DetailItemCard("Designated Sources List", "1. Solar, 2. Wind, 3. Geothermal, 4. Biomass, 5. Biogas, 6. Water, 7. Nuclear, 8. Coal Bed Methane (CBM), 9. Coal, 10. Petroleum Products, 11. Ethanol, 12. Waste to Energy.")
        DetailItemCard("Commercial Breakthrough: CBM & Waste-to-Energy", "Municipalities and project developers in Matabeleland and Harare can now structure bankable PPAs and private concession contracts with complete statutory certainty.")
    }
}

@Composable
fun Si128ChapterContent() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionSubheader("Backbone Infrastructure & 25-Year Concessions")
        Text(
            "SI 128 of 2026 is the most critical legislation for property developers and municipal planners. It creates an explicit legal duty for developers to fund 100% of electrical backbone infrastructure and transfer ownership to ZETDC at zero cost with a 5-year warranty.",
            fontSize = 13.sp,
            lineHeight = 18.sp
        )
        DetailItemCard("Section 5: Developer Financing", "Developer must install HV/MV lines, transformers, mini-subs, and trenching. Costs are non-recoverable from ZETDC under Section 5(5).")
        DetailItemCard("Section 6: Zero-Cost Vesting & 5-Year Warranty", "Ownership transfers to ZETDC at no cost after 14-day inspection. Developer is bound by a statutory 5-year defect warranty.")
        DetailItemCard("Section 7(2): Stand Disposal Bar", "No stand, unit, or property can be sold or leased until full compliance certification is obtained.")
        DetailItemCard("Section 12 & Schedule: 25-Year Concessions", "Private companies can reticulate unserved areas via competitive tender (40% Tech / 30% Fin / 30% Cost). Must achieve financial close in <6 months and execution in <12 months. Tariffs capped at ZETDC standard rates.")
    }
}

@Composable
fun Si122ChapterContent() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionSubheader("Energy Management for Designated Facilities (100kVA+)")
        Text(
            "SI 122 of 2026 establishes mandatory energy management standards for all industrial and commercial consumers with an installed capacity of at least 100kVA or maximum demand status.",
            fontSize = 13.sp,
            lineHeight = 18.sp
        )
        DetailItemCard("Section 4 & First Schedule: Facility Ratings", "5-Tier Energy Performance Index: Category A (EP > 1.3), B (1.0 < EP < 1.3), C (Benchmark EP = 1.0), D (0.5 < EP < 1.0), E (EP < 0.5).")
        DetailItemCard("Section 6: ISO 50001 Policy", "Must develop and file an EnMS policy with ZERA within 12 months, and appoint a ZERA-licensed Energy Manager.")
        DetailItemCard("Section 7: 3-Year Audits", "Mandatory audits by licensed Category A/B auditors adhering to ZWS ISO 50002.")
        DetailItemCard("Section 9(1): THE 50% SAVINGS MANDATE", "Facilities MUST realise at least 50% of audit-identified energy savings within 3 years of the investment plan.")
        DetailItemCard("Section 5 & Second Schedule: MEPS", "Prohibits import/sale of industrial motors, chillers, boilers, transformers, and compressors without Certificate of Conformity.")
    }
}

@Composable
fun Si120ChapterContent() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionSubheader("EV Charging Station Safety & Smart Grids")
        Text(
            "SI 120 of 2026 introduces comprehensive safety and technical baselines for electric vehicle supply equipment (EVSE) across Zimbabwe.",
            fontSize = 13.sp,
            lineHeight = 18.sp
        )
        DetailItemCard("Section 5(2)(i): DC Fault RCD Protection", "Voltage-independent RCD isolating direct current faults above 6mA to prevent standard AC breaker blinding.")
        DetailItemCard("Section 6(6): IP65 Ingress Protection", "Outdoor or damp charging units must meet minimum IP65 weatherproofing under IEC 60529.")
        DetailItemCard("Section 8: Criminal Prohibition", "Strict ban on unapproved adaptors, extension cords, cascading leads, and multi-vehicle charging on a single outlet.")
        DetailItemCard("Section 9: Multi-Source Changeover", "Interfacing >=2 power sources (Solar + Grid + GenSet) requires an indicated changeover switch.")
        DetailItemCard("Section 7: Annual Recertification", "Mandatory safety assessment every 12 months; immediate shutdown if overdue by 12 months or upon hospital shock event.")
    }
}

@Composable
fun Nds2ChapterContent() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionSubheader("National Development Strategy 2 & Vision 2030")
        Text(
            "These four Statutory Instruments represent the operational legislative foundation of Zimbabwe's National Development Strategy 2 (NDS2) and Vision 2030 goals.",
            fontSize = 13.sp,
            lineHeight = 18.sp
        )
        DetailItemCard("Energy Sufficiency", "Shifts infrastructure capex to developers and private concessionaires, expanding the national grid without straining the national fiscus.")
        DetailItemCard("Industrial Decarbonization", "Enforces energy efficiency across heavy industry, reducing production costs and generating tradeable carbon credits.")
        DetailItemCard("Clean Transport Transition", "Standardizes e-mobility infrastructure to reduce national foreign currency expenditure on imported fossil fuels.")
    }
}

@Composable
fun LegalRisksChapterContent() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionSubheader("Penalties & Corporate Liabilities")
        Text(
            "Non-compliance with SI 120, 122, or 128 exposes corporate entities and their directors to multi-layered civil, administrative, and criminal liabilities.",
            fontSize = 13.sp,
            lineHeight = 18.sp
        )
        DetailItemCard("Uniform Criminal Penalties", "Level 5 fines and up to 6 months imprisonment under SI 120 (Sec 17), SI 122 (Sec 20), and SI 128 (Sec 17).")
        DetailItemCard("Property Sales Nullity", "Stands sold in breach of SI 128 Section 7(2) are vulnerable to purchaser rescission suits and municipal permit revocations.")
        DetailItemCard("5-Year Latent Defect Exposure", "Developers remain strictly liable for electrical failures for 5 years post-handover to ZETDC under SI 128 Section 6(3).")
    }
}

@Composable
fun DealStructuringChapterContent() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionSubheader("Contractual Structuring Strategies")
        Text(
            "Legal practitioners must implement tailored contract structures to protect clients and seize new commercial opportunities.",
            fontSize = 13.sp,
            lineHeight = 18.sp
        )
        DetailItemCard("Developer EPC Contracts", "Incorporate back-to-back 5-year contractor warranties and 10% defect retention bank guarantees.")
        DetailItemCard("ESCO Energy Performance Contracts", "Draft Guaranteed Savings agreements tying contractor remuneration to verified ZWS ISO 50015 savings fulfilling the 50% mandate.")
        DetailItemCard("Independent Distribution SPVs", "Structure bankable 25-year concession consortia to meet ZERA's strict 6-month financial close milestone.")
    }
}

@Composable
fun CaseStudiesChapterContent() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionSubheader("Applied Case Precedents")
        Text(
            "Review four applied case studies in property development, industrial mining, commercial EV charging, and private mini-grids (accessible in full via the Case Studies tab).",
            fontSize = 13.sp,
            lineHeight = 18.sp
        )
        DetailItemCard("Case 1: Gated Township Backbone", "Resolving the 5-year warranty gap and avoiding stand conveyancing freezes.")
        DetailItemCard("Case 2: 4.5 MVA Mining Complex", "Structuring an ESCO Guaranteed Savings contract to satisfy the statutory 50% mandate.")
        DetailItemCard("Case 3: Highway EV Plaza", "Designing hybrid solar-grid changeovers and OCPP 2.0.1 compliance.")
        DetailItemCard("Case 4: Agricultural Mini-Grid", "Bidding for 25-year private distribution concessions under SI 128 Section 12.")
    }
}

@Composable
fun ActionChecklistChapterContent() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        SectionSubheader("The Practitioner's Immediate Action Plan")
        Text(
            "Key action items for legal practitioners to implement immediately following this CLE session:",
            fontSize = 13.sp,
            lineHeight = 18.sp
        )
        DetailItemCard("1. Client Portfolio Audit", "Review corporate clients with >=100kVA installations to initiate ISO 50001 compliance (12-month clock).")
        DetailItemCard("2. Conveyancing Precedents", "Insert ZETDC Certificate of Acceptance pre-conditions in all Sale of Land agreements.")
        DetailItemCard("3. Construction EPC Clauses", "Draft 5-year OEM back-to-back defect warranties matching SI 128 Section 6(3).")
        DetailItemCard("4. EV & Clean Tech Advisory", "Assist commercial EV operators with DNO notifications and multi-source changeover compliance.")
    }
}

@Composable
fun SectionSubheader(title: String) {
    Text(
        title,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(top = 4.dp, bottom = 2.dp)
    )
}

@Composable
fun DetailItemCard(title: String, body: String) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        shape = RoundedCornerShape(8.dp),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface)
            Spacer(modifier = Modifier.height(2.dp))
            Text(body, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, lineHeight = 15.sp)
        }
    }
}
