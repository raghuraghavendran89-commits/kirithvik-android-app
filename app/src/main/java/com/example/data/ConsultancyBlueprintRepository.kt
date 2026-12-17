package com.example.data

import com.example.model.AuditPhase
import com.example.model.CareerOffering
import com.example.model.DiagnosticDimension
import com.example.model.DiagnosticOption
import com.example.model.EngagementOffer
import com.example.model.PillarCategory
import com.example.model.PracticePillar
import com.example.model.TestingPyramidLayer
import com.example.model.TrainingModule
import com.example.model.TrainingTrack

object ConsultancyBlueprintRepository {

    val leadershipCredentials: List<String> = listOf(
        "15+ Yrs Enterprise SDET",
        "Global Banking & Payments",
        "Healthcare Ecosystems",
        "Core Java & Selenium Grid",
        "REST Assured & Ready API",
        "Cucumber BDD",
        "Jenkins · GitLab CI · CircleCI",
        "Mainframe Batch Validation",
        "LLM / AI-Assisted QE"
    )

    val practicePillars: List<PracticePillar> = listOf(
        PracticePillar(
            number = 1,
            title = "QA Audits & Health Checks",
            category = PillarCategory.AUDIT_STRATEGY,
            summary = "Systematic reviews of automated suites, flaky test mitigation, regression cycle compression, and CI/CD bottleneck analysis.",
            highlights = listOf(
                "Root-cause isolation of flaky and slow tests",
                "Regression cycle time compression",
                "CI/CD release pipeline bottleneck mapping"
            ),
            techStack = listOf("Jenkins", "GitLab CI", "CircleCI", "TestNG", "Allure"),
            recommendedOffer = "Startup QA Audit & Roadmap"
        ),
        PracticePillar(
            number = 2,
            title = "Startup Testing & Fractional QA Strategy",
            category = PillarCategory.AUDIT_STRATEGY,
            summary = "Lean, risk-based testing frameworks for Seed through Series B startups—shifting validation left without paralyzing sprint velocity.",
            highlights = listOf(
                "Shift-left validation on critical revenue funnels",
                "High-speed headless API contracts before UI layers",
                "Prevents premature test suite bloat & maintenance drag"
            ),
            techStack = listOf("REST Assured", "Postman", "Newman", "Playwright", "Selenium"),
            recommendedOffer = "Startup QA Audit & Roadmap"
        ),
        PracticePillar(
            number = 3,
            title = "AI & LLM Test Automation",
            category = PillarCategory.AUTOMATION_AI,
            summary = "Pragmatic integration of custom AI QA agents, prompt-engineered test design, synthetic edge-case data, and self-healing strategies.",
            highlights = listOf(
                "High-variance scenario & boundary value generation",
                "Automated synthetic edge-case payload synthesis",
                "Safe, reviewable AI scripting workflows for SDETs"
            ),
            techStack = listOf("Custom AI QA Agents", "Prompt Engineering", "Synthetic Data", "Self-Healing"),
            recommendedOffer = "Automation Starter Sprint"
        ),
        PracticePillar(
            number = 4,
            title = "Enterprise UI & API Test Frameworks",
            category = PillarCategory.AUTOMATION_AI,
            summary = "Modular, maintainable hybrid frameworks architected for cross-browser, parallel execution at enterprise scale.",
            highlights = listOf(
                "Clean Page Object & API client separation",
                "Parallel cross-browser execution via Selenium Grid",
                "Schema contract validation & BDD readability"
            ),
            techStack = listOf("Core Java", "Selenium WebDriver", "REST Assured", "Ready API", "Cucumber BDD"),
            recommendedOffer = "Automation Starter Sprint"
        ),
        PracticePillar(
            number = 5,
            title = "CI/CD Pipeline Integration & Release Readiness",
            category = PillarCategory.ENTERPRISE_CICD,
            summary = "Build-integrated quality gates, low-level environment (LLE) regression stability, root-cause triage, and production sign-off governance.",
            highlights = listOf(
                "Automated PR smoke gates & scheduled nightly runs",
                "Low-level environment (LLE) regression stability",
                "Automated production sign-off & defect triage"
            ),
            techStack = listOf("Jenkins", "GitLab CI", "CircleCI", "GitHub Actions", "Maven Surefire"),
            recommendedOffer = "Automation Starter Sprint"
        ),
        PracticePillar(
            number = 6,
            title = "Banking, Payments & Regulatory QA",
            category = PillarCategory.ENTERPRISE_CICD,
            summary = "End-to-end data integrity and functional validation across payment gateways, high-throughput brokers, reporting APIs, and batch jobs.",
            highlights = listOf(
                "Payment gateway & transaction broker integrity",
                "Mainframe batch job reconciliation & validation",
                "Audit-ready regulatory compliance traceability"
            ),
            techStack = listOf("Payment Gateways", "Transaction Brokers", "Mainframe Batch", "Reporting APIs"),
            recommendedOffer = "Vetted SDET Talent Augmentation"
        ),
        PracticePillar(
            number = 7,
            title = "Specialized SDET & QA Talent Solutions",
            category = PillarCategory.TALENT_TRAINING,
            summary = "Vetted automation engineers and SDETs for contract, fractional, or staff augmentation—backed by architectural-level technical screening.",
            highlights = listOf(
                "Architect-screened Core Java, API & UI SDETs",
                "Contract, fractional, or embedded sprint pods",
                "Zero generic keyword screening—hands-on code vetting"
            ),
            techStack = listOf("Fractional SDET", "Staff Augmentation", "Technical Screening"),
            recommendedOffer = "Vetted SDET Talent Augmentation"
        ),
        PracticePillar(
            number = 8,
            title = "QA Training & IT Graduate Career Guidance",
            category = PillarCategory.TALENT_TRAINING,
            summary = "Outcome-oriented bootcamps, hands-on hybrid framework construction, GitHub portfolio building, and live mock technical interviews.",
            highlights = listOf(
                "1-on-1 skill gap evaluation & custom career roadmap",
                "Production-grade hybrid automation framework on GitHub",
                "Mock interviews across Java, API, SQL & debugging"
            ),
            techStack = listOf("Core Java", "Selenium", "REST Assured", "Cucumber", "GitHub"),
            recommendedOffer = "IT Graduate Career Launchpad"
        )
    )

    val engagementOffers: List<EngagementOffer> = listOf(
        EngagementOffer(
            id = "offer_audit",
            name = "Startup QA Audit & Roadmap",
            targetAudience = "Early & Growth-Stage Startups",
            duration = "2 Weeks (Fixed)",
            deliverables = listOf(
                "Executive architecture audit report",
                "Failure-mode & conversion risk matrix",
                "Prioritized 30-60-90 day QA transformation plan",
                "Working API & critical smoke test starter suite"
            ),
            accentTag = "MOST POPULAR FOR STARTUPS"
        ),
        EngagementOffer(
            id = "offer_sprint",
            name = "Automation Starter Sprint",
            targetAudience = "Startups & Mid-Size Tech Teams",
            duration = "3–4 Weeks",
            deliverables = listOf(
                "Production-ready UI + API hybrid framework",
                "Integrated PR & nightly CI/CD quality gates",
                "Reporting dashboards (Allure / Extent)",
                "Team architecture handover & pairing sessions"
            ),
            accentTag = "FAST EXECUTION"
        ),
        EngagementOffer(
            id = "offer_talent",
            name = "Vetted SDET Talent Augmentation",
            targetAudience = "Enterprises & Scaling Product Teams",
            duration = "Ongoing / Contract",
            deliverables = listOf(
                "Architect-screened SDETs & automation engineers",
                "Embedded directly into agile sprint workflows",
                "Ongoing architectural review & governance"
            ),
            accentTag = "ENTERPRISE SCALE"
        ),
        EngagementOffer(
            id = "offer_launchpad",
            name = "IT Graduate Career Launchpad",
            targetAudience = "Fresh IT Graduates & Job Seekers",
            duration = "4 Weeks (Weekend / Eve)",
            deliverables = listOf(
                "Overhauled technical resume & LinkedIn profile",
                "Production-grade GitHub repository showcase",
                "3 live technical & debugging mock interviews",
                "Custom job search & outreach plan"
            ),
            accentTag = "CAREER ACCELERATOR"
        ),
        EngagementOffer(
            id = "offer_bootcamp",
            name = "Hands-On SDET Bootcamp",
            targetAudience = "Aspiring Engineers & Manual QAs",
            duration = "6–8 Weeks",
            deliverables = listOf(
                "Full-stack automation across Core Java, API & UI",
                "Cucumber BDD & Jenkins/GitHub Actions CI/CD",
                "AI-assisted test design & synthetic data lab",
                "Enterprise-grade capstone project"
            ),
            accentTag = "FULL-STACK SDET"
        )
    )

    val auditPhases: List<AuditPhase> = listOf(
        AuditPhase(
            phaseNumber = 1,
            dayRange = "Days 1–3",
            title = "Discovery & Risk Mapping",
            description = "Baseline engineering velocity, architectural boundaries, and customer-facing revenue exposure.",
            focusAreas = listOf(
                "Product architecture & service dependency mapping",
                "Sprint velocity & release cadence review",
                "Historical production defect pattern triage",
                "High-priority revenue & conversion funnel ranking"
            )
        ),
        AuditPhase(
            phaseNumber = 2,
            dayRange = "Days 4–7",
            title = "Code, Suite & Pipeline Audit",
            description = "Deep technical inspection of existing tests, triggers, environment stability, and execution latency.",
            focusAreas = listOf(
                "API contract coverage & frontend flow audit",
                "CI/CD trigger & quality-gate configuration review",
                "Low-level environment (LLE) health diagnostics",
                "Root-cause tracing of flaky or slow test runs"
            )
        ),
        AuditPhase(
            phaseNumber = 3,
            dayRange = "Days 8–10",
            title = "Actionable Roadmap & Starter Setup",
            description = "Hands-on delivery of executive recommendations paired with a working automation foundation.",
            focusAreas = listOf(
                "Executive findings report & failure-mode matrix",
                "Prioritized 30-60-90 day QA transformation roadmap",
                "Right-sized framework & tooling stack guidance",
                "Working API & critical-path smoke starter template"
            )
        )
    )

    val startupTestingPyramid: List<TestingPyramidLayer> = listOf(
        TestingPyramidLayer(
            tier = 1,
            title = "API Contract & Integration First",
            subtitle = "Broadest, fastest foundation securing endpoints before UI wiring",
            tools = listOf("REST Assured", "Postman", "Newman", "JSON Schema"),
            guidance = "Validate auth contracts, payload schemas, status codes, and business rules headlessly in seconds per build."
        ),
        TestingPyramidLayer(
            tier = 2,
            title = "Targeted Critical-Path UI Smoke Suites",
            subtitle = "Lean browser coverage strictly on core revenue & auth flows",
            tools = listOf("Playwright", "Selenium WebDriver", "Page Objects"),
            guidance = "Automate login, checkout, and critical data entry paths—avoiding brittle full-DOM regression bloat."
        ),
        TestingPyramidLayer(
            tier = 3,
            title = "Automated CI/CD Quality Gates",
            subtitle = "Continuous feedback on every pull request & nightly pass",
            tools = listOf("GitHub Actions", "GitLab CI", "Jenkins", "CircleCI"),
            guidance = "Run fast smoke gates on every PR/merge and schedule deeper regression passes overnight."
        ),
        TestingPyramidLayer(
            tier = 4,
            title = "Pragmatic AI Acceleration",
            subtitle = "LLM-assisted edge-case expansion & synthetic test data",
            tools = listOf("LLM Prompts", "Synthetic Payloads", "Boundary Specs"),
            guidance = "Accelerate negative scenario coverage, boundary value matrices, and synthetic dataset generation safely."
        )
    )

    val diagnosticDimensions: List<DiagnosticDimension> = listOf(
        DiagnosticDimension(
            id = "dim_api",
            title = "API & Contract Coverage",
            area = "Shift-Left Foundation",
            prompt = "How are backend endpoints and schemas verified today?",
            options = listOf(
                DiagnosticOption(0, "Manual / Ad-hoc", "Manual Postman checks or untested endpoints"),
                DiagnosticOption(1, "Partial Collection", "Some Postman/REST tests run manually before release"),
                DiagnosticOption(2, "Automated Contracts", "Headless REST Assured / Newman suite validates contracts automatically")
            ),
            remediation30 = "Establish a headless REST Assured or Newman smoke collection covering top 10 revenue/auth APIs.",
            remediation60 = "Enforce JSON/XML schema contract assertions and negative auth/token edge cases.",
            remediation90 = "Achieve automated API contract coverage across all core microservices prior to UI integration."
        ),
        DiagnosticDimension(
            id = "dim_ui",
            title = "Critical-Path UI Smoke",
            area = "User Journey Stability",
            prompt = "How are authentication, checkout, and core user journeys guarded?",
            options = listOf(
                DiagnosticOption(0, "Manual Pre-Release", "Engineers or manual testers click through before deploy"),
                DiagnosticOption(1, "Bloated or Fragile", "Large brittle UI suite that frequently breaks sprints"),
                DiagnosticOption(2, "Lean Critical Smoke", "Targeted Playwright/Selenium smoke suite for core revenue paths")
            ),
            remediation30 = "Identify top 5 revenue/conversion journeys and isolate them from flaky legacy UI scripts.",
            remediation60 = "Implement deterministic Page Object smoke specs in Playwright or Selenium WebDriver.",
            remediation90 = "Run cross-browser parallel critical-path smoke checks with under 8-minute runtime."
        ),
        DiagnosticDimension(
            id = "dim_cicd",
            title = "CI/CD Quality Gates",
            area = "Release Governance",
            prompt = "When do automated checks execute in your delivery pipeline?",
            options = listOf(
                DiagnosticOption(0, "No Pipeline Gates", "Tests run locally or not at all during PR merges"),
                DiagnosticOption(1, "Post-Deploy Only", "Checks run after staging deploy without blocking broken merges"),
                DiagnosticOption(2, "PR Gates + Nightly", "Fast smoke gates block broken PRs plus scheduled nightly regression")
            ),
            remediation30 = "Wire a fast 5-minute API + smoke trigger into every pull request in CI.",
            remediation60 = "Configure nightly full-regression runs with Allure/Extent reporting hooks.",
            remediation90 = "Enforce automated production sign-off governance and environment health gates."
        ),
        DiagnosticDimension(
            id = "dim_flakiness",
            title = "Flaky Test & LLE Health",
            area = "Suite Reliability",
            prompt = "How reliable are your test environments and regression results?",
            options = listOf(
                DiagnosticOption(0, "High Flake / Distrust", "Teams ignore red builds or re-run pipelines repeatedly"),
                DiagnosticOption(1, "Occasional Instability", "Environment drift or race conditions cause weekly failures"),
                DiagnosticOption(2, "Deterministic & Fast", "Root causes tracked, LLE data seeded, <2% flake rate")
            ),
            remediation30 = "Quarantine top 10 flaky specs and audit explicit waits, test data collisions, and LLE state.",
            remediation60 = "Isolate test data seeding per run and stabilize low-level environment dependencies.",
            remediation90 = "Maintain continuous flake telemetry and automated root-cause defect triage."
        ),
        DiagnosticDimension(
            id = "dim_ai",
            title = "AI & Synthetic Data Leverage",
            area = "Modern QE Velocity",
            prompt = "How does your team design edge cases and test datasets?",
            options = listOf(
                DiagnosticOption(0, "Happy-Path Only", "Manual test authoring focused mostly on positive flows"),
                DiagnosticOption(1, "Ad-hoc Chat Prompts", "Individual engineers occasionally paste snippets into LLMs"),
                DiagnosticOption(2, "Structured AI QE", "Prompt-engineered boundary matrices & synthetic edge-case payloads")
            ),
            remediation30 = "Standardize structured LLM prompt templates for boundary value and negative test design.",
            remediation60 = "Generate synthetic edge-case JSON payloads for API fuzzing and validation.",
            remediation90 = "Integrate guarded AI test expansion & self-healing locator patterns into SDET workflows."
        )
    )

    val careerOfferings: List<CareerOffering> = listOf(
        CareerOffering(
            id = "career_roadmap",
            title = "1-on-1 Career Roadmap & Skill Gap Assessment",
            subtitle = "Individualized evaluation of coding proficiency & testing intuition",
            deliverables = listOf(
                "Core Java, API & SQL baseline assessment",
                "Tailored week-by-week SDET preparation roadmap",
                "Role transition strategy for manual QAs & freshers"
            )
        ),
        CareerOffering(
            id = "career_resume",
            title = "Resume & LinkedIn Optimization",
            subtitle = "Transform generic bullets into measurable engineering impact",
            deliverables = listOf(
                "ATS-aligned SDET & QA Automation resume rewrite",
                "Production pattern framing & metric-driven bullets",
                "LinkedIn headline, about & featured project curation"
            )
        ),
        CareerOffering(
            id = "career_mocks",
            title = "Technical Mock Interviews & Live Coding Reviews",
            subtitle = "3 rigorous practice rounds modeled on enterprise hiring bars",
            deliverables = listOf(
                "Core Java OOP, Collections & live debugging drills",
                "API mechanics, status codes, auth & SQL query rounds",
                "Behavioral trade-off coaching & instant scorecard"
            )
        ),
        CareerOffering(
            id = "career_portfolio",
            title = "GitHub Portfolio & Hybrid Framework Showcase",
            subtitle = "Build and ship a complete production-grade automation repository",
            deliverables = listOf(
                "Clean UI + API hybrid architecture pushed to GitHub",
                "CI pipeline badge + Allure/Extent HTML reports",
                "README architecture diagram & interview walkthrough"
            )
        )
    )

    val trainingTracks: List<TrainingTrack> = listOf(
        TrainingTrack(
            code = "TRACK A",
            title = "Core Automation Foundations",
            focusSummary = "Build rock-solid Java engineering and WebDriver architecture fundamentals.",
            modules = listOf(
                TrainingModule("a1", "Core Java & OOP Mastery", "Classes, interfaces, polymorphism, exceptions & clean design patterns"),
                TrainingModule("a2", "Java Collections Framework", "List, Set, Map, Stream operations & interview coding drills"),
                TrainingModule("a3", "Selenium WebDriver Architecture", "Locators, explicit waits, Page Object Model & Grid execution"),
                TrainingModule("a4", "TestNG, Maven & Git Workflow", "Annotations, assertions, pom.xml lifecycle & branching hygiene")
            )
        ),
        TrainingTrack(
            code = "TRACK B",
            title = "API & Backend Testing Mastery",
            focusSummary = "Validate REST microservices headlessly with strict contract assertions.",
            modules = listOf(
                TrainingModule("b1", "REST Principles & Status Contracts", "HTTP methods, idempotency, headers & status code semantics"),
                TrainingModule("b2", "REST Assured Automation", "RequestSpecification, fluent assertions & POJO serialization"),
                TrainingModule("b3", "JSON/XML Schema Parsing", "Contract validation, nested path queries & negative payloads"),
                TrainingModule("b4", "Auth Mechanics & Postman/Newman", "OAuth2, Bearer tokens, environment variables & CLI runs")
            )
        ),
        TrainingTrack(
            code = "TRACK C",
            title = "CI/CD & BDD in Practice",
            focusSummary = "Connect readable BDD specifications to automated build pipelines.",
            modules = listOf(
                TrainingModule("c1", "Cucumber BDD & Gherkin Syntax", "Feature files, Scenario Outlines & business-readable specs"),
                TrainingModule("c2", "Step Definitions & Hooks", "Dependency injection, shared test context & clean tear-down"),
                TrainingModule("c3", "Parallel Execution & Pipeline Hooks", "Maven Surefire parallelization, Jenkins & GitHub Actions"),
                TrainingModule("c4", "Allure & Extent Reporting", "Rich failure screenshots, step logs & release sign-off metrics")
            )
        ),
        TrainingTrack(
            code = "TRACK D",
            title = "AI-Assisted QA & Modern Workflows",
            focusSummary = "Multiply SDET productivity safely with prompt-engineered QE workflows.",
            modules = listOf(
                TrainingModule("d1", "Prompt Engineering for Test Expansion", "Deriving edge cases & boundary matrices from user stories"),
                TrainingModule("d2", "Synthetic Dataset Synthesis", "Generating realistic, schema-valid negative & edge-case data"),
                TrainingModule("d3", "Safe AI Coding Assistant Practices", "Reviewing, refactoring & verifying AI-generated test scripts")
            )
        )
    )
}
