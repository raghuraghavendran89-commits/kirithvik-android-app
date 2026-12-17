package com.example.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FactCheck
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.EditCalendar
import androidx.compose.material.icons.rounded.FactCheck
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.R
import com.example.model.ClientType
import com.example.ui.components.KirithvikEmblem
import com.example.ui.screens.AcademyScreen
import com.example.ui.screens.AuditScreen
import com.example.ui.screens.BookingModalSheet
import com.example.ui.screens.OverviewScreen
import com.example.ui.screens.SavedInquiriesModalSheet
import com.example.ui.screens.ServicesScreen
import com.example.ui.screens.SubmissionConfirmationDialog
import com.example.viewmodel.KirithvikViewModel

const val ROUTE_OVERVIEW = "overview"
const val ROUTE_SERVICES = "services"
const val ROUTE_AUDIT = "audit"
const val ROUTE_ACADEMY = "academy"

private data class NavDestination(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val TopDestinations = listOf(
    NavDestination(
        route = ROUTE_OVERVIEW,
        labelRes = R.string.nav_overview,
        selectedIcon = Icons.Rounded.Home,
        unselectedIcon = Icons.Outlined.Home,
        testTag = "nav_overview"
    ),
    NavDestination(
        route = ROUTE_SERVICES,
        labelRes = R.string.nav_services,
        selectedIcon = Icons.Rounded.Layers,
        unselectedIcon = Icons.Outlined.Layers,
        testTag = "nav_services"
    ),
    NavDestination(
        route = ROUTE_AUDIT,
        labelRes = R.string.nav_audit,
        selectedIcon = Icons.Rounded.FactCheck,
        unselectedIcon = Icons.Outlined.FactCheck,
        testTag = "nav_audit"
    ),
    NavDestination(
        route = ROUTE_ACADEMY,
        labelRes = R.string.nav_academy,
        selectedIcon = Icons.Rounded.School,
        unselectedIcon = Icons.Outlined.School,
        testTag = "nav_academy"
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KirithvikApp(
    viewModel: KirithvikViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: ROUTE_OVERVIEW

    fun navigateTo(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            contentWindowInsets = WindowInsets.safeDrawing,
            topBar = {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                        titleContentColor = MaterialTheme.colorScheme.onSurface
                    ),
                    title = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            KirithvikEmblem(size = 28.dp)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = stringResource(R.string.brand_full_name),
                                style = MaterialTheme.typography.titleMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    },
                    actions = {
                        IconButton(
                            onClick = { viewModel.setSavedInquiriesSheetVisible(true) },
                            modifier = Modifier.testTag("topbar_inquiries_button")
                        ) {
                            BadgedBox(
                                badge = {
                                    if (uiState.savedInquiries.isNotEmpty()) {
                                        Badge {
                                            Text("${uiState.savedInquiries.size}")
                                        }
                                    }
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.BookmarkBorder,
                                    contentDescription = stringResource(R.string.cta_saved_inquiries)
                                )
                            }
                        }
                        FilledTonalButton(
                            onClick = { viewModel.openBookingSheet() },
                            modifier = Modifier
                                .padding(end = 8.dp)
                                .testTag("topbar_book_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.EditCalendar,
                                contentDescription = null
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Consult",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                )
            },
            bottomBar = {
                if (!useNavigationRail) {
                    NavigationBar {
                        TopDestinations.forEach { dest ->
                            val selected = currentRoute == dest.route
                            val label = stringResource(dest.labelRes)
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTo(dest.route) },
                                modifier = Modifier.testTag(dest.testTag),
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = {
                                    Text(
                                        text = label,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavigationRail) {
                    NavigationRail(
                        modifier = Modifier.fillMaxHeight(),
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        TopDestinations.forEach { dest ->
                            val selected = currentRoute == dest.route
                            val label = stringResource(dest.labelRes)
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTo(dest.route) },
                                modifier = Modifier.testTag(dest.testTag),
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label) }
                            )
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f)) {
                    NavHost(
                        navController = navController,
                        startDestination = ROUTE_OVERVIEW
                    ) {
                        composable(ROUTE_OVERVIEW) {
                            OverviewScreen(
                                uiState = uiState,
                                onNavigateToServices = { navigateTo(ROUTE_SERVICES) },
                                onNavigateToAudit = { navigateTo(ROUTE_AUDIT) },
                                onNavigateToAcademy = { navigateTo(ROUTE_ACADEMY) },
                                onRequestOffer = { offer ->
                                    val defaultClient = when (offer.id) {
                                        "offer_launchpad", "offer_bootcamp" -> ClientType.GRADUATE
                                        "offer_talent" -> ClientType.ENTERPRISE
                                        else -> ClientType.STARTUP
                                    }
                                    viewModel.openBookingSheet(
                                        engagementTitle = offer.name,
                                        clientType = defaultClient
                                    )
                                },
                                onOpenBookConsultation = { viewModel.openBookingSheet() }
                            )
                        }

                        composable(ROUTE_SERVICES) {
                            ServicesScreen(
                                uiState = uiState,
                                onSelectCategory = viewModel::selectPillarCategory,
                                onTogglePillarExpanded = viewModel::togglePillarExpanded,
                                onInquirePillar = { pillar ->
                                    val client = if (pillar.number == 8) {
                                        ClientType.GRADUATE
                                    } else if (pillar.number == 6 || pillar.number == 7) {
                                        ClientType.ENTERPRISE
                                    } else {
                                        ClientType.STARTUP
                                    }
                                    viewModel.openBookingSheet(
                                        engagementTitle = pillar.recommendedOffer,
                                        clientType = client,
                                        prefillNotes = "Interested in Pillar #${pillar.number}: ${pillar.title}"
                                    )
                                },
                                onRequestOffer = { offer ->
                                    val defaultClient = when (offer.id) {
                                        "offer_launchpad", "offer_bootcamp" -> ClientType.GRADUATE
                                        "offer_talent" -> ClientType.ENTERPRISE
                                        else -> ClientType.STARTUP
                                    }
                                    viewModel.openBookingSheet(
                                        engagementTitle = offer.name,
                                        clientType = defaultClient
                                    )
                                }
                            )
                        }

                        composable(ROUTE_AUDIT) {
                            AuditScreen(
                                uiState = uiState,
                                onSelectSubTab = viewModel::setAuditSubTab,
                                onSelectPyramidTier = viewModel::selectPyramidTier,
                                onSetDiagnosticAnswer = viewModel::setDiagnosticAnswer,
                                onResetDiagnostic = viewModel::resetDiagnostic,
                                onBookAuditWithSummary = { summary ->
                                    viewModel.openBookingSheet(
                                        engagementTitle = "Startup QA Audit & Roadmap",
                                        clientType = ClientType.STARTUP,
                                        prefillNotes = "Requesting 2-Week Fixed Startup QA Audit based on readiness score (${uiState.diagnosticScorePercent}%).",
                                        attachedDiagnosticSummary = summary
                                    )
                                },
                                buildDiagnosticSummary = viewModel::buildDiagnosticSummaryText
                            )
                        }

                        composable(ROUTE_ACADEMY) {
                            AcademyScreen(
                                uiState = uiState,
                                onSelectSubTab = viewModel::setAcademySubTab,
                                onToggleModule = viewModel::toggleTrainingModule,
                                onRequestBootcamp = {
                                    viewModel.openBookingSheet(
                                        engagementTitle = "Hands-On SDET Bootcamp",
                                        clientType = ClientType.GRADUATE,
                                        prefillNotes = "Completed ${uiState.completedTrainingCount}/${uiState.totalTrainingModules} syllabus topics; interested in Hands-On SDET Bootcamp."
                                    )
                                },
                                onRequestCareerOffer = { offer ->
                                    viewModel.openBookingSheet(
                                        engagementTitle = offer.name,
                                        clientType = ClientType.GRADUATE
                                    )
                                },
                                onBookCareerGuidance = { offering ->
                                    viewModel.openBookingSheet(
                                        engagementTitle = "IT Graduate Career Launchpad",
                                        clientType = ClientType.GRADUATE,
                                        prefillNotes = "Career Guidance Focus: ${offering.title}"
                                    )
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    BookingModalSheet(
        draft = uiState.bookingDraft,
        engagementOffers = uiState.engagementOffers,
        onUpdateDraft = viewModel::updateBookingDraft,
        onSubmit = viewModel::submitBooking,
        onDismiss = viewModel::closeBookingSheet
    )

    SubmissionConfirmationDialog(
        inquiry = uiState.lastSubmittedInquiry,
        buildBriefText = viewModel::buildInquiryBriefText,
        onDismiss = viewModel::dismissSubmittedConfirmation
    )

    SavedInquiriesModalSheet(
        visible = uiState.showSavedInquiriesSheet,
        inquiries = uiState.savedInquiries,
        buildBriefText = viewModel::buildInquiryBriefText,
        onDeleteInquiry = viewModel::deleteInquiry,
        onBookNew = { viewModel.openBookingSheet() },
        onDismiss = { viewModel.setSavedInquiriesSheetVisible(false) }
    )
}
