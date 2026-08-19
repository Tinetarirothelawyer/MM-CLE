package com.example.data.model

data class PresentationSlide(
    val id: Int,
    val slideNumber: Int,
    val title: String,
    val subtitle: String,
    val category: SlideCategory,
    val statutoryReferences: List<String>,
    val bulletPoints: List<SlideBullet>,
    val speakerNotes: String,
    val practicalImplication: String,
    val keyTakeaway: String,
    val visualType: VisualDiagramType,
    val tags: List<String>
)

enum class SlideCategory(val displayName: String, val colorHex: Long) {
    INTRODUCTION("Introduction & Overview", 0xFF0D253F),
    SI_129_SOURCES("SI 129/2026: Designated Sources", 0xFF00897B),
    SI_128_BACKBONE("SI 128/2026: Backbone Infrastructure", 0xFFD4A017),
    SI_128_CONCESSIONS("SI 128/2026: Independent Distribution", 0xFFE65100),
    SI_122_ENERGY_MGMT("SI 122/2026: Energy Management & MEPS", 0xFF1565C0),
    SI_122_SAVINGS("SI 122/2026: 50% Savings & ESCOs", 0xFF6A1B9A),
    SI_120_EV_SAFETY("SI 120/2026: EV Charging Safety", 0xFF00695C),
    SI_120_SMART_GRID("SI 120/2026: OCPP & Multi-Source", 0xFF283593),
    NDS2_ALIGNMENT("NDS2 & Vision 2030 Alignment", 0xFF2E7D32),
    LEGAL_RISKS("Legal Risks & Criminal Liabilities", 0xFFC62828),
    DEAL_STRUCTURING("Deal Structuring & Investor Advisory", 0xFF455A64),
    CASE_STUDIES("Practical Case Studies", 0xFF4E342E),
    STRATEGIC_PLAYBOOK("Legal Practitioner's Action Plan", 0xFF0D253F)
}

enum class VisualDiagramType {
    STATUTORY_MAP,
    ENERGY_SOURCE_GRID,
    BACKBONE_FLOW,
    CONCESSION_TIMELINE,
    FACILITY_RATING_PYRAMID,
    ENERGY_AUDIT_CYCLE,
    EV_SAFETY_SCHEMATIC,
    HYBRID_CHANGEOVER_DIAGRAM,
    NDS2_PILLARS,
    RISK_HEATMAP,
    CONTRACT_STRUCTURE_BOX,
    CASE_STUDY_CARD,
    ACTION_CHECKLIST
}

data class SlideBullet(
    val title: String,
    val description: String,
    val iconName: String = "check"
)

data class StatutoryInstrumentInfo(
    val number: String,
    val title: String,
    val chapter: String,
    val gazetteDate: String,
    val summary: String,
    val keyProvisions: List<KeyProvision>,
    val practicalImplications: List<String>,
    val risksAndPenalties: List<String>,
    val commercialOpportunities: List<String>,
    val nds2Alignment: String
)

data class KeyProvision(
    val section: String,
    val heading: String,
    val summary: String,
    val complianceMandate: String
)

data class CaseStudy(
    val id: String,
    val title: String,
    val scenario: String,
    val relevantSIs: List<String>,
    val legalAndCommercialIssues: List<String>,
    val riskExposure: String,
    val recommendedStructuring: List<String>,
    val draftedContractClause: String
)

data class DealStructureGuide(
    val clientType: String,
    val targetTransactions: String,
    val keyStatutoryTriggers: List<String>,
    val primaryRisksToMitigate: List<String>,
    val structuringStrategies: List<String>,
    val standardClauses: List<ContractClauseSample>
)

data class ContractClauseSample(
    val clauseTitle: String,
    val clauseText: String,
    val commentary: String
)

data class QuizQuestion(
    val id: Int,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val statutoryReference: String
)
