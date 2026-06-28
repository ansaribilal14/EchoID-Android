package com.echoid.app.ui.navigation

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.echoid.app.ui.screens.*
import com.echoid.app.ui.screens.ai.AIScreen
import com.echoid.app.ui.screens.auth.LoginScreen
import com.echoid.app.ui.screens.auth.RegisterScreen
import com.echoid.app.ui.screens.communities.CommunitiesScreen
import com.echoid.app.ui.screens.discover.DiscoverScreen
import com.echoid.app.ui.screens.home.HomeScreen
import com.echoid.app.ui.screens.library.LibraryScreen
import com.echoid.app.ui.screens.messages.MessagesScreen
import com.echoid.app.ui.screens.notifications.NotificationsScreen
import com.echoid.app.ui.screens.profile.ProfileScreen
import com.echoid.app.ui.screens.settings.SettingsScreen
import com.echoid.app.ui.screens.splash.SplashScreen
import com.echoid.app.ui.screens.stats.StatsScreen

data class BottomNavItem(
    val screen: Screen,
    val label: String,
    val icon: ImageVector,
    val selectedIcon: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val bottomNavItems = listOf(
        BottomNavItem(Screen.Home, "Home", Icons.Default.Home, Icons.Default.Home),
        BottomNavItem(Screen.Discover, "Discover", Icons.Default.Search, Icons.Default.Search),
        BottomNavItem(Screen.Library, "Library", Icons.Default.LibraryMusic, Icons.Default.LibraryMusic),
        BottomNavItem(Screen.Stats, "Stats", Icons.Default.BarChart, Icons.Default.BarChart),
        BottomNavItem(Screen.AI, "AI", Icons.Default.Star, Icons.Default.Star)
    )

    val showBottomBar = bottomNavItems.any { it.screen.route == currentDestination?.route }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.95f),
                    tonalElevation = 8.dp
                ) {
                    bottomNavItems.forEach { item ->
                        NavigationBarItem(
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label, style = MaterialTheme.typography.labelSmall) },
                            selected = currentDestination?.hierarchy?.any { it.route == item.screen.route } == true,
                            onClick = {
                                navController.navigate(item.screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                selectedTextColor = MaterialTheme.colorScheme.primary,
                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                indicatorColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route,
            modifier = Modifier.padding(innerPadding),
            enterTransition = { slideInHorizontally(initialOffsetX = { it / 3 }) + fadeIn(animationSpec = tween(300)) },
            exitTransition = { slideOutHorizontally(targetOffsetX = { -it / 3 }) + fadeOut(animationSpec = tween(300)) },
            popEnterTransition = { slideInHorizontally(initialOffsetX = { -it / 3 }) + fadeIn(animationSpec = tween(300)) },
            popExitTransition = { slideOutHorizontally(targetOffsetX = { it / 3 }) + fadeOut(animationSpec = tween(300)) }
        ) {
            // Auth flow
            composable(Screen.Splash.route) { SplashScreen(navController) }
            composable(Screen.Onboarding.route) { /* Onboarding screen placeholder */ }
            composable(Screen.Login.route) { LoginScreen(navController) }
            composable(Screen.Register.route) { RegisterScreen(navController) }

            // Main tabs
            composable(Screen.Home.route) { HomeScreen(navController) }
            composable(Screen.Discover.route) { DiscoverScreen(navController) }
            composable(Screen.Library.route) { LibraryScreen(navController) }
            composable(Screen.Stats.route) { StatsScreen(navController) }
            composable(Screen.AI.route) { AIScreen(navController) }

            // Secondary screens
            composable(Screen.Communities.route) { CommunitiesScreen(navController) }
            composable(
                route = Screen.Profile.route,
                arguments = listOf(navArgument("userId") { type = NavType.StringType })
            ) { ProfileScreen(navController) }
            composable(Screen.Messages.route) { MessagesScreen(navController) }
            composable(Screen.Notifications.route) { NotificationsScreen(navController) }
            composable(Screen.Settings.route) { SettingsScreen(navController) }
        }
    }
}