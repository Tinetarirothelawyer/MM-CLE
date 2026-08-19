package com.example.data.repository

import com.example.data.model.*

object TrainingDataProvider {

    const val PRESENTER_NAME = "Tinetariro B. Mushoriwa"
    const val PRESENTER_TITLE = "Legal Practitioner, Energy Law Specialist"
    const val CLE_TOPIC = "Navigating Zimbabwe's 2026 Energy Regulatory Shift: Practical Implications, Deal Structuring, and Compliance Under SI 120, SI 122, SI 128 & SI 129 of 2026"
    const val EVENT_DATE = "August 2026"

    val masterSlides: List<PresentationSlide> = listOf(
        PresentationSlide(
            id = 1,
            slideNumber = 1,
            title = "Landmark Energy Regulatory Reforms in Zimbabwe",
            subtitle = "Executive CLE Masterclass on SI 120, 122, 128 & 129 of 2026",
            category = SlideCategory.INTRODUCTION,
            statutoryReferences = listOf("Statutory Instruments Gazetted 31 July 2026", "Electricity Act [Cap 13:19]", "Energy Regulatory Act [Cap 13:23]"),
            bulletPoints = listOf(
                SlideBullet("Presenter", "Tinetariro B. Mushoriwa — CLE Training Session for Legal Practitioners", "person"),
                SlideBullet("Regulatory Paradigm Shift", "Four interlinked Statutory Instruments redefining energy development, management, and private investment.", "balance"),
                SlideBullet("Core Objectives", "Decipher compliance mandates, mitigate criminal & commercial liabilities, structure bankable energy transactions, and align with NDS2.", "flag")
            ),
            speakerNotes = "Welcome colleagues. Today we unpack four pivotal Statutory Instruments published on 31 July 2026 that collectively re-architect Zimbabwe's energy, property, and industrial landscapes. As legal practitioners, our duty is twofold: ensure our corporate and property clients avoid severe regulatory and criminal traps, and actively guide investors in seizing the groundbreaking commercial concessions and financing mechanisms created by these laws.",
            practicalImplication = "Failure to integrate these four SIs into property development agreements, industrial EPC contracts, and corporate governance now triggers immediate criminal liability, permit revocation, or costly stranded assets.",
            keyTakeaway = "Energy regulation is no longer a technical utility domain; it is now an active legal compliance and deal-structuring imperative across real estate, mining, manufacturing, and transport.",
            visualType = VisualDiagramType.STATUTORY_MAP,
            tags = listOf("CLE", "Overview", "Mushoriwa", "2026 Reforms")
        ),
        PresentationSlide(
            id = 2,
            slideNumber = 2,
            title = "The 2026 Quad-Regulatory Architecture",
            subtitle = "Interconnected Statutory Matrix Governing Clean Energy & Infrastructure",
            category = SlideCategory.INTRODUCTION,
            statutoryReferences = listOf("SI 120/2026", "SI 122/2026", "SI 128/2026", "SI 129/2026"),
            bulletPoints = listOf(
                SlideBullet("SI 129/2026 — Designated Energy Sources", "Extends statutory umbrella to 12 energy sources including Nuclear, CBM, Waste-to-Energy, Geothermal & Biogas.", "bolt"),
                SlideBullet("SI 128/2026 — Backbone Infrastructure", "Mandates developer funding of HV/MV networks with zero-cost handover to ZETDC and 5-yr warranty; introduces 25-yr Independent Distribution Concessions.", "account_tree"),
                SlideBullet("SI 122/2026 — Energy Management & Audits", "Mandatory ISO 50001 policies, licensed Energy Managers, 3-yr audits, and legally enforceable 50% savings realisation for 100kVA+ facilities.", "speed"),
                SlideBullet("SI 120/2026 — EV Charging Station Safety", "Rigorous safety standards, mandatory IP65/RCD DC protection, multi-source interlock changeovers, and annual ZERA safety assessments.", "ev_station")
            ),
            speakerNotes = "Notice how these four instruments form an integrated ecosystem: SI 129 expands what counts as designated energy; SI 128 privatizes distribution grid expansion while protecting ZETDC's network monopoly; SI 122 curbs demand by mandating efficiency at high-consuming facilities; and SI 120 prepares national infrastructure for the e-mobility transition.",
            practicalImplication = "Lawyers must cross-reference all four instruments during due diligence for industrial acquisitions, residential township developments, and clean-tech projects.",
            keyTakeaway = "No developer, factory, mine, or fleet operator can execute transactions in silos without triggering at least two of these statutory instruments.",
            visualType = VisualDiagramType.STATUTORY_MAP,
            tags = listOf("Statutory Matrix", "Architecture", "Holistic Review")
        ),
        PresentationSlide(
            id = 3,
            slideNumber = 3,
            title = "SI 129 of 2026: Designated Energy Sources",
            subtitle = "Broadening the Horizon for Clean Tech & Unconventional Energy Deals",
            category = SlideCategory.SI_129_SOURCES,
            statutoryReferences = listOf("SI 129/2026 (Sec 2)", "Energy Regulatory Act [Chapter 13:23] (Sec 7)"),
            bulletPoints = listOf(
                SlideBullet("12 Statutorily Designated Sources", "Solar, Wind, Geothermal, Biomass, Biogas, Water, Nuclear, Coal Bed Methane (CBM), Coal, Petroleum Products, Ethanol, Waste to Energy.", "auto_awesome"),
                SlideBullet("Legal & Regulatory Status", "Brings emerging and frontier technologies under ZERA's direct regulatory, licensing, tariff, and incentive oversight.", "gavel"),
                SlideBullet("Commercial Unlocking", "Enables formal Power Purchase Agreements (PPAs), green bond issuances, and private concession models for CBM, nuclear power studies, geothermal wells, and municipal waste-to-energy.", "trending_up")
            ),
            speakerNotes = "Under Section 7 of the Energy Regulatory Act, designating an energy source formally activates ZERA's statutory regulatory powers over that domain. Notice the inclusion of Nuclear, Coal Bed Methane (CBM), Geothermal, and Waste-to-Energy. This gives immediate legal standing for off-grid IPPs, municipal waste conversion projects in Harare/Bulawayo, and Matabeleland CBM extraction ventures.",
            practicalImplication = "Drafting PPAs and concession contracts for biogas, waste-to-energy, or CBM now requires compliance with ZERA standard licensing frameworks and tariff approval mechanisms.",
            keyTakeaway = "SI 129 removes legal ambiguity for frontier energy projects, paving the way for institutional capital, carbon finance, and specialized project finance structures.",
            visualType = VisualDiagramType.ENERGY_SOURCE_GRID,
            tags = listOf("SI 129", "Designated Sources", "Nuclear", "CBM", "Waste-to-Energy")
        ),
        PresentationSlide(
            id = 4,
            slideNumber = 4,
            title = "SI 128 of 2026: Backbone Infrastructure & Handover",
            subtitle = "The 'Zero-Cost Vesting' Mandate and 5-Year Developer Warranty",
            category = SlideCategory.SI_128_BACKBONE,
            statutoryReferences = listOf("SI 128/2026 (Sec 3, 5, 6, 7)", "Electricity Act [Chapter 13:19] (Sec 65)"),
            bulletPoints = listOf(
                SlideBullet("Universal Developer Mandate (Sec 5)", "Every land developer in areas with water/roads must construct HV/MV lines, transformers, mini-substations, trenching, and protective structures at 100% their own cost.", "build"),
                SlideBullet("Non-Recoverable Costs (Sec 5(5))", "Costs are legally non-recoverable from ZETDC and cannot be offset against future bulk utility tariffs.", "block"),
                SlideBullet("Mandatory Handover & 5-Year Warranty (Sec 6)", "Developer must transfer ownership to ZETDC at NO COST after inspection (14-day window), AND warrant infrastructure against defects for 5 full years.", "verified_user"),
                SlideBullet("Disposal Bar (Sec 7(2))", "No stand, property, or unit can be sold, leased, or disposed of until full compliance certification is obtained.", "lock")
            ),
            speakerNotes = "This is a monumental shift for the real estate sector. Historically, developers negotiated cost-sharing or connection credits with ZETDC. Under Section 5(5), infrastructure costs are strictly non-recoverable. Crucially, Section 6(3) imposes a mandatory 5-year warranty on the developer from commissioning. If a transformer fails in Year 4, the developer is legally bound to regularise it. Furthermore, Section 7(2) invalidates or halts property sales prior to certification.",
            practicalImplication = "Lawyers drafting developer-contractor EPC agreements MUST back-to-back the 5-year warranty with equipment suppliers and retain defect liability reserves from contractors.",
            keyTakeaway = "Property developers bear full capital expenditure, mandatory zero-cost vesting to ZETDC, and a 5-year statutory warranty; failure halts all land sales.",
            visualType = VisualDiagramType.BACKBONE_FLOW,
            tags = listOf("SI 128", "Backbone", "5-Year Warranty", "Handover", "Real Estate")
        ),
        PresentationSlide(
            id = 5,
            slideNumber = 5,
            title = "SI 128 of 2026: Independent Distribution Concessions",
            subtitle = "Unlocking 25-Year Private Micro-Grid & Reticulation Rights",
            category = SlideCategory.SI_128_CONCESSIONS,
            statutoryReferences = listOf("SI 128/2026 (Sec 12, 13, 14 & Schedule)"),
            bulletPoints = listOf(
                SlideBullet("Private Reticulation of Unserved Areas (Sec 12)", "Private companies can be licensed to build, operate, meter, and bill electricity in unserved zones under 25-year renewable concessions.", "hub"),
                SlideBullet("Competitive Bidding Framework", "Tender Committee (ZERA, Ministry, ZETDC): 30-day bidding window evaluated on Technical (40%), Financial (30%), and Cost (30%).", "how_to_reg"),
                SlideBullet("Power Sourcing & Generation Rights (Sec 12(4))", "Licensee can purchase bulk power from ZETDC, contract with IPPs, or invest in captive generation (with generation licence).", "electric_bolt"),
                SlideBullet("Strict Milestones & Tariff Caps (Sec 14, Sched)", "Financial close in <6 months; Project execution in <12 months. End-user tariffs are capped at ZETDC standard rates.", "timer")
            ),
            speakerNotes = "Section 12 opens up unprecedented opportunities for private utility concessions. For unserved farming settlements, mining towns, growth points, or large private gated communities, private investors can operate mini-utilities. Notice the tight statutory clock: 6 months to reach financial close and 12 months to complete execution. As legal counsel, we must structure robust SPVs, secure bulk supply agreements, and model returns within the capped standard tariff framework.",
            practicalImplication = "Legal counsel can now advise private utility consortia on structuring 25-year concession SPVs, drafting wheeling/bulk supply agreements with ZETDC, and structuring project finance.",
            keyTakeaway = "SI 128 democratizes distribution by establishing a formal 25-year private mini-grid concession regime, opening immense deal-making potential for infrastructure funds.",
            visualType = VisualDiagramType.CONCESSION_TIMELINE,
            tags = listOf("SI 128", "Concessions", "Mini-Grid", "25-Year License", "Tender")
        ),
        PresentationSlide(
            id = 6,
            slideNumber = 6,
            title = "SI 122 of 2026: Energy Management for Designated Facilities",
            subtitle = "Mandatory 100kVA+ Thresholds, ISO 50001 Policies & MEPS Compliance",
            category = SlideCategory.SI_122_ENERGY_MGMT,
            statutoryReferences = listOf("SI 122/2026 (Sec 3, 4, 5, 6, First & Second Schedules)"),
            bulletPoints = listOf(
                SlideBullet("Designated Facility Threshold (Sec 2, 3)", "Applies to all facilities with installed capacity >= 100kVA or Maximum Demand customers (factories, mines, farms, commercial buildings, plants).", "factory"),
                SlideBullet("Facility Ratings (First Schedule)", "ZERA ratings: Category A (EP > 1.3 High Performance) down to Category E (EP < 0.5 Least Performance; National benchmark = 1.0).", "leaderboard"),
                SlideBullet("Mandatory Energy Management Policy (Sec 6)", "Must comply with ZWS ISO 50001, file with ZERA within 12 months (existing) or prior to grid connection (new facilities).", "description"),
                SlideBullet("MEPS Industrial Standards (Sec 5, Second Sched)", "Prohibits import/sale/lease of non-compliant 3-phase motors, chillers, boilers, transformers, ACs, pumps, and compressors without Certificate of Conformity.", "shield")
            ),
            speakerNotes = "Section 3 captures virtually every medium-to-large business in Zimbabwe. Any facility with 100kVA installed capacity or maximum demand status is now a Designated Facility. They have 12 months to file a ZWS ISO 50001 compliant energy management policy and appoint an accredited Energy Manager. Furthermore, procurement teams cannot import or lease equipment without certificates of conformity against IEC MEPS standards.",
            practicalImplication = "Corporate M&A due diligence must now verify facility rating, ISO 50001 policy filing, and MEPS import compliance to avoid operational shutdowns and criminal fines.",
            keyTakeaway = "Energy management is now a statutory corporate governance duty under ISO 50001 with strict equipment import barriers under MEPS.",
            visualType = VisualDiagramType.FACILITY_RATING_PYRAMID,
            tags = listOf("SI 122", "100kVA", "ISO 50001", "MEPS", "Designated Facility")
        ),
        PresentationSlide(
            id = 7,
            slideNumber = 7,
            title = "SI 122 of 2026: Mandatory 50% Savings & ESCO Contracts",
            subtitle = "3-Year Energy Audits, Revolving Savings Fund & Carbon Monetization",
            category = SlideCategory.SI_122_SAVINGS,
            statutoryReferences = listOf("SI 122/2026 (Sec 7, 8, 9, 10, 15, 19)"),
            bulletPoints = listOf(
                SlideBullet("Mandatory 3-Year Audits (Sec 7)", "Conducted by licensed Category A/B Energy Auditors under ZWS ISO 50002; report filed within 30 days.", "find_in_page"),
                SlideBullet("Statutory 50% Savings Mandate (Sec 9(1))", "Facility owners MUST realize at least 50% of the energy savings opportunities identified in the audit report within 3 years!", "trending_down"),
                SlideBullet("Revolving Energy Savings Fund (Sec 8(2))", "Energy efficiency investment plans submitted to ZERA may access concessional financing via the national Revolving Fund.", "savings"),
                SlideBullet("Energy Service Companies (ESCOs) (Sec 19)", "Accreditation of ESCOs to deliver turnkey retrofits, Energy Performance Contracts (EPCs), and Carbon Finance integration (Sec 9(2)).", "handshake")
            ),
            speakerNotes = "Section 9(1) is the most critical enforcement provision in SI 122: facilities are legally mandated to execute at least 50% of identified savings within three years. This makes Energy Performance Contracting with ESCOs a legal necessity. We can advise clients to structure guaranteed savings contracts where ESCOs finance the retrofits and recover costs through verified energy savings.",
            practicalImplication = "Lawyers must draft Energy Performance Contracts (EPCs) for industrial clients that guarantee the statutory 50% savings threshold while allocating M&V risk to licensed ESCOs.",
            keyTakeaway = "The 50% savings realisation mandate transforms energy efficiency from a voluntary cost-saving initiative into a legally enforceable statutory compliance target.",
            visualType = VisualDiagramType.ENERGY_AUDIT_CYCLE,
            tags = listOf("SI 122", "50% Savings", "ESCO", "Audit", "Revolving Fund")
        ),
        PresentationSlide(
            id = 8,
            slideNumber = 8,
            title = "SI 120 of 2026: Electric Vehicle Charging Safety",
            subtitle = "Technical Architecture, Electrical Protections & Consumer Safeguards",
            category = SlideCategory.SI_120_EV_SAFETY,
            statutoryReferences = listOf("SI 120/2026 (Sec 3, 5, 6, 8, 10)", "Electricity Act [Cap 13:19]"),
            bulletPoints = listOf(
                SlideBullet("Scope & Application (Sec 3)", "Applies to importers, retailers, contractors, installers, and owners of EV charging stations across Zimbabwe.", "commute"),
                SlideBullet("Rigorous Safety & Earthing (Sec 5)", "Mandates dedicated final sub-circuits, TN-C-S (MEN) earthing, fail-to-safe earth monitoring, Mode 3/4 sockets >=800mm height, and IP65 for outdoor equipment.", "security"),
                SlideBullet("DC Fault Protection (Sec 5(2)(i))", "Voltage-independent RCD with DC fault protection isolating supply at >6mA DC leakage current to prevent dangerous blinding of standard breakers.", "sensors"),
                SlideBullet("Prohibited Charging Practices (Sec 8)", "Strict criminal ban on unapproved adaptors, cascading leads, extension cords, multiple EVs per outlet, and charging outside formal stations.", "cancel")
            ),
            speakerNotes = "With the rise of electric mobility in Zimbabwe, SI 120 sets stringent engineering standards. Crucially, Section 5(2)(i) mandates RCDs capable of detecting and isolating DC residual currents above 6mA. Why? Because DC leakage from EV batteries can 'blind' standard Type A AC residual current devices, creating lethal fire and shock risks. Section 8 strictly prohibits improvising EV charging using extension cords or splitters.",
            practicalImplication = "Commercial properties, shopping malls, service stations, and fleet depots must overhaul their EV installations to meet IP65, 800mm height, and 6mA DC RCD compliance.",
            keyTakeaway = "SI 120 eliminates informal and dangerous EV charging practices, imposing strict electrical engineering baselines and equipment conformity declarations.",
            visualType = VisualDiagramType.EV_SAFETY_SCHEMATIC,
            tags = listOf("SI 120", "EV Safety", "RCD 6mA", "IP65", "E-Mobility")
        ),
        PresentationSlide(
            id = 9,
            slideNumber = 9,
            title = "SI 120 of 2026: Smart Grid & Multi-Source Hybrid Power",
            subtitle = "OCPP Interoperability, V2G Standards & Mandatory Changeover Interlocks",
            category = SlideCategory.SI_120_SMART_GRID,
            statutoryReferences = listOf("SI 120/2026 (Sec 6, 7, 9, 11 & Schedule)"),
            bulletPoints = listOf(
                SlideBullet("Multi-Source Integration (Sec 9)", "Where >=2 electricity sources supply a station (e.g. Solar PV + Grid + Generator), interface through a changeover switch indicating the active power source.", "alt_route"),
                SlideBullet("Smart Grid & OCPP Upgrades (Sec 7(8))", "EVSE must support Open Charge Point Protocol (OCPP), ISO 15118-20 (Vehicle-to-Grid V2G), and IEC 63110/63119 roaming.", "cloud_sync"),
                SlideBullet("Commercial DNO Impact Assessment (Sec 6(4))", "Commercial EV operators MUST notify the Distribution Network Operator (ZETDC) for grid stability and impact assessment prior to connection.", "contact_page"),
                SlideBullet("Mandatory Annual Assessments (Sec 7)", "Annual safety inspection by certified inspector; immediate shutdown if overdue by 12 months or if a shock hospitalisation occurs.", "calendar_month")
            ),
            speakerNotes = "Section 9 tackles Zimbabwe's unique power reality where businesses combine Solar PV, battery storage, diesel generators, and the national grid. The law strictly requires an indicated changeover interlock to prevent back-feeding. Furthermore, commercial stations must support OCPP communication and V2G (Vehicle-to-Grid) under ISO 15118-20, allowing EVs to feed power back into the grid during peak deficit hours.",
            practicalImplication = "Operators planning commercial EV charging hubs must secure DNO approval, install source-indicating changeover switches, and implement annual recertification protocols.",
            keyTakeaway = "Smart-grid compatibility, V2G readiness, and multi-source electrical safety are now statutory prerequisites for commercial EV station deployment.",
            visualType = VisualDiagramType.HYBRID_CHANGEOVER_DIAGRAM,
            tags = listOf("SI 120", "Smart Grid", "OCPP", "V2G", "Changeover", "Hybrid Solar")
        ),
        PresentationSlide(
            id = 10,
            slideNumber = 10,
            title = "Alignment with NDS2 & Vision 2030",
            subtitle = "Strategic Anchoring in Zimbabwe's National Development Blueprint",
            category = SlideCategory.NDS2_ALIGNMENT,
            statutoryReferences = listOf("National Development Strategy 2 (NDS2)", "Vision 2030", "National Energy Policy", "Zimbabwe NDC / Climate Act"),
            bulletPoints = listOf(
                SlideBullet("Energy Security & Self-Sufficiency", "SI 128 (private distribution) & SI 129 (diversified sources: CBM, solar, hydro, nuclear) directly close the national generation and transmission gap.", "military_tech"),
                SlideBullet("Green Industrialisation & Decarbonisation", "SI 122 drives industrial competitiveness by cutting energy waste per unit of output and generating tradeable carbon credits (Article 6 / Paris Agreement).", "nature_people"),
                SlideBullet("Sustainable Infrastructure & Urban Planning", "SI 128 guarantees modern electrified housing estates without relying solely on constrained state utility budgets.", "apartment"),
                SlideBullet("E-Mobility & Clean Transport Transition", "SI 120 enables nationwide EV rollout, reducing national foreign currency expenditure on imported petroleum products.", "electric_car")
            ),
            speakerNotes = "Zimbabwe's National Development Strategy 2 (NDS2) focuses on economic resilience, infrastructure expansion, and sustainable industrialisation towards Vision 2030. These four SIs are not isolated technical rules; they are the core legislative engine driving NDS2. They mobilize private capital to relieve state balance sheets, lower national import bills, and position Zimbabwe as a regional leader in green energy.",
            practicalImplication = "Investors aligning their deal proposals with NDS2 priorities (e.g. green jobs, import substitution, CBM/solar investment) gain significant regulatory goodwill and expedited ZERA processing.",
            keyTakeaway = "These regulations operationalize NDS2's goals of energy sufficiency, industrial decarbonization, private sector-led grid expansion, and clean mobility.",
            visualType = VisualDiagramType.NDS2_PILLARS,
            tags = listOf("NDS2", "Vision 2030", "Policy Alignment", "Decarbonization")
        ),
        PresentationSlide(
            id = 11,
            slideNumber = 11,
            title = "Legal Risk, Liability & Enforcement Matrix",
            subtitle = "Criminal Sanctions, Permit Freezes & Corporate Officer Exposure",
            category = SlideCategory.LEGAL_RISKS,
            statutoryReferences = listOf("SI 120 (Sec 12, 17)", "SI 122 (Sec 18, 20)", "SI 128 (Sec 5(6), 6(3), 7(2), 17)"),
            bulletPoints = listOf(
                SlideBullet("Criminal Sanctions (Level 5 & Imprisonment)", "Contraventions across SI 120, SI 122, and SI 128 attract criminal conviction, Level 5 fines, and up to 6 months imprisonment for non-compliant directors and operators.", "gavel"),
                SlideBullet("Property Transaction Freeze (SI 128 Sec 7(2))", "Statutory bar on selling, leasing, or transferring stands/units without full certification; local authorities will withhold development and subdivision permits.", "no_accounts"),
                SlideBullet("5-Year Latent Defect Warranty (SI 128 Sec 6(3))", "Uncapped financial exposure for developers if transformers, cables, or substations fail within 5 years post-handover to ZETDC.", "warning"),
                SlideBullet("Mandatory Facility Re-Audits & Shutdowns", "ZERA power to conduct unannounced verification audits, cancel licenses (Sec 18), and seize non-compliant EV charging stations (SI 120 Sec 12).", "health_and_safety")
            ),
            speakerNotes = "Colleagues, we must advise our boards and corporate clients that compliance is non-negotiable. Notice the uniform criminal penalty across SI 120, 122, and 128: Level 5 fines and up to 6 months imprisonment. But beyond criminal exposure, the commercial risks are devastating: a developer who starts selling stands before ZETDC certification faces contract voidance, buyer damages claims, and permit revocation by local authorities.",
            practicalImplication = "Corporate governance policies must mandate annual compliance audits, and property conveyancers must require ZETDC acceptance certificates before passing transfer.",
            keyTakeaway = "Non-compliance carries triple jeopardy: criminal prosecution of directors, administrative revocation of permits/licenses, and commercial invalidation of property transactions.",
            visualType = VisualDiagramType.RISK_HEATMAP,
            tags = listOf("Risks", "Penalties", "Level 5", "Warranty", "Corporate Liability")
        ),
        PresentationSlide(
            id = 12,
            slideNumber = 12,
            title = "Structuring Deals & Advising Investors",
            subtitle = "Transactional Playbook for Energy, Real Estate & Industrial Clients",
            category = SlideCategory.DEAL_STRUCTURING,
            statutoryReferences = listOf("Contract Law", "Energy Regulatory Act", "Companies and Other Business Entities Act [Cap 24:31]"),
            bulletPoints = listOf(
                SlideBullet("Real Estate Developer EPC Contracts", "Incorporate mandatory back-to-back 5-year OEM warranties, step-in rights, and escrow defect retention funds to shield developer from SI 128 Sec 6 liability.", "architecture"),
                SlideBullet("ESCO Energy Performance Contracts (EPCs)", "Draft Shared Savings / Guaranteed Savings agreements tying contractor remuneration to verified ZWS ISO 50015 savings, fulfilling the statutory 50% mandate.", "payments"),
                SlideBullet("Independent Distribution SPVs (SI 128 Sec 12)", "Structure bankable 25-year concession entities with tripartite agreements (SPV, ZERA, ZETDC Bulk PPA), modeling tariff caps and Capex recovery.", "hub"),
                SlideBullet("EV Commercial Hub Agreements", "Draft lease and co-location agreements with mandatory IP65/RCD compliance, DNO approvals, multi-source changeovers, and insurance indemnity for battery shocks.", "local_gas_station")
            ),
            speakerNotes = "Here is our core advisory value as lawyers. When advising a developer, ensure their contractor agreement explicitly includes a 5-year warranty matching Section 6(3) with bank guarantees. When advising an industrial client, structure an ESCO contract that guarantees the 50% statutory reduction under SI 122 Section 9. When advising an investor bidding for a 25-year independent distribution concession, model the 6-month financial close requirement into the shareholder agreement.",
            practicalImplication = "Energy legal practice must evolve from basic contract drafting to sophisticated regulatory risk allocation, bankable project finance modeling, and statutory compliance warranties.",
            keyTakeaway = "Lawyers who understand these 4 SIs can create high-margin advisory offerings in concession bidding, ESCO performance structuring, and developer risk mitigation.",
            visualType = VisualDiagramType.CONTRACT_STRUCTURE_BOX,
            tags = listOf("Deal Structuring", "PPA", "ESCO Contracts", "SPV", "Concessions")
        ),
        PresentationSlide(
            id = 13,
            slideNumber = 13,
            title = "Practical Case Studies & Precedents",
            subtitle = "Applied Scenarios Across Property, Mining, E-Mobility & Concessions",
            category = SlideCategory.CASE_STUDIES,
            statutoryReferences = listOf("Case Study 1-4 Analysis", "SI 120, 122, 128, 129 Precedents"),
            bulletPoints = listOf(
                SlideBullet("Case 1: Gated Township Backbone Dispute", "Developer fails to get ZETDC certification before selling stands. Result: Local authority halts title transfers; contractor insolvencies trigger 5-year warranty claims.", "home_work"),
                SlideBullet("Case 2: Great Dyke Mining Facility (2.5 MVA)", "Facility audits reveal 32% energy waste in crushing circuits. Mine enters 5-year ESCO EPC, achieving 52% savings, accessing Revolving Fund, and monetizing carbon credits.", "precision_manufacturing"),
                SlideBullet("Case 3: Highway EV Fast-Charging Plaza", "Investor deploys 150kW DC chargers with 100kW Solar + Grid hybrid setup. Compliance achieved via source-indicating changeover, IP65 rating, and OCPP 2.0.1 smart billing.", "ev_station"),
                SlideBullet("Case 4: Agricultural Growth Point Concession", "Private consortium wins 25-year SI 128 concession to reticulate 4,000 unserved farming stands, sourcing power via 5MW solar IPP + ZETDC bulk backup.", "agriculture")
            ),
            speakerNotes = "Let's examine four real-world scenarios. In Case 1, a developer who failed to secure GIS wayleaves and Deeds Office registrations was blocked by the Deeds Office under Section 7(2). In Case 2, an energy-intensive mine used SI 122's ESCO provisions to turn a regulatory burden into a multi-million-dollar cost saving and carbon revenue stream. Case 3 demonstrates how to legally structure hybrid multi-source EV plazas without violating Section 9.",
            practicalImplication = "These case studies provide concrete templates that practitioners can replicate when advising boards, investors, and public institutions.",
            keyTakeaway = "Proactive legal structuring turns regulatory obligations into defensible commercial advantages and profitable investment vehicles.",
            visualType = VisualDiagramType.CASE_STUDY_CARD,
            tags = listOf("Case Studies", "Mining", "Property", "EV Hub", "Mini-Grid")
        ),
        PresentationSlide(
            id = 14,
            slideNumber = 14,
            title = "The Legal Practitioner's Strategic Action Checklist",
            subtitle = "Immediate Steps for Client Audits, Contract Reviews & CLE Execution",
            category = SlideCategory.STRATEGIC_PLAYBOOK,
            statutoryReferences = listOf("Practice Directives", "Corporate Governance Best Practices"),
            bulletPoints = listOf(
                SlideBullet("Immediate Client Audit (100kVA+ Clients)", "Review all industrial/commercial clients for 100kVA threshold; verify ISO 50001 policy drafting (12-month statutory clock) and appoint licensed Energy Manager.", "checklist"),
                SlideBullet("Update Real Estate Conveyancing Precedents", "Insert ZETDC Backbone Handover and 5-Year OEM Defect Covenants into all Sale of Land and Construction EPC agreements.", "rule"),
                SlideBullet("EV & Clean Tech Regulatory Filings", "Ensure commercial EV clients notify DNO, install source changeover switches, and schedule annual safety recertifications.", "electrical_services"),
                SlideBullet("Seize Concession & Carbon Finance Frontiers", "Advise energy investors on participating in ZERA's 30-day tender windows for unserved area distribution licenses and Article 6 carbon monetization.", "rocket_launch")
            ),
            speakerNotes = "Colleagues, here is our immediate action plan starting tomorrow. First, audit all existing corporate clients to identify Designated Facilities under SI 122. Second, amend standard construction and property contracts to incorporate 5-year backbone warranties and non-recovery cost clauses. Third, assist clean-tech clients in preparing for ZERA tenders under SI 128. Thank you for your attention — I now open the floor for questions.",
            practicalImplication = "Lawyers who execute this checklist immediately will protect existing corporate clients from prosecution and position their firms at the forefront of energy deal-making.",
            keyTakeaway = "Action starts today: update contracts, initiate client energy compliance reviews, and structure bankable clean energy investment vehicles.",
            visualType = VisualDiagramType.ACTION_CHECKLIST,
            tags = listOf("Action Plan", "Checklist", "CLE Close", "Mushoriwa")
        )
    )

    val statutoryInstrumentsList: List<StatutoryInstrumentInfo> = listOf(
        StatutoryInstrumentInfo(
            number = "SI 120 of 2026",
            title = "Electricity (Electric Vehicle Charging Station Safety) Regulations, 2026",
            chapter = "CAP. 10:11 / Electricity Act [Chapter 13:19] (Section 65)",
            gazetteDate = "31st July, 2026 (Gazette Supplement pp. 1707–1716)",
            summary = "Comprehensive technical, safety, operational, and network-stability framework governing the importation, retailing, installation, and operation of Electric Vehicle (EV) charging stations and Supply Equipment (EVSE) in Zimbabwe.",
            keyProvisions = listOf(
                KeyProvision("Section 3 & 4", "Application & Objects", "Applies to importers, retailers, contractors, installers, and owners; promotes electrical safety and public protection.", "Universal compliance across the entire EV supply chain."),
                KeyProvision("Section 5", "Safety & Technical Standards", "Requires dedicated final sub-circuits, TN-C-S (MEN) earthing, fail-safe earth continuity monitoring, Mode 3/4 socket height >=800mm, and RCD DC fault protection isolating supply at >6mA DC leakage.", "Strict equipment design and installation mandates; mandatory Certificate of Compliance records."),
                KeyProvision("Section 6", "EV Station Setup & Ingress Protection", "Minimum IP65 ingress protection for outdoor/damp areas; vehicle parking within 5m; reverse power flow protection; commercial operators must notify DNO (ZETDC) for grid impact assessment.", "Formal DNO notification and engineering protection against grid harmonics."),
                KeyProvision("Section 7", "Periodic Safety Assessments & Smart Grids", "Mandatory annual safety assessment; immediate shutdown if overdue by 12 months or in event of shock hospitalisation; 5-year record retention; EVSE must support OCPP and smart grid upgrades.", "Annual recertification protocol and smart-grid protocol compliance (ISO 15118-20, IEC 63110, IEC 63119)."),
                KeyProvision("Section 8", "Prohibited Charging Practices", "Strict ban on unapproved adaptors, cascading leads, extension cords, multi-plugging single outlets, non-230V/380V 50Hz equipment, and charging outside formal stations.", "Strict liability criminal prohibition against improvised charging methods."),
                KeyProvision("Section 9", "Multi-Source Power Integration", "Where >=2 electricity sources supply a station (Solar PV, Grid, Generator), interface MUST be through an indicated changeover switch.", "Mandatory source-indicating changeover interlock."),
                KeyProvision("Section 10 & 11", "Conformity & Signage", "Mandatory Supplier Declaration of Conformity against IEC/UL standards; clear signage showing outlet options, voltage/amperage, time of use, fees, and safety info.", "Public consumer signage and import conformity verification."),
                KeyProvision("Section 12 & 17", "Enforcement & Offences", "ZERA powers to inspect, remove, and test equipment; contraventions attract Level 5 fines and up to 6 months imprisonment.", "Criminal liability for non-compliant operators, importers, and installers.")
            ),
            practicalImplications = listOf(
                "Fleet operators, fuel stations, and shopping malls must retrofit or replace non-compliant charging points.",
                "Importers must submit IEC/UL certificates of conformity before customs clearance.",
                "Multi-source hybrid installations (solar + grid + generator) require engineered changeover switches to avoid back-feed hazards.",
                "Commercial charging businesses must establish formal 5-year inspection records to avoid shutdown."
            ),
            risksAndPenalties = listOf(
                "Level 5 criminal fine or up to 6 months imprisonment for contraventions.",
                "Immediate compulsory shutdown if periodic assessment is overdue by 12 months.",
                "Civil liability for property damage or personal injury resulting from uncertified EV charging apparatus."
            ),
            commercialOpportunities = listOf(
                "Deployment of commercial fast-charging networks along major transit corridors (Harare-Bulawayo, Harare-Beitbridge).",
                "Integration of Vehicle-to-Grid (V2G) enabling EV fleets to provide grid balancing services during peak tariff windows.",
                "Turnkey engineering and legal certification services for corporate EV fleet transitions."
            ),
            nds2Alignment = "Accelerates the clean transport transition, reduces the national foreign currency drain on petroleum imports, and fosters green urban infrastructure."
        ),
        StatutoryInstrumentInfo(
            number = "SI 122 of 2026",
            title = "Electricity (Energy Management) Regulations, 2026",
            chapter = "Electricity Act [Chapter 13:19] (Section 65)",
            gazetteDate = "31st July, 2026 (Gazette Supplement pp. 1733–1758)",
            summary = "Nationwide energy management, efficiency rating, mandatory industrial equipment standards (MEPS), compulsory 3-year energy audits, accredited ESCO operations, and enforceable 50% energy savings realisation for all Designated Facilities (100kVA+).",
            keyProvisions = listOf(
                KeyProvision("Section 2 & 3", "Designated Facilities", "Defines Designated Facility as any facility with installed capacity >= 100kVA or maximum demand status (factories, mines, farms, commercial buildings, institutional plants).", "Universal application to all medium and large commercial power consumers."),
                KeyProvision("Section 4 & First Sched", "Facility Rating & Classification", "5-tier Energy Performance (EP) classification: A (EP > 1.3 High Performance), B (1.0 < EP < 1.3), C (EP = 1.0 National Benchmark), D (0.5 < EP < 1.0), E (EP < 0.5 Least Performance).", "Mandatory official recording and benchmarking by ZERA."),
                KeyProvision("Section 5 & Second Sched", "Minimum Energy Performance Standards (MEPS)", "Prohibits import, sale, lease, or use of industrial equipment (3-phase motors, chillers, boilers, transformers, ACs, pumps, compressors) without Certificate of Conformity from authorised testing centre under IEC standards.", "Import barrier against inefficient industrial equipment; customs and procurement verification."),
                KeyProvision("Section 6 & Third Sched", "Energy Management Policy & Manager", "Mandatory policy adhering to ZWS ISO 50001 filed within 12 months; appointment of ZERA-licensed Energy Manager; establishment of cross-hierarchical Energy Management Committee; 5-year data retention.", "Corporate governance mandate requiring formal EnMS implementation."),
                KeyProvision("Section 7 & 4th-6th Sched", "Compulsory 3-Year Energy Audits", "Mandatory audits every 3 years by licensed Energy Auditor under ZWS ISO 50002; report submitted to ZERA within 30 days; quality assurance declaration; ZERA re-audit powers.", "Statutory audit cycle with formal auditor certification."),
                KeyProvision("Section 8", "Energy Efficiency Investment Plan", "Prepare and submit 3-year investment plan within 3 months of audit; eligible for concessional funding under Revolving Energy Savings Fund.", "Access to state/concessional green financing pools."),
                KeyProvision("Section 9(1)", "Mandatory 50% Savings Realisation", "Facility owners MUST take measures to realise AT LEAST 50% of identified and recommended energy savings within 3 years of the investment plan.", "Strict statutory obligation to implement audit recommendations."),
                KeyProvision("Section 9(2)", "Carbon Finance Integration", "Authorizes inclusion of investment plan components into registered carbon credit / carbon finance projects.", "Monetization of verified emission reductions under Article 6 frameworks."),
                KeyProvision("Section 10 & 11", "Annual Reports & Energy Returns", "Annual implementation report within 30 days of year-end; quarterly and annual energy use returns within 14 days of period end.", "Continuous compliance reporting and data submission."),
                KeyProvision("Section 12", "Measurement & Verification (M&V)", "M&V must be conducted by ZERA-licensed professionals under ZWS ISO 50015, IPMVP, and ASHRAE Guideline 14.", "Standardized quantification of verified energy savings."),
                KeyProvision("Section 15, 19 & Sched 9-11", "Licensing of Auditors, Managers & ESCOs", "Comprehensive licensing regime for Category A/B Auditors, Managers, M&V professionals, and full/provisional accreditation of ESCOs.", "Professionalization and regulatory oversight of the energy services market."),
                KeyProvision("Section 20", "Offences & Penalties", "Unlicensed practice, failure to submit audit reports, or denying ZERA access is an offence attracting Level 5 fines and up to 6 months imprisonment.", "Criminal liability for non-compliant facility owners and unauthorized practitioners.")
            ),
            practicalImplications = listOf(
                "Corporate boards of mines, factories, and agricultural estates must immediately commission ISO 50001 gap analyses.",
                "Procurement contracts for industrial equipment must mandate IEC test certificates to avoid port confiscation.",
                "Energy audit findings can no longer be shelved; the 50% realisation rule creates binding capital expenditure obligations.",
                "Enormous market growth for accredited Energy Service Companies (ESCOs) providing Energy Performance Contracts (EPCs)."
            ),
            risksAndPenalties = listOf(
                "Criminal prosecution (Level 5 fine / 6 months prison) for failure to file audits or obstructing ZERA inspectors.",
                "Supervised re-audits at facility's cost if original audit is deemed unsatisfactory by ZERA.",
                "Commercial disputes arising from unfulfilled energy savings guarantees in poorly drafted ESCO contracts."
            ),
            commercialOpportunities = listOf(
                "Structuring Energy Performance Contracts (EPCs) where ESCOs fund energy retrofits from guaranteed utility bill savings.",
                "Accessing the national Revolving Energy Savings Fund for low-interest capital upgrades.",
                "Developing carbon asset portfolios through Article 6 carbon credit sales from verified energy reductions."
            ),
            nds2Alignment = "Drives industrial efficiency, lowers national peak electricity demand, enhances manufacturing export competitiveness, and accelerates Zimbabwe's Nationally Determined Contributions (NDCs)."
        ),
        StatutoryInstrumentInfo(
            number = "SI 128 of 2026",
            title = "Electricity (Provision of Backbone Infrastructure) Regulations, 2026",
            chapter = "Electricity Act [Chapter 13:19] (Section 65)",
            gazetteDate = "31st July, 2026 (Gazette Supplement pp. 1787–1798)",
            summary = "Defines the roles, responsibilities, and financing mandates for electricity backbone infrastructure in new property developments; enforces mandatory zero-cost handover to ZETDC with a 5-year warranty; bars property sales prior to certification; establishes a 25-year private Independent Distribution Concession regime.",
            keyProvisions = listOf(
                KeyProvision("Section 3 & 4", "Application & Objects", "Applies to local authorities, land developers, and independent distribution licensees; facilitates grid expansion via public-private collaboration at developer's cost.", "Clear statutory assignment of infrastructure development responsibilities."),
                KeyProvision("Section 5", "Provision of Backbone Infrastructure", "Developers MUST construct HV/MV lines, transformers, mini-substations, trenching, and protective works at their own cost in all areas where local authorities provide roads/water.", "Developer bears 100% of electrical infrastructure costs."),
                KeyProvision("Section 5(5)", "Non-Recoverable Costs", "Explicitly states that backbone infrastructure costs are non-recoverable from ZETDC and cannot be reimbursed or offset.", "Eliminates utility cost-sharing or rebate schemes."),
                KeyProvision("Section 5(6) & 9(4)", "Permit Sanctions", "Non-compliance empowers local authorities to suspend, revoke, or withhold development permits and rates clearances.", "Direct municipal enforcement and building freeze."),
                KeyProvision("Section 6", "Transfer of Ownership & 5-Year Warranty", "Developer transfers ownership to primary licensee (ZETDC) at ZERO COST following 14-day inspection; developer MUST provide a 5-year warranty from commissioning date.", "Zero-cost asset vesting and 5-year latent defect liability."),
                KeyProvision("Section 7(1)", "Developer Obligations", "Written notification with Surveyor-General layout (GIS + physical); Deeds Office registration of wayleaves/easements; use only ZETDC-registered consultants/contractors.", "Mandatory registered professionals and registered property servitudes."),
                KeyProvision("Section 7(2)", "Statutory Disposal Bar", "NO stand or property within the development shall be sold, leased, or otherwise disposed of until full compliance with these regulations is demonstrated.", "Complete freeze on property sales/leases until ZETDC certification."),
                KeyProvision("Section 8", "Primary Distribution Licensee (ZETDC) Obligations", "ZETDC must assess grid capacity, support wayleave acquisition, approve designs/BOQs, inspect within 14 days, and assume O&M upon handover.", "Statutory service-level agreements and inspection timelines for the state utility."),
                KeyProvision("Section 12 & Schedule", "Independent Distribution Licensees", "Authorizes private sector companies to reticulate unserved areas under 25-year renewable licenses via competitive tender (evaluated 40% technical, 30% financial, 30% cost).", "Breakthrough 25-year private utility concession framework."),
                KeyProvision("Schedule Conditions", "Concession Timeframes", "Successful bidder must attain financial close in <6 months and project completion in <12 months; must have ZERA-approved customer charter and abide by distribution code.", "Strict statutory milestones for private mini-grid developers."),
                KeyProvision("Section 14", "Costing & Tariff Caps", "End-user tariffs charged by independent distribution licensees cannot exceed standard ZETDC tariffs set by ZERA.", "Consumer tariff protection and regulatory price capping."),
                KeyProvision("Section 17", "Offences & Penalties", "Contravention of regulations constitutes an offence punishable by Level 5 fine, up to 6 months imprisonment, or both.", "Criminal liability for developers, contractors, or unauthorized operators.")
            ),
            practicalImplications = listOf(
                "Property developers must recalculate stand pricing to absorb 100% backbone infrastructure capex without expecting ZETDC rebates.",
                "Property purchase agreements must condition closing on ZETDC Certificate of Acceptance to prevent illegal pre-sales.",
                "Construction contracts between developers and electrical contractors must include back-to-back 5-year defect liability bonds.",
                "Infrastructure funds can bid for 25-year unserved area concessions, procuring power from solar IPPs or ZETDC bulk supply."
            ),
            risksAndPenalties = listOf(
                "Nullification or legal challenges to property sales executed before ZETDC final certification (Section 7(2)).",
                "Unbudgeted financial exposure under the mandatory 5-year infrastructure warranty (Section 6(3)).",
                "Cancellation of 25-year concession licenses if financial close is not achieved within 6 months."
            ),
            commercialOpportunities = listOf(
                "Private utility concessions in unserved agricultural clusters, mining settlements, and regional growth nodes.",
                "Engineering, Procurement, Construction + Financing (EPC+F) consortia delivering turnkey certified subdivisions.",
                "Structured project finance facilities for independent distribution networks backed by long-term customer billing."
            ),
            nds2Alignment = "Unburdens the national fiscus and utility balance sheet, accelerates universal electrification, expands modern housing settlements, and unlocks private infrastructure capital."
        ),
        StatutoryInstrumentInfo(
            number = "SI 129 of 2026",
            title = "Energy Regulatory (Designation of Energy Source) Notice, 2026",
            chapter = "Energy Regulatory Act [Chapter 13:23] (Section 7)",
            gazetteDate = "31st July, 2026 (Gazette Supplement p. 1799)",
            summary = "Formally declares 12 energy sources as designated energy sources under section 7 of the Energy Regulatory Act, placing emerging, unconventional, and clean energy technologies under ZERA's comprehensive regulatory, licensing, and tariff mandate.",
            keyProvisions = listOf(
                KeyProvision("Section 1", "Citation", "Energy Regulatory (Designation of Energy Source) Notice, 2026.", "Official statutory citation."),
                KeyProvision("Section 2", "12 Designated Energy Sources", "Declares Solar energy, Wind, Geothermal, Biomass, Biogas, Water, Nuclear, Coal Bed Methane (CBM), Coal, Petroleum products, Ethanol, and Waste to Energy as designated energy sources.", "Comprehensive legal recognition of modern and alternative energy sources.")
            ),
            practicalImplications = listOf(
                "Projects utilizing CBM, Nuclear studies, Waste-to-Energy, or Geothermal now have clear statutory standing to apply for ZERA licenses.",
                "Municipalities can formally structure Waste-to-Energy concession agreements with international private developers.",
                "Extends ZERA tariff regulation and consumer protection standards to all 12 specified energy sectors."
            ),
            risksAndPenalties = listOf(
                "Operating commercial energy supply systems using any of the 12 sources without ZERA licensing is unlawful under the parent Act.",
                "Environmental and safety compliance failures in high-risk sectors (nuclear, CBM, petroleum) trigger severe statutory liability."
            ),
            commercialOpportunities = listOf(
                "Matabeleland Coal Bed Methane (CBM) extraction and power generation ventures.",
                "Urban municipal Waste-to-Energy public-private partnerships (PPPs) in Harare and Bulawayo.",
                "Geothermal power exploration in the Zambezi and Save basins.",
                "Commercial biogas and agricultural biomass cogeneration plants for sugar and timber estates."
            ),
            nds2Alignment = "Diversifies national energy mix, advances the clean energy transition, unlocks renewable resource potential, and strengthens national climate resilience."
        )
    )

    val caseStudiesList: List<CaseStudy> = listOf(
        CaseStudy(
            id = "CS-01",
            title = "Case Study 1: The Gated Residential Township & ZETDC Handover",
            scenario = "A private property developer acquired 250 hectares in peri-urban Harare to subdivide into 1,200 residential stands. To accelerate cash flow, the developer began pre-selling stands off-plan after installing only gravel roads and water pipes. Electrical backbone infrastructure (MV lines and mini-substations) was contracted to an unaccredited contractor on a 1-year defect warranty. Six months later, local authorities refused to issue rates clearances, ZETDC refused grid connection due to non-standard transformers, and two transformers failed in Year 2.",
            relevantSIs = listOf("SI 128 of 2026 (Sections 5, 6, 7, 9, 17)"),
            legalAndCommercialIssues = listOf(
                "Violation of Section 7(2): Illegal disposal of stands prior to demonstrating full regulatory compliance.",
                "Non-compliant contractors: Engaging consultants/contractors not registered with ZETDC violates Section 7(1)(c).",
                "5-Year Warranty Mismatch: Developer agreed to a 1-year contractor warranty but owes ZETDC a mandatory 5-year warranty under Section 6(3).",
                "Non-recoverability of regularisation costs under Section 5(5) and 7(1)(d)."
            ),
            riskExposure = "High risk of contract rescission lawsuits by 1,200 buyers, municipal permit revocation under Section 9(4), direct developer liability for transformer replacement, and Level 5 criminal prosecution of directors under Section 17.",
            recommendedStructuring = listOf(
                "Immediately freeze stand conveyancing until ZETDC formal inspection and Certificate of Acceptance are issued.",
                "Execute back-to-back EPC agreements with ZETDC-registered contractors containing a 5-year retention bond matching Section 6(3).",
                "Register all electrical wayleaves and servitudes at the Deeds Office with Surveyor-General GIS approval prior to phase marketing.",
                "Price stands to incorporate 100% electrical backbone capex as non-recoverable project cost."
            ),
            draftedContractClause = "Section 6(3) Back-to-Back Warranty Covenant:\n'The Electrical Contractor hereby warrants and guarantees to the Developer and ZETDC that all electrical backbone infrastructure, including transformers, switchgear, cabling, and substations, shall remain free from defects in design, materials, and workmanship for a minimum period of sixty (60) months from the date of official ZETDC commissioning. The Contractor shall rectify any defect or failure within fourteen (14) days at its sole expense, backed by an unconditional 10% Performance & Defect Bank Guarantee.'"
        ),
        CaseStudy(
            id = "CS-02",
            title = "Case Study 2: Industrial Mining Facility 50% Savings & ESCO Structuring",
            scenario = "A platinum mining complex in the Great Dyke with an installed capacity of 4.5 MVA (Maximum Demand customer) consumes substantial power in mineral crushing, flotation, and compressed air systems. The mine faces rising electricity tariffs and potential penalties under SI 122. A certified energy audit by a Category A auditor revealed annual energy inefficiencies of 28% across ball mills and compressor loops, with potential annual savings of USD 650,000.",
            relevantSIs = listOf("SI 122 of 2026 (Sections 3, 4, 6, 7, 8, 9, 15, 19)", "SI 129 of 2026"),
            legalAndCommercialIssues = listOf(
                "Designated Facility Mandate: Compulsory appointment of licensed Energy Manager and ZWS ISO 50001 policy filing within 12 months (Sec 6).",
                "Statutory 50% Realisation Mandate: The mine is legally required under Section 9(1) to achieve at least 50% of the audit's identified savings within 3 years.",
                "Procurement Compliance: Replacing motors and compressors requires strict adherence to MEPS (Sec 5, Second Sched Part B).",
                "Financing & ESCO Accreditation: Structuring an Energy Performance Contract (EPC) with an accredited ESCO under Section 19 and exploring the Revolving Energy Savings Fund (Sec 8(2))."
            ),
            riskExposure = "Criminal liability under Section 20 for failing to submit implementation reports; regulatory downgrade to Category E; lost opportunity to monetize carbon credits.",
            recommendedStructuring = listOf(
                "Adopt a formal ZWS ISO 50001 Energy Management Policy and appoint a licensed full-time Energy Manager.",
                "Enter into a Guaranteed Savings Energy Performance Contract (EPC) with a ZERA-accredited ESCO, where the ESCO guarantees achievement of the statutory 50% savings.",
                "Apply to ZERA for concessional funding under the Revolving Energy Savings Fund (Sec 8(2)).",
                "Register verified emissions reductions under the national carbon finance framework pursuant to Section 9(2)."
            ),
            draftedContractClause = "Mandatory Savings Guarantee Clause (SI 122 Sec 9(1)):\n'The Accredited ESCO hereby irrevocably covenants and guarantees that the Energy Efficiency Measures implemented under this Agreement shall achieve a minimum verified energy reduction of not less than fifty-five percent (55%) of the total baseline savings identified in the Approved ZERA Audit Report. If in any reporting year the verified savings fall below fifty percent (50%), the ESCO shall immediately reimburse the Client for the shortfall in monetary savings and indemnify the Client against any regulatory penalties imposed under SI 122 of 2026.'"
        ),
        CaseStudy(
            id = "CS-03",
            title = "Case Study 3: Commercial EV Highway Fast-Charging Hub",
            scenario = "An international clean-tech investor plans to build a nationwide network of 12 highway EV fast-charging plazas along the Harare-Masvingo-Beitbridge highway. Each station features four 180kW DC ultra-fast chargers powered by a hybrid 200kWp Solar PV carport, 300kWh Battery Energy Storage (BESS), backup diesel generator, and ZETDC 33kV grid connection.",
            relevantSIs = listOf("SI 120 of 2026 (Sections 5, 6, 7, 8, 9, 10, 11)", "SI 129 of 2026"),
            legalAndCommercialIssues = listOf(
                "Multi-Source Integration (Sec 9): Interfacing 4 distinct power sources (Solar, BESS, GenSet, Grid) legally requires an indicated changeover switch system to avoid grid back-feeding.",
                "DNO Impact Assessment (Sec 6(4)): Operating commercial DC fast-chargers requires formal notification and grid capacity impact assessment with ZETDC.",
                "Electrical Safety & Ingress (Sec 5 & 6): Outdoor chargers must comply with IP65, 800mm socket clearance, fail-safe earth continuity, and voltage-independent RCDs with >6mA DC fault isolation.",
                "Smart Grid Protocols (Sec 7(8)): EVSE must integrate Open Charge Point Protocol (OCPP) and support ISO 15118-20 V2G and IEC 63119 roaming."
            ),
            riskExposure = "Station shutdown under Section 7(4) in case of safety defect; Level 5 criminal penalties under Section 17 for connecting without DNO notification or using non-certified equipment.",
            recommendedStructuring = listOf(
                "Submit preliminary commercial grid connection notification to ZETDC DNO during site selection phase.",
                "Procure only IEC 61851-1/23/24 and UL-certified EVSE with Supplier Declarations of Conformity under Section 10.",
                "Engineer an automated electrical changeover switch with visual status indicators pursuant to Section 9(2).",
                "Implement an automated compliance management system for mandatory annual safety recertification and 5-year record retention (Sec 7(6))."
            ),
            draftedContractClause = "SI 120 Multi-Source Interlock & Safety Covenant:\n'The Equipment Supplier and EPC Contractor warrant that the EV Charging System incorporates an automated, mechanically interlocked changeover switch strictly conforming to Section 9 of SI 120 of 2026, visibly indicating the active power source at all times. All charging units shall possess verified IP65 ingress protection, voltage-independent RCDs isolating direct current faults exceeding 6mA, and native OCPP 2.0.1 transmission protocols.'"
        ),
        CaseStudy(
            id = "CS-04",
            title = "Case Study 4: Independent 25-Year Private Mini-Grid Concession",
            scenario = "A regional infrastructure consortium seeks to electrify an unserved agricultural export hub in Chipinge comprising 3,500 smallholder macadamia/avocado farms, agro-processing facilities, and residential worker settlements. The national grid terminates 45km away. The consortium intends to build a 6MW Solar-Hydro mini-grid and distribute power locally.",
            relevantSIs = listOf("SI 128 of 2026 (Sections 12, 13, 14 & Schedule)", "SI 129 of 2026"),
            legalAndCommercialIssues = listOf(
                "Licensing Pathway (SI 128 Sec 12): Participating in ZERA's competitive bidding tender for unserved areas (evaluated 40% technical, 30% financial, 30% cost).",
                "Concession Tenure & Milestones: Securing a 25-year renewable license, with statutory mandates to achieve financial close in <6 months and project completion in <12 months.",
                "Tariff Restrictions (Sec 14(2)): End-user tariffs are capped at standard ZETDC national tariffs, necessitating concessional blended finance or generation subsidies.",
                "Asset Handover & Right of First Refusal: Structuring asset transfer rules under Section 12(6) if license is not renewed after 25 years."
            ),
            riskExposure = "Forfeiture of concession license and performance guarantees if the 6-month financial close or 12-month execution milestones are breached.",
            recommendedStructuring = listOf(
                "Incorporate a dedicated Special Purpose Vehicle (SPV) with strong technical and financial consortia partners to score high on tender adjudication (Schedule).",
                "Structure a dual Generation Licence (SI 129 Solar/Hydro) and Independent Distribution Licence (SI 128 Sec 12).",
                "Negotiate a backup Wheeling / Bulk Supply Agreement with ZETDC for seasonal deficit periods.",
                "Draft a comprehensive Customer Service Charter approved by ZERA pursuant to Schedule Condition (d)."
            ),
            draftedContractClause = "Concession Statutory Milestone Covenant:\n'The SPV Shareholders agree that all project equity and senior debt commitments shall be finalized to achieve Financial Close within one hundred and fifty (150) calendar days from license award, in full compliance with the six-month statutory deadline prescribed in the Schedule to SI 128 of 2026. The EPC Contractor shall execute works under a liquidated damages regime guaranteeing Commercial Operation Date within eleven (11) months from Financial Close.'"
        )
    )

    val dealStructuringGuides: List<DealStructureGuide> = listOf(
        DealStructureGuide(
            clientType = "Real Estate & Land Developers",
            targetTransactions = "Subdivision of land, residential estates, gated communities, industrial parks, commercial developments.",
            keyStatutoryTriggers = listOf(
                "SI 128/2026 Section 5: Mandatory 100% developer funding of backbone infrastructure.",
                "SI 128/2026 Section 5(5): Non-recoverability of electrical capex from ZETDC.",
                "SI 128/2026 Section 6(3): Mandatory 5-year developer warranty to ZETDC post-handover.",
                "SI 128/2026 Section 7(2): Absolute statutory bar on sale/lease of stands prior to full compliance."
            ),
            primaryRisksToMitigate = listOf(
                "Developer incurring 5-year latent defect liabilities without contractor back-to-back indemnities.",
                "Contractual invalidation or civil damages if stands are marketed or transferred prior to ZETDC certificate.",
                "Cash flow shortfalls caused by failing to budget backbone capex as non-recoverable expenditure."
            ),
            structuringStrategies = listOf(
                "Incorporate a mandatory 10% 5-year retention escrow or defect bank guarantee into electrical EPC contracts.",
                "Condition all Agreement of Sale contracts on 'Receipt of ZETDC Certificate of Acceptance' before transfer of title.",
                "Ensure electrical layout is integrated with Surveyor-General GIS mapping and Deeds Office wayleaves before ground breaking.",
                "Engage only ZETDC-registered electrical consultants and contractors to preserve compliance."
            ),
            standardClauses = listOf(
                ContractClauseSample(
                    clauseTitle = "Sale Agreement Pre-Condition (Compliance with SI 128/2026)",
                    clauseText = "Purchaser acknowledges that the transfer of ownership of the Property shall be subject to the Seller obtaining a Certificate of Acceptance and Compliance from the licensed electricity utility (ZETDC) pursuant to Section 6 and Section 7(2) of Statutory Instrument 128 of 2026.",
                    commentary = "Prevents regulatory invalidation of sales agreements and shields developer from statutory breach claims."
                ),
                ContractClauseSample(
                    clauseTitle = "Contractor 5-Year Statutory Defect Indemnity",
                    clauseText = "The Contractor hereby indemnifies and holds harmless the Developer against any and all claims, notices, regularisation demands, or replacement costs issued by ZETDC under Section 6(3) of SI 128 of 2026 for a period of sixty (60) months following official commissioning.",
                    commentary = "Passes statutory 5-year warranty liability directly to the engineering contractor."
                )
            )
        ),
        DealStructureGuide(
            clientType = "Mines, Factories & Commercial Facilities (100kVA+)",
            targetTransactions = "Industrial acquisitions, factory retrofits, energy efficiency overhauls, captive solar installations, corporate governance audits.",
            keyStatutoryTriggers = listOf(
                "SI 122/2026 Section 3 & 4: Designated Facility rating (A to E) for all 100kVA+ installations.",
                "SI 122/2026 Section 6: 12-month deadline for ZWS ISO 50001 Energy Management Policy and Energy Manager appointment.",
                "SI 122/2026 Section 7: Compulsory 3-year audits by licensed Category A/B auditors.",
                "SI 122/2026 Section 9(1): Mandatory realization of >=50% of audit-identified energy savings within 3 years."
            ),
            primaryRisksToMitigate = listOf(
                "Criminal prosecution of managing directors for non-submission of annual implementation reports.",
                "Capital expenditure misallocation if energy retrofits fail to achieve the statutory 50% savings hurdle.",
                "Border impoundment of imported industrial equipment failing to meet MEPS (Sec 5)."
            ),
            structuringStrategies = listOf(
                "Structure turnkey Energy Performance Contracts (EPCs) with ZERA-accredited ESCOs on a Guaranteed Savings basis.",
                "Insert mandatory IEC Certificate of Conformity conditions into all industrial equipment procurement purchase orders.",
                "Leverage the Revolving Energy Savings Fund (Sec 8(2)) for low-cost debt financing of capital upgrades.",
                "Structure carbon credit aggregation vehicles under Section 9(2) to monetize verified emission reductions."
            ),
            standardClauses = listOf(
                ContractClauseSample(
                    clauseTitle = "ESCO Guaranteed 50% Savings Performance Clause",
                    clauseText = "The ESCO guarantees that the implemented Energy Conservation Measures shall achieve verified annual savings equal to at least fifty percent (50%) of the potential identified in the baseline energy audit. In the event of an energy savings shortfall, the ESCO shall pay the Client the monetary value of such shortfall and assume full responsibility for any regularisation required by ZERA.",
                    commentary = "Aligns contractor performance directly with the statutory hurdle in Section 9(1) of SI 122/2026."
                ),
                ContractClauseSample(
                    clauseTitle = "MEPS Equipment Procurement Warranty",
                    clauseText = "Seller warrants that all industrial motors, chillers, boilers, transformers, and compressors supplied under this Order strictly comply with the Minimum Energy Performance Standards specified in the Second Schedule of SI 122 of 2026, supported by an official Certificate of Conformity.",
                    commentary = "Protects client from importing illegal non-compliant equipment subject to customs seizure."
                )
            )
        ),
        DealStructureGuide(
            clientType = "EV Charging Infrastructure Operators & Fleet Owners",
            targetTransactions = "Commercial EV charging plazas, transit corridor charging concessions, fleet depot electrification, shopping mall charging bays.",
            keyStatutoryTriggers = listOf(
                "SI 120/2026 Section 5 & 6: IP65 outdoor enclosure, RCD >6mA DC fault isolation, 800mm socket height.",
                "SI 120/2026 Section 6(4): Mandatory DNO (ZETDC) notification and impact assessment for commercial operators.",
                "SI 120/2026 Section 7: Compulsory annual safety recertification and 5-year record keeping.",
                "SI 120/2026 Section 9: Mandatory indicated changeover switch for multi-source hybrid power."
            ),
            primaryRisksToMitigate = listOf(
                "Immediate station shutdown if annual safety assessment is overdue by more than 12 months.",
                "Equipment confiscation by ZERA under Section 12 for non-compliant chargers.",
                "Electric shock or battery fire liabilities arising from unapproved plug adaptors or multi-plugging."
            ),
            structuringStrategies = listOf(
                "Secure written DNO grid connection approval prior to committing capital to site leases.",
                "Draft site host agreements requiring dedicated sub-circuits, IP65 ratings, and certified changeover switches.",
                "Select EVSE hardware with native OCPP 2.0.1 support, ISO 15118-20 V2G capability, and IEC 63119 roaming.",
                "Establish automated computerized maintenance management systems (CMMS) to track the 12-month inspection clock."
            ),
            standardClauses = listOf(
                ContractClauseSample(
                    clauseTitle = "DNO Compliance & Grid Stability Covenant",
                    clauseText = "Operator covenants that prior to commercial commissioning of any EVSE unit, formal written notification shall be submitted to the Distribution Network Operator (ZETDC) pursuant to Section 6(4) of SI 120 of 2026, and all harmonic and power quality safeguards shall be implemented.",
                    commentary = "Ensures operational legality and guards against grid connection refusal."
                ),
                ContractClauseSample(
                    clauseTitle = "Annual Recertification & Maintenance Undertaking",
                    clauseText = "The Service Provider shall conduct and document periodic electrical safety assessments at intervals not exceeding twelve (12) months in accordance with Section 7 of SI 120 of 2026, maintaining digital compliance logs accessible to ZERA for a minimum of five (5) years.",
                    commentary = "Guarantees continuous compliance to avoid mandatory statutory shutdown."
                )
            )
        ),
        DealStructureGuide(
            clientType = "Independent Mini-Grid & Power Concessionaires",
            targetTransactions = "25-year private distribution licenses, unserved area rural/peri-urban electrification, agricultural micro-grids, captive mining power reticulation.",
            keyStatutoryTriggers = listOf(
                "SI 128/2026 Section 12: 25-year renewable independent distribution license via competitive bidding.",
                "SI 128/2026 Schedule: Bidding criteria (40% Technical, 30% Financial, 30% Cost) and tight milestones (<6 mo financial close, <12 mo execution).",
                "SI 128/2026 Section 14: End-user tariffs capped at ZETDC standard rates.",
                "SI 129/2026: Sourcing power from solar, hydro, biomass, biogas, or CBM."
            ),
            primaryRisksToMitigate = listOf(
                "License forfeiture due to failure to achieve financial close within 6 months.",
                "Revenue squeeze caused by national tariff caps unless blended finance or efficient generation is secured.",
                "Asset valuation disputes upon license expiry under Section 12(6)."
            ),
            structuringStrategies = listOf(
                "Form an SPV partnering technical operators with strong balance-sheet investors to maximize tender scoring.",
                "Pre-package debt term sheets during the 30-day tender window to meet the tight 6-month financial close deadline.",
                "Integrate captive solar/hydro generation under SI 129 to lower levelized cost of energy (LCOE) below the ZETDC tariff cap.",
                "Establish clear ZERA-approved Customer Service Charters and distribution code compliance frameworks."
            ),
            standardClauses = listOf(
                ContractClauseSample(
                    clauseTitle = "Tariff Compliance & Regulatory Alignment",
                    clauseText = "The Concessionaire acknowledges that end-user retail tariffs shall strictly comply with Section 14(2) of SI 128 of 2026 and shall not exceed the standard tariffs approved by the Zimbabwe Energy Regulatory Authority (ZERA) for the primary distribution licensee.",
                    commentary = "Mandatory tariff covenant required for license issuance and regulatory approval."
                ),
                ContractClauseSample(
                    clauseTitle = "Financial Close Acceleration Covenant",
                    clauseText = "Each Shareholder shall execute all necessary security documents and satisfy conditions precedent to ensure that the Concession SPV attains full Financial Close within one hundred and fifty (150) calendar days from the date of license award by ZERA.",
                    commentary = "Ensures the 6-month statutory deadline under the SI 128 Schedule is safely met."
                )
            )
        )
    )

    val cleQuizQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = 1,
            question = "Under SI 128 of 2026 (Backbone Infrastructure), what is the mandatory warranty period a land developer must provide to ZETDC for installed electricity infrastructure from the date of commissioning?",
            options = listOf("12 months", "24 months", "3 years", "5 years"),
            correctIndex = 3,
            explanation = "Section 6(3) of SI 128 of 2026 explicitly mandates: 'The land developer shall provide a warranty for the electricity backbone infrastructure for a period of five years from the date of commissioning.'",
            statutoryReference = "SI 128 of 2026, Section 6(3)"
        ),
        QuizQuestion(
            id = 2,
            question = "Which of the following is TRUE regarding a land developer's right to recover the costs of electricity backbone infrastructure from ZETDC under SI 128 of 2026?",
            options = listOf(
                "Costs can be claimed as a 50% rebate against bulk power bills",
                "Costs shall not be recoverable from the utility and are borne entirely by the land developer",
                "Costs are fully reimbursed by ZETDC within 24 months of handover",
                "Costs can be claimed through a special municipal development tax deduction"
            ),
            correctIndex = 1,
            explanation = "Section 5(5) of SI 128 of 2026 provides: 'The cost of providing electricity backbone infrastructure shall not be recoverable from the utility and shall be borne entirely by the land developer as part of the development obligations.'",
            statutoryReference = "SI 128 of 2026, Section 5(5)"
        ),
        QuizQuestion(
            id = 3,
            question = "Under SI 122 of 2026 (Energy Management), what is the minimum installed capacity threshold that classifies an industrial or commercial installation as a 'Designated Facility'?",
            options = listOf("50 kVA", "100 kVA", "250 kVA", "500 kVA"),
            correctIndex = 1,
            explanation = "Section 2 of SI 122 of 2026 defines a designated facility as 'a facility with an installed capacity of at least 100kVA of or a maximum demand customer of a distribution licensee'.",
            statutoryReference = "SI 122 of 2026, Section 2"
        ),
        QuizQuestion(
            id = 4,
            question = "Under Section 9(1) of SI 122 of 2026, what percentage of identified energy savings opportunities in the energy audit report MUST a designated facility realise within 3 years?",
            options = listOf("At least 25%", "At least 33%", "At least 50%", "100%"),
            correctIndex = 2,
            explanation = "Section 9(1) states: 'The owner or occupier of a designated facility shall take measures to realise at least fifty per centum of the identified and recommended energy savings opportunities in the energy audit report... within three years'.",
            statutoryReference = "SI 122 of 2026, Section 9(1)"
        ),
        QuizQuestion(
            id = 5,
            question = "Under SI 120 of 2026, what is the maximum direct current (DC) fault leakage current that an EV charging station RCD must isolate to prevent safety hazards?",
            options = listOf("1 mA", "6 mA", "15 mA", "30 mA"),
            correctIndex = 1,
            explanation = "Section 5(2)(i) of SI 120 of 2026 provides that RCDs must incorporate the ability to continue to protect or isolate the supply in the event of more than 6mA of DC fault, including leakage current.",
            statutoryReference = "SI 120 of 2026, Section 5(2)(i)"
        ),
        QuizQuestion(
            id = 6,
            question = "When two or more electricity sources (e.g. Solar PV and National Grid) supply an EV charging station, what does Section 9 of SI 120 of 2026 require?",
            options = listOf(
                "They must be permanently hardwired in parallel without isolation",
                "They must be interfaced through a changeover switch that indicates the active powering source",
                "Solar PV must be completely disconnected during night charging",
                "A special presidential exemption certificate is mandatory"
            ),
            correctIndex = 1,
            explanation = "Section 9(1)-(2) of SI 120 of 2026 mandates that multiple electricity sources must be interfaced through a changeover switch that indicates which source is powering the station at any given time.",
            statutoryReference = "SI 120 of 2026, Section 9(1)-(2)"
        ),
        QuizQuestion(
            id = 7,
            question = "What is the statutory tenure and financial close deadline for an Independent Distribution Licensee under SI 128 of 2026?",
            options = listOf(
                "10-year tenure; financial close in 12 months",
                "15-year tenure; financial close in 3 months",
                "25-year renewable tenure; financial close in less than 6 months",
                "50-year perpetual lease; financial close in 24 months"
            ),
            correctIndex = 2,
            explanation = "Section 12(5) and Schedule Condition (a)-(b) of SI 128 of 2026 specify a renewable 25-year tenure and a mandatory financial close in less than 6 months.",
            statutoryReference = "SI 128 of 2026, Section 12(5) & Schedule"
        ),
        QuizQuestion(
            id = 8,
            question = "Which new energy sources were explicitly included in the Energy Regulatory (Designation of Energy Source) Notice, SI 129 of 2026?",
            options = listOf(
                "Only Solar and Hydro",
                "Solar, Wind, Geothermal, Biomass, Biogas, Water, Nuclear, Coal Bed Methane, Coal, Petroleum, Ethanol, and Waste to Energy",
                "Only Petroleum and Coal",
                "Hydrogen fuel cells exclusively"
            ),
            correctIndex = 1,
            explanation = "Section 2 of SI 129 of 2026 declares 12 designated energy sources including Solar, Wind, Geothermal, Biomass, Biogas, Water, Nuclear, Coal Bed Methane (CBM), Coal, Petroleum products, Ethanol, and Waste to Energy.",
            statutoryReference = "SI 129 of 2026, Section 2"
        ),
        QuizQuestion(
            id = 9,
            question = "What is the legal consequence for a land developer who attempts to sell or lease residential stands before demonstrating full compliance with SI 128 of 2026?",
            options = listOf(
                "They pay a 2% late filing fee to ZERA",
                "No stand or property shall be sold, leased, or disposed of until full compliance is demonstrated (Section 7(2)) and local authorities may revoke permits (Section 9(4))",
                "They can proceed if buyers sign a waiver indemnity",
                "ZETDC automatically assumes the cost of the project"
            ),
            correctIndex = 1,
            explanation = "Section 7(2) strictly prohibits the sale, lease, or disposal of any stand/property until full compliance is demonstrated, reinforced by permit revocation powers in Section 9(4).",
            statutoryReference = "SI 128 of 2026, Section 7(2) & 9(4)"
        ),
        QuizQuestion(
            id = 10,
            question = "What is the standard criminal penalty for contravening the provisions of SI 120, SI 122, or SI 128 of 2026?",
            options = listOf(
                "Level 1 fine only",
                "Level 5 fine or imprisonment for up to 6 months or both",
                "Mandatory 10 years imprisonment without fine",
                "Civil administrative reprimand only"
            ),
            correctIndex = 1,
            explanation = "Section 17 of SI 120, Section 20 of SI 122, and Section 17 of SI 128 all establish that contraveners are guilty of an offence and liable to a fine not exceeding Level 5 or imprisonment for up to 6 months, or both.",
            statutoryReference = "SI 120 (Sec 17), SI 122 (Sec 20), SI 128 (Sec 17)"
        )
    )
}
