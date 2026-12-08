package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.outlined.CloudDownload
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.ui.navigation.DiscoverRoute
import com.example.ui.navigation.LanguageHubRoute
import com.example.ui.navigation.LessonPlayerRoute
import com.example.ui.navigation.OfflineSyncRoute
import com.example.ui.screens.HomeDiscoveryScreen
import com.example.ui.screens.LanguageHubScreen
import com.example.ui.screens.LessonPlayerScreen
import com.example.ui.screens.OfflineSyncScreen
import com.example.ui.theme.AfriLingoTheme
import com.example.ui.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AfriLingoTheme {
                AfriLingoApp()
            }
        }
    }
}

@Composable
fun AfriLingoApp(
    viewModel: MainViewModel = viewModel()
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    val isDiscover = currentDestination?.hasRoute<DiscoverRoute>() == true
    val isOffline = currentDestination?.hasRoute<OfflineSyncRoute>() == true
    val showTopLevelNav = isDiscover || isOffline || currentDestination == null

    val navigateTopLevel: (Any) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            contentWindowInsets = if (showTopLevelNav) WindowInsets.safeDrawing else WindowInsets(0, 0, 0, 0),
            containerColor = MaterialTheme.colorScheme.background,
            bottomBar = {
                if (showTopLevelNav && !useRail) {
                    NavigationBar {
                        NavigationBarItem(
                            selected = isDiscover || currentDestination == null,
                            onClick = { navigateTopLevel(DiscoverRoute) },
                            modifier = Modifier.testTag("nav_discover"),
                            icon = {
                                Icon(
                                    imageVector = if (isDiscover) Icons.Filled.Explore else Icons.Outlined.Explore,
                                    contentDescription = stringResource(R.string.nav_discover)
                                )
                            },
                            label = { Text(stringResource(R.string.nav_discover)) }
                        )
                        NavigationBarItem(
                            selected = isOffline,
                            onClick = { navigateTopLevel(OfflineSyncRoute) },
                            modifier = Modifier.testTag("nav_offline"),
                            icon = {
                                Icon(
                                    imageVector = if (isOffline) Icons.Filled.CloudDownload else Icons.Outlined.CloudDownload,
                                    contentDescription = stringResource(R.string.nav_offline)
                                )
                            },
                            label = { Text(stringResource(R.string.nav_offline)) }
                        )
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (showTopLevelNav && useRail) {
                    NavigationRail {
                        NavigationRailItem(
                            selected = isDiscover || currentDestination == null,
                            onClick = { navigateTopLevel(DiscoverRoute) },
                            modifier = Modifier.testTag("rail_discover"),
                            icon = {
                                Icon(
                                    imageVector = if (isDiscover) Icons.Filled.Explore else Icons.Outlined.Explore,
                                    contentDescription = stringResource(R.string.nav_discover)
                                )
                            },
                            label = { Text(stringResource(R.string.nav_discover)) }
                        )
                        NavigationRailItem(
                            selected = isOffline,
                            onClick = { navigateTopLevel(OfflineSyncRoute) },
                            modifier = Modifier.testTag("rail_offline"),
                            icon = {
                                Icon(
                                    imageVector = if (isOffline) Icons.Filled.CloudDownload else Icons.Outlined.CloudDownload,
                                    contentDescription = stringResource(R.string.nav_offline)
                                )
                            },
                            label = { Text(stringResource(R.string.nav_offline)) }
                        )
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = DiscoverRoute,
                    modifier = Modifier.weight(1f)
                ) {
                    composable<DiscoverRoute> {
                        HomeDiscoveryScreen(
                            viewModel = viewModel,
                            onOpenLanguageHub = { langId ->
                                navController.navigate(LanguageHubRoute(langId))
                            }
                        )
                    }
                    composable<LanguageHubRoute> { entry ->
                        val route = entry.toRoute<LanguageHubRoute>()
                        LanguageHubScreen(
                            languageId = route.languageId,
                            viewModel = viewModel,
                            onBack = { navController.popBackStack() },
                            onStartLesson = { langId, lessonId ->
                                navController.navigate(LessonPlayerRoute(langId, lessonId))
                            }
                        )
                    }
                    composable<LessonPlayerRoute> { entry ->
                        val route = entry.toRoute<LessonPlayerRoute>()
                        LessonPlayerScreen(
                            languageId = route.languageId,
                            lessonId = route.lessonId,
                            viewModel = viewModel,
                            onExit = { navController.popBackStack() }
                        )
                    }
                    composable<OfflineSyncRoute> {
                        OfflineSyncScreen(
                            viewModel = viewModel,
                            onOpenLanguageHub = { langId ->
                                navController.navigate(LanguageHubRoute(langId))
                            }
                        )
                    }
                }
            }
        }
    }
}
