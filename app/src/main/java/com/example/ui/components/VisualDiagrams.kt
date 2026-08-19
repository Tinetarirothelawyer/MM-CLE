package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.VisualDiagramType
import com.example.ui.theme.*

@Composable
fun SlideVisualDiagram(type: VisualDiagramType, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)
        ),
        shape = RoundedCornerShape(16.dp),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            when (type) {
                VisualDiagramType.STATUTORY_MAP -> StatutoryMatrixDiagram()
                VisualDiagramType.ENERGY_SOURCE_GRID -> EnergySourcesGridDiagram()
                VisualDiagramType.BACKBONE_FLOW -> BackboneFlowDiagram()
                VisualDiagramType.CONCESSION_TIMELINE -> ConcessionTimelineDiagram()
                VisualDiagramType.FACILITY_RATING_PYRAMID -> FacilityRatingPyramidDiagram()
                VisualDiagramType.ENERGY_AUDIT_CYCLE -> EnergyAuditCycleDiagram()
                VisualDiagramType.EV_SAFETY_SCHEMATIC -> EvSafetySchematicDiagram()
                VisualDiagramType.HYBRID_CHANGEOVER_DIAGRAM -> HybridChangeoverDiagram()
                VisualDiagramType.NDS2_PILLARS -> Nds2PillarsDiagram()
                VisualDiagramType.RISK_HEATMAP -> RiskHeatmapDiagram()
                VisualDiagramType.CONTRACT_STRUCTURE_BOX -> ContractStructureDiagram()
                VisualDiagramType.CASE_STUDY_CARD -> CaseStudySummaryDiagram()
                VisualDiagramType.ACTION_CHECKLIST -> ActionChecklistDiagram()
            }
        }
    }
}

@Composable
fun StatutoryMatrixDiagram() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            color = NavyPrimary,
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.padding(bottom = 12.dp)
        ) {
            Text(
                "31 JULY 2026 ENERGY REFORM MATRIX",
                color = Color.White,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            MatrixItem(
                title = "SI 120 / 2026",
                subtitle = "EV Station Safety",
                badge = "CAP 10:11 / 13:19",
                color = EmeraldAccent,
                icon = Icons.Default.ElectricCar,
                modifier = Modifier.weight(1f)
            )
            MatrixItem(
                title = "SI 122 / 2026",
                subtitle = "Energy Management",
                badge = "100kVA+ / MEPS",
                color = Color(0xFF1565C0),
                icon = Icons.Default.Speed,
                modifier = Modifier.weight(1f)
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            MatrixItem(
                title = "SI 128 / 2026",
                subtitle = "Backbone Infra",
                badge = "5-Yr Warranty / Mini-Grids",
                color = GoldAccent,
                icon = Icons.Default.AccountTree,
                modifier = Modifier.weight(1f)
            )
            MatrixItem(
                title = "SI 129 / 2026",
                subtitle = "Designated Sources",
                badge = "12 Sources / CBM / Nuclear",
                color = EnergyAmber,
                icon = Icons.Default.Bolt,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun MatrixItem(
    title: String,
    subtitle: String,
    badge: String,
    color: Color,
    icon: ImageVector,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(12.dp),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(color.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(title, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface)
            Text(subtitle, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center)
            Spacer(modifier = Modifier.height(4.dp))
            Surface(
                color = color.copy(alpha = 0.1f),
                shape = RoundedCornerShape(4.dp)
            ) {
                Text(
                    badge,
                    color = color,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun EnergySourcesGridDiagram() {
    val sources = listOf(
        "Solar Energy" to Icons.Default.WbSunny,
        "Wind Energy" to Icons.Default.Air,
        "Geothermal" to Icons.Default.Terrain,
        "Biomass" to Icons.Default.Forest,
        "Biogas" to Icons.Default.LocalFireDepartment,
        "Water (Hydro)" to Icons.Default.WaterDrop,
        "Nuclear" to Icons.Default.Science,
        "Coal Bed Methane" to Icons.Default.PropaneTank,
        "Coal" to Icons.Default.FilterVintage,
        "Petroleum" to Icons.Default.LocalGasStation,
        "Ethanol" to Icons.Default.LocalDrink,
        "Waste to Energy" to Icons.Default.DeleteOutline
    )

    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            "12 STATUTORILY DESIGNATED SOURCES (SI 129/2026)",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        // 4 rows of 3 items
        for (i in sources.indices step 3) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 3.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                for (j in 0 until 3) {
                    if (i + j < sources.size) {
                        val (name, icon) = sources[i + j]
                        Surface(
                            modifier = Modifier.weight(1f),
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(8.dp),
                            border = CardDefaults.outlinedCardBorder()
                        ) {
                            Row(
                                modifier = Modifier.padding(6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(icon, contentDescription = null, tint = EmeraldAccent, modifier = Modifier.size(16.dp))
                                Text(name, fontSize = 10.sp, fontWeight = FontWeight.Medium, maxLines = 1)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BackboneFlowDiagram() {
    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            "SI 128 BACKBONE STATUTORY INFRASTRUCTURE LIFECYCLE",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        FlowStepCard(
            step = "1",
            title = "100% Developer Financing (Sec 5)",
            desc = "Developer constructs HV/MV lines, transformers, mini-subs. Capex strictly non-recoverable.",
            color = GoldAccent
        )
        FlowStepCard(
            step = "2",
            title = "14-Day ZETDC Inspection & Testing (Sec 6(4))",
            desc = "Surveyor-General GIS wayleaves & Deeds Office servitudes registered.",
            color = Color(0xFF1565C0)
        )
        FlowStepCard(
            step = "3",
            title = "Zero-Cost Handover to ZETDC (Sec 6(1))",
            desc = "Mandatory ownership transfer at zero cost. ZETDC assumes operational maintenance.",
            color = EmeraldAccent
        )
        FlowStepCard(
            step = "4",
            title = "Mandatory 5-Year Developer Warranty (Sec 6(3))",
            desc = "Developer warrants against defects for 5 full years from commissioning date.",
            color = EnergyAmber
        )
        FlowStepCard(
            step = "5",
            title = "Disposal Clearance & Transfer (Sec 7(2))",
            desc = "No stand or property can be sold or leased prior to full compliance certificate.",
            color = Color(0xFF6A1B9A)
        )
    }
}

@Composable
fun FlowStepCard(step: String, title: String, desc: String, color: Color) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(10.dp),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Row(
            modifier = Modifier.padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(color),
                contentAlignment = Alignment.Center
            ) {
                Text(step, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurface)
                Text(desc, fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
fun ConcessionTimelineDiagram() {
    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            "SI 128 (SEC 12) 25-YEAR INDEPENDENT DISTRIBUTION CONCESSIONS",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            ConcessionPhaseCard("Phase 1: Tender", "30-Day Window\nZERA Tender (40% Tech / 30% Fin / 30% Cost)", Color(0xFF1565C0), Modifier.weight(1f))
            ConcessionPhaseCard("Phase 2: Close", "<6 Months\nMandatory Financial Close deadline", EnergyAmber, Modifier.weight(1f))
            ConcessionPhaseCard("Phase 3: COD", "<12 Months\nProject Execution to Commercial Operation", EmeraldAccent, Modifier.weight(1f))
        }
        Surface(
            color = GoldContainer,
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Info, contentDescription = null, tint = OnGoldContainer, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    "25-Year Renewable Tenure | Tariffs capped at ZETDC standard rates (Sec 14)",
                    color = OnGoldContainer,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
fun ConcessionPhaseCard(title: String, desc: String, color: Color, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(8.dp),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 11.sp, color = color)
            Spacer(modifier = Modifier.height(2.dp))
            Text(desc, fontSize = 9.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, lineHeight = 12.sp)
        }
    }
}

@Composable
fun FacilityRatingPyramidDiagram() {
    val tiers = listOf(
        Triple("Category A: EP > 1.3", "High Energy Performance (Gold Tier)", EmeraldAccent),
        Triple("Category B: 1.0 < EP < 1.3", "Energy Efficient (Compliant)", EmeraldLight),
        Triple("Category C: EP = 1.0", "National Benchmark Standard", Color(0xFF1565C0)),
        Triple("Category D: 0.5 < EP < 1.0", "Not Energy Efficient (Corrective Action)", EnergyAmber),
        Triple("Category E: EP < 0.5", "Least Energy Performance (High Risk)", ErrorRed)
    )

    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            "SI 122 FACILITY RATINGS (100kVA+ DESIGNATED FACILITIES)",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        tiers.forEach { (rating, label, color) ->
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = color.copy(alpha = 0.12f),
                shape = RoundedCornerShape(8.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, color.copy(alpha = 0.5f))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(rating, fontWeight = FontWeight.Bold, fontSize = 11.sp, color = color)
                    Text(label, fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurface)
                }
            }
        }
    }
}

@Composable
fun EnergyAuditCycleDiagram() {
    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            "SI 122 ENERGY MANAGEMENT COMPLIANCE CYCLE",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            AuditStepCard("ISO 50001 Policy", "File with ZERA in 12 months", Icons.Default.Description, Color(0xFF1565C0), Modifier.weight(1f))
            AuditStepCard("3-Yr Energy Audit", "Licensed Auditor (ISO 50002)", Icons.Default.FindInPage, EmeraldAccent, Modifier.weight(1f))
            AuditStepCard("50% Savings Mandate", "Execute >=50% in 3 years!", Icons.Default.TrendingDown, ErrorRed, Modifier.weight(1f))
        }
        Surface(
            color = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(8.dp),
            border = CardDefaults.outlinedCardBorder(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Text("Revolving Savings Fund (Sec 8)", fontSize = 10.sp, fontWeight = FontWeight.SemiBold, color = EmeraldAccent)
                Text("•", color = MaterialTheme.colorScheme.outline)
                Text("Accredited ESCOs (Sec 19)", fontSize = 10.sp, fontWeight = FontWeight.SemiBold, color = GoldAccent)
                Text("•", color = MaterialTheme.colorScheme.outline)
                Text("Carbon Finance (Sec 9(2))", fontSize = 10.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF6A1B9A))
            }
        }
    }
}

@Composable
fun AuditStepCard(title: String, desc: String, icon: ImageVector, color: Color, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(8.dp),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column(
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.height(4.dp))
            Text(title, fontWeight = FontWeight.Bold, fontSize = 10.sp, textAlign = TextAlign.Center)
            Text(desc, fontSize = 8.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun EvSafetySchematicDiagram() {
    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            "SI 120 EV CHARGING MANDATORY SAFETY INTERLOCKS",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            SafetyPillCard("IP65 Enclosure", "Weatherproof outdoor rating (IEC 60529)", EmeraldAccent, Modifier.weight(1f))
            SafetyPillCard("RCD DC >6mA", "Voltage-independent DC isolation", ErrorRed, Modifier.weight(1f))
            SafetyPillCard("TN-C-S Earthing", "Fail-to-safe earth monitoring", Color(0xFF1565C0), Modifier.weight(1f))
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            SafetyPillCard("Socket >= 800mm", "Finished ground height clearance", GoldAccent, Modifier.weight(1f))
            SafetyPillCard("5m Max Tether", "Vehicle within 5m of supply point", EnergyAmber, Modifier.weight(1f))
            SafetyPillCard("Annual ZERA Chk", "Mandatory 12-month recertification", Color(0xFF6A1B9A), Modifier.weight(1f))
        }
    }
}

@Composable
fun SafetyPillCard(title: String, desc: String, color: Color, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(8.dp),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column(modifier = Modifier.padding(6.dp)) {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 10.sp, color = color)
            Text(desc, fontSize = 8.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, lineHeight = 10.sp)
        }
    }
}

@Composable
fun HybridChangeoverDiagram() {
    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            "SI 120 (SEC 9) MULTI-SOURCE HYBRID POWER CHANGEOVER",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            SourceChip("Solar PV", EmeraldAccent)
            SourceChip("ZETDC Grid", Color(0xFF1565C0))
            SourceChip("BESS Battery", GoldAccent)
            SourceChip("GenSet", EnergyAmber)
        }
        Icon(
            Icons.Default.KeyboardArrowDown,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Surface(
            color = NavyPrimary,
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(Icons.Default.AltRoute, contentDescription = null, tint = GoldLight, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    "Mandatory Interlocked Changeover Switch with Active Source Indicator",
                    color = Color.White,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }
        }
        Icon(
            Icons.Default.KeyboardArrowDown,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Surface(
            color = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(8.dp),
            border = CardDefaults.outlinedCardBorder(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "EV Charging Station (EVSE) -> Smart OCPP 2.0.1 / ISO 15118 V2G Vehicle Connection",
                fontSize = 10.sp,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(6.dp)
            )
        }
    }
}

@Composable
fun SourceChip(name: String, color: Color) {
    Surface(
        color = color.copy(alpha = 0.15f),
        shape = RoundedCornerShape(6.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, color.copy(alpha = 0.4f))
    ) {
        Text(name, color = color, fontSize = 9.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp))
    }
}

@Composable
fun Nds2PillarsDiagram() {
    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            "NDS2 & VISION 2030 STRATEGIC ALIGNMENT",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            Nds2Card("Energy Security", "SI 128 private distribution closes 2GW gap", EmeraldAccent, Modifier.weight(1f))
            Nds2Card("Clean Transition", "SI 129 CBM, Waste-to-Energy, Solar", Color(0xFF1565C0), Modifier.weight(1f))
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            Nds2Card("Decarbonization", "SI 122 50% savings & Carbon Finance", EnergyAmber, Modifier.weight(1f))
            Nds2Card("Clean Transport", "SI 120 e-mobility lowers fuel import bill", Color(0xFF6A1B9A), Modifier.weight(1f))
        }
    }
}

@Composable
fun Nds2Card(pillar: String, detail: String, color: Color, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(8.dp),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            Text(pillar, fontWeight = FontWeight.Bold, fontSize = 11.sp, color = color)
            Spacer(modifier = Modifier.height(2.dp))
            Text(detail, fontSize = 9.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun RiskHeatmapDiagram() {
    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            "COMPREHENSIVE LEGAL RISK & LIABILITY HEATMAP",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        RiskRow("Level 5 Fines & 6 Months Prison", "Uniform Criminal Penalties (SI 120, 122, 128)", ErrorRed)
        RiskRow("Property Sale Bar (SI 128 Sec 7(2))", "Contract Nullity & Municipal Permit Freezes", Color(0xFFD32F2F))
        RiskRow("5-Year Latent Defect Warranty", "Uncapped Developer Liability post-ZETDC handover", EnergyAmber)
        RiskRow("Compulsory EV Station Decommissioning", "Overdue annual assessment or shock hospitalisation", Color(0xFFF57C00))
    }
}

@Composable
fun RiskRow(title: String, desc: String, color: Color) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = color.copy(alpha = 0.1f),
        shape = RoundedCornerShape(6.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, color.copy(alpha = 0.3f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(color)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 10.sp, color = color)
                Text(desc, fontSize = 8.sp, color = MaterialTheme.colorScheme.onSurface)
            }
        }
    }
}

@Composable
fun ContractStructureDiagram() {
    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            "CORE TRANSACTIONAL STRUCTURING VEHICLES",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        ContractBoxRow("Developer EPC Agreement", "Back-to-back 5-yr OEM warranties, 10% retention bank guarantee", GoldAccent)
        ContractBoxRow("ESCO Energy Performance Contract", "Guaranteed Savings Model satisfying the statutory 50% mandate", EmeraldAccent)
        ContractBoxRow("Independent Distribution SPV", "25-Yr Concession, Bulk ZETDC PPA, Tariff cap structuring", Color(0xFF1565C0))
        ContractBoxRow("EV Charging Site Lease", "DNO impact approval, IP65/RCD compliance, multi-source interlock", EnergyAmber)
    }
}

@Composable
fun ContractBoxRow(title: String, desc: String, color: Color) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(6.dp),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Row(
            modifier = Modifier.padding(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(28.dp)
                    .background(color, RoundedCornerShape(2.dp))
            )
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurface)
                Text(desc, fontSize = 8.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
fun CaseStudySummaryDiagram() {
    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            "4 APPLIED PRECEDENT SCENARIOS",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            CaseBadge("Case 1: Property", "Backbone & 5-Yr Warranty", GoldAccent, Modifier.weight(1f))
            CaseBadge("Case 2: Mining", "4.5 MVA & 50% ESCO", EmeraldAccent, Modifier.weight(1f))
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            CaseBadge("Case 3: EV Hub", "Hybrid Solar + Changeover", Color(0xFF1565C0), Modifier.weight(1f))
            CaseBadge("Case 4: Mini-Grid", "25-Yr Concession Tender", EnergyAmber, Modifier.weight(1f))
        }
    }
}

@Composable
fun CaseBadge(title: String, desc: String, color: Color, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        color = color.copy(alpha = 0.1f),
        shape = RoundedCornerShape(6.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, color.copy(alpha = 0.3f))
    ) {
        Column(modifier = Modifier.padding(6.dp)) {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 10.sp, color = color)
            Text(desc, fontSize = 8.sp, color = MaterialTheme.colorScheme.onSurface)
        }
    }
}

@Composable
fun ActionChecklistDiagram() {
    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            "PRACTITIONER IMMEDIATE ACTION PLAYBOOK",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        ChecklistActionItem("1. 100kVA+ Client Audit", "Initiate ZWS ISO 50001 EnMS & appoint licensed Energy Manager")
        ChecklistActionItem("2. Property Precedent Update", "Insert ZETDC Certificate condition and 5-yr defect warranty")
        ChecklistActionItem("3. Commercial EV Site Reviews", "Verify IP65, 6mA DC RCDs, and multi-source changeover switches")
        ChecklistActionItem("4. Concession & Carbon Advisory", "Structure SPVs for ZERA 25-yr mini-grid tenders & Article 6 credits")
    }
}

@Composable
fun ChecklistActionItem(action: String, detail: String) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(6.dp),
        border = CardDefaults.outlinedCardBorder()
    ) {
        Row(
            modifier = Modifier.padding(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = EmeraldAccent, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Column {
                Text(action, fontWeight = FontWeight.Bold, fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurface)
                Text(detail, fontSize = 8.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
