package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.FormatPaint
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.RequestQuote
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material.icons.outlined.FormatPaint
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.RequestQuote
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ui.StudioViewModel
import com.example.ui.components.QrShareBottomSheet
import com.example.ui.screens.ContactScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.QuoteScreen
import com.example.ui.screens.ServicesScreen
import com.example.ui.theme.JakeerPaintingsTheme

const val ROUTE_HOME = "home"
const val ROUTE_SERVICES = "services"
const val ROUTE_QUOTE = "quote"
const val ROUTE_CONTACT = "contact"

private data class StudioDestination(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val studioDestinations = listOf(
    StudioDestination(
        route = ROUTE_HOME,
        labelRes = R.string.nav_home,
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home,
        testTag = "nav_tab_home"
    ),
    StudioDestination(
        route = ROUTE_SERVICES,
        labelRes = R.string.nav_services,
        selectedIcon = Icons.Filled.FormatPaint,
        unselectedIcon = Icons.Outlined.FormatPaint,
        testTag = "nav_tab_services"
    ),
    StudioDestination(
        route = ROUTE_QUOTE,
        labelRes = R.string.nav_quote,
        selectedIcon = Icons.Filled.RequestQuote,
        unselectedIcon = Icons.Outlined.RequestQuote,
        testTag = "nav_tab_quote"
    ),
    StudioDestination(
        route = ROUTE_CONTACT,
        labelRes = R.string.nav_contact,
        selectedIcon = Icons.Filled.Call,
        unselectedIcon = Icons.Outlined.Call,
        testTag = "nav_tab_contact"
    )
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JakeerPaintingsTheme {
                JakeerPaintingsApp()
            }
        }
    }
}

@Composable
fun JakeerPaintingsApp(
    viewModel: StudioViewModel = viewModel()
) {
    val navController = rememberNavController()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    var showQrSheet by rememberSaveable { mutableStateOf(false) }

    fun navigateToTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            contentWindowInsets = if (useNavRail) {
                WindowInsets.safeDrawing.only(WindowInsetsSides.Vertical + WindowInsetsSides.End)
            } else {
                WindowInsets.safeDrawing
            },
            bottomBar = {
                if (!useNavRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        tonalElevation = 2.dp
                    ) {
                        studioDestinations.forEach { dest ->
                            val selected = currentDestination?.hierarchy?.any {
                                it.route == dest.route
                            } == true
                            val label = stringResource(id = dest.labelRes)
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateToTab(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                ),
                                modifier = Modifier.testTag(dest.testTag)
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
                if (useNavRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        windowInsets = WindowInsets.safeDrawing.only(
                            WindowInsetsSides.Vertical + WindowInsetsSides.Start
                        )
                    ) {
                        studioDestinations.forEach { dest ->
                            val selected = currentDestination?.hierarchy?.any {
                                it.route == dest.route
                            } == true
                            val label = stringResource(id = dest.labelRes)
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTab(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                ),
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = ROUTE_HOME,
                    modifier = Modifier.weight(1f)
                ) {
                    composable(ROUTE_HOME) {
                        HomeScreen(
                            uiState = uiState,
                            onBookFreeVisitClick = { navigateToTab(ROUTE_QUOTE) },
                            onExploreServicesClick = { navigateToTab(ROUTE_SERVICES) },
                            onSelectSwatch = viewModel::selectSwatch,
                            onUseSwatchInQuote = { swatch ->
                                viewModel.applySwatchToQuote(swatch)
                                navigateToTab(ROUTE_QUOTE)
                            },
                            onShowQrSheet = { showQrSheet = true },
                            onAddUserPhoto = viewModel::addUserPhoto,
                            onRemoveUserPhoto = viewModel::removeUserPhoto
                        )
                    }
                    composable(ROUTE_SERVICES) {
                        ServicesScreen(
                            uiState = uiState,
                            onCategorySelected = viewModel::selectServiceCategory,
                            onRequestQuoteForService = { service ->
                                viewModel.prefillServiceForQuote(service.title)
                                navigateToTab(ROUTE_QUOTE)
                            },
                            onEstimatorAreaChange = viewModel::updateEstimatorArea,
                            onFinishTierSelected = viewModel::selectFinishTier,
                            estimatorWhatsAppMessage = viewModel.buildEstimatorWhatsAppMessage()
                        )
                    }
                    composable(ROUTE_QUOTE) {
                        QuoteScreen(
                            uiState = uiState,
                            previewMessage = viewModel.buildQuotePreviewMessage(),
                            onNameChange = viewModel::updateCustomerName,
                            onPhoneChange = viewModel::updateCustomerPhone,
                            onLocalityChange = viewModel::updateLocality,
                            onToggleService = viewModel::toggleQuoteService,
                            onSelectBrand = viewModel::selectQuoteBrand,
                            onSelectPropertySize = viewModel::selectPropertySize,
                            onApproxSqFtChange = viewModel::updateApproxSqFt,
                            onSelectVisitWindow = viewModel::selectVisitWindow,
                            onNotesChange = viewModel::updateNotes,
                            onClearPreferredSwatch = viewModel::clearPreferredSwatch,
                            onResetForm = viewModel::resetQuoteForm,
                            onSubmitWhatsAppQuote = viewModel::validateAndBuildQuoteMessage
                        )
                    }
                    composable(ROUTE_CONTACT) {
                        ContactScreen(
                            onOpenQuoteForm = { navigateToTab(ROUTE_QUOTE) },
                            onShowQrSheet = { showQrSheet = true }
                        )
                    }
                }
            }
        }

        if (showQrSheet) {
            QrShareBottomSheet(
                onDismiss = { showQrSheet = false }
            )
        }
    }
}
