package com.animestream.template.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.animestream.template.AppConfig
import com.animestream.template.data.SampleData
import com.animestream.template.data.SettingsStore
import com.animestream.template.ui.screens.CommunityScreen
import com.animestream.template.ui.screens.HomeScreen
import com.animestream.template.ui.screens.NotificationsScreen
import com.animestream.template.ui.screens.ScheduleScreen
import com.animestream.template.ui.screens.SearchScreen
import com.animestream.template.ui.screens.SettingsScreen
import com.animestream.template.ui.screens.WebPageScreen

/** The five bottom-bar tabs. Add, remove or reorder them here. */
enum class Tab(val route: String, val label: String, val icon: ImageVector, val selectedIcon: ImageVector) {
    HOME("home", "Home", Icons.Outlined.Home, Icons.Filled.Home),
    SEARCH("search", "Search", Icons.Outlined.Search, Icons.Filled.Search),
    SCHEDULE("schedule", "Schedule", Icons.Outlined.CalendarMonth, Icons.Filled.CalendarMonth),
    COMMUNITY("community", "Community", Icons.Outlined.Forum, Icons.Filled.Forum),
    SETTINGS("settings", "Settings", Icons.Outlined.Settings, Icons.Filled.Settings),
}

/** Screens opened from the top bar. They show a back arrow and no bottom bar. */
object Routes {
    const val NOTIFICATIONS = "notifications"
    const val PROFILE = "profile"
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppRoot(settings: SettingsStore) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val route = backStackEntry?.destination?.route ?: Tab.HOME.route
    val currentTab = Tab.entries.firstOrNull { it.route == route }
    val hasUnread = SampleData.notifications.any { it.unread }

    Scaffold(
        topBar = {
            if (currentTab != null) {
                TopAppBar(
                    title = { Text(if (currentTab == Tab.HOME) AppConfig.APP_NAME else currentTab.label) },
                    actions = {
                        IconButton(onClick = { navController.navigate(Routes.NOTIFICATIONS) }) {
                            BadgedBox(badge = { if (hasUnread) Badge() }) {
                                Icon(Icons.Outlined.Notifications, contentDescription = "Notifications")
                            }
                        }
                        IconButton(onClick = { navController.navigate(Routes.PROFILE) }) {
                            Icon(Icons.Outlined.AccountCircle, contentDescription = "Profile")
                        }
                    },
                )
            } else {
                TopAppBar(
                    title = { Text(if (route == Routes.PROFILE) "Profile" else "Notifications") },
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    },
                )
            }
        },
        bottomBar = {
            if (currentTab != null) {
                NavigationBar {
                    Tab.entries.forEach { tab ->
                        val selected = tab == currentTab
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(tab.route) {
                                    popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(if (selected) tab.selectedIcon else tab.icon, contentDescription = null) },
                            label = { Text(tab.label) },
                        )
                    }
                }
            }
        },
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Tab.HOME.route,
            modifier = Modifier.padding(padding),
        ) {
            composable(Tab.HOME.route) { HomeScreen() }
            composable(Tab.SEARCH.route) { SearchScreen() }
            composable(Tab.SCHEDULE.route) { ScheduleScreen() }
            composable(Tab.COMMUNITY.route) { CommunityScreen() }
            composable(Tab.SETTINGS.route) { SettingsScreen(settings) }
            composable(Routes.NOTIFICATIONS) { NotificationsScreen() }
            composable(Routes.PROFILE) { WebPageScreen(url = AppConfig.PROFILE_URL) }
        }
    }
}
