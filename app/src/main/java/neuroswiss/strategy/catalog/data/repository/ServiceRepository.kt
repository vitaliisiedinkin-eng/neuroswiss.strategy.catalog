package neuroswiss.strategy.catalog.data.repository

import neuroswiss.strategy.catalog.data.model.ServiceModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import java.time.LocalTime

class ServiceRepository {
    private val services: List<ServiceModel> = listOf(
        ServiceModel(
            id = 1,
            name = "Digital Strategy Audit",
            category = "IT Strategy",
            description = "A structured review of current platforms, operating model, risks, and roadmap clarity for leadership teams planning digital transformation.",
            price = 850.0,
            durationMinutes = 90,
            provider = "NEURO SWISS AI LTD Strategy Office",
            features = listOf("Architecture and process review", "Executive findings brief", "90-day action roadmap", "Risk and dependency register"),
            availableTime = listOf(LocalTime.of(9, 0), LocalTime.of(11, 30), LocalTime.of(15, 0)),
            imageUrl = "https://images.unsplash.com/photo-1526628953301-3e589a6a8b74?auto=format&fit=crop&w=1200&q=80",
        ),
        ServiceModel(
            id = 2,
            name = "Cybersecurity Readiness Review",
            category = "Cybersecurity",
            description = "Assessment of identity, endpoint, cloud, vendor, and incident-response posture with clear remediation priorities.",
            price = 1200.0,
            durationMinutes = 120,
            provider = "Security Consulting Desk",
            features = listOf("Controls maturity scoring", "Threat exposure analysis", "Board-ready security summary", "Remediation backlog"),
            availableTime = listOf(LocalTime.of(10, 0), LocalTime.of(13, 0), LocalTime.of(16, 0)),
            imageUrl = "https://images.unsplash.com/photo-1768839721176-2fa91fdce725?auto=format&fit=crop&w=1200&q=80",
        ),
        ServiceModel(
            id = 3,
            name = "Cloud Migration Blueprint",
            category = "Cloud Solutions",
            description = "A migration plan for workloads, data, security zones, FinOps controls, and operating practices across modern cloud platforms.",
            price = 980.0,
            durationMinutes = 90,
            provider = "Cloud Architecture Team",
            features = listOf("Application portfolio mapping", "Target landing-zone plan", "Cost-control model", "Migration wave schedule"),
            availableTime = listOf(LocalTime.of(9, 30), LocalTime.of(14, 0), LocalTime.of(17, 0)),
            imageUrl = "https://images.unsplash.com/photo-1690627931320-16ac56eb2588?auto=format&fit=crop&w=1200&q=80",
        ),
        ServiceModel(
            id = 4,
            name = "Business Process Optimization",
            category = "Process Optimization",
            description = "Discovery workshops and workflow mapping to remove manual handoffs, reduce cycle times, and identify automation opportunities.",
            price = 760.0,
            durationMinutes = 75,
            provider = "Operations Transformation Unit",
            features = listOf("Workflow heat map", "Automation candidates", "KPI baseline", "Implementation sprint plan"),
            availableTime = listOf(LocalTime.of(8, 30), LocalTime.of(12, 0), LocalTime.of(15, 30)),
            imageUrl = "https://images.unsplash.com/photo-1553877522-43269d4ea984?auto=format&fit=crop&w=1200&q=80",
        ),
        ServiceModel(
            id = 5,
            name = "AI Opportunity Workshop",
            category = "AI Advisory",
            description = "A practical session to identify responsible AI use cases, data readiness gaps, governance needs, and value potential.",
            price = 690.0,
            durationMinutes = 60,
            provider = "Applied AI Advisory",
            features = listOf("Use-case shortlist", "Data readiness scan", "Governance checklist", "Pilot success metrics"),
            availableTime = listOf(LocalTime.of(10, 30), LocalTime.of(13, 30), LocalTime.of(16, 30)),
            imageUrl = "https://images.unsplash.com/photo-1551288049-bebda4e38f71?auto=format&fit=crop&w=1200&q=80",
        ),
        ServiceModel(
            id = 6,
            name = "Digital Systems Audit",
            category = "Systems Audit",
            description = "Technical audit of application landscape, integrations, data flows, resilience, maintainability, and compliance evidence.",
            price = 1450.0,
            durationMinutes = 150,
            provider = "Enterprise Systems Audit Team",
            features = listOf("System inventory", "Integration risk analysis", "Resilience findings", "Modernization options"),
            availableTime = listOf(LocalTime.of(9, 0), LocalTime.of(12, 30), LocalTime.of(16, 0)),
            imageUrl = "https://images.unsplash.com/photo-1551434678-e076c223a692?auto=format&fit=crop&w=1200&q=80",
        ),
        ServiceModel(
            id = 7,
            name = "Data Governance Assessment",
            category = "Data & Analytics",
            description = "Review of data ownership, quality controls, reporting lineage, privacy handling, and analytics operating model.",
            price = 920.0,
            durationMinutes = 90,
            provider = "Data Advisory Practice",
            features = listOf("Data ownership map", "Quality control review", "Reporting lineage findings", "Governance roadmap"),
            availableTime = listOf(LocalTime.of(11, 0), LocalTime.of(14, 30), LocalTime.of(17, 30)),
            imageUrl = "https://images.unsplash.com/photo-1454165804606-c3d57bc86b40?auto=format&fit=crop&w=1200&q=80",
        ),
        ServiceModel(
            id = 8,
            name = "Technology Portfolio Review",
            category = "IT Strategy",
            description = "Evaluation of software, vendors, contracts, technical debt, and business fit to simplify technology investment decisions.",
            price = 880.0,
            durationMinutes = 90,
            provider = "Portfolio Strategy Group",
            features = listOf("Vendor and tool inventory", "Technical debt themes", "Rationalization options", "Investment priority matrix"),
            availableTime = listOf(LocalTime.of(9, 30), LocalTime.of(12, 30), LocalTime.of(15, 30)),
            imageUrl = "https://images.unsplash.com/photo-1519389950473-47ba0277781c?auto=format&fit=crop&w=1200&q=80",
        ),
        ServiceModel(
            id = 9,
            name = "Compliance Technology Review",
            category = "Governance",
            description = "Review of technology controls, evidence collection, access governance, and audit readiness for regulated digital operations.",
            price = 1100.0,
            durationMinutes = 120,
            provider = "Governance Advisory Desk",
            features = listOf("Control evidence review", "Access governance check", "Audit-readiness summary", "Remediation plan"),
            availableTime = listOf(LocalTime.of(10, 0), LocalTime.of(13, 0), LocalTime.of(15, 30)),
            imageUrl = "https://images.unsplash.com/photo-1551836022-d5d88e9218df?auto=format&fit=crop&w=1200&q=80",
        ),
        ServiceModel(
            id = 10,
            name = "Executive Solution Preview",
            category = "Solution Design",
            description = "A concise design preview for a proposed platform, integration, or operating model before committing delivery budget.",
            price = 640.0,
            durationMinutes = 60,
            provider = "Solution Design Studio",
            features = listOf("Concept walkthrough", "Assumptions and constraints", "Delivery path options", "Budget confidence range"),
            availableTime = listOf(LocalTime.of(8, 30), LocalTime.of(11, 30), LocalTime.of(14, 30)),
            imageUrl = "https://images.unsplash.com/photo-1531482615713-2afd69097998?auto=format&fit=crop&w=1200&q=80",
        ),
    )

    fun observeAll(): Flow<List<ServiceModel>> {
        return flowOf(services)
    }

    fun observeById(id: Int): Flow<ServiceModel?> {
        val service = services.firstOrNull { service -> service.id == id }
        return flowOf(service)
    }

    fun getById(id: Int): ServiceModel? {
        return services.firstOrNull { service -> service.id == id }
    }
}
