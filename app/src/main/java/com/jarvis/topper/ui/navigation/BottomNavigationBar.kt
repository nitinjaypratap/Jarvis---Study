package com.jarvis.topper.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material.icons.filled.TrackChanges
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.navOptions
import com.jarvis.topper.ui.theme.JarvisCardBg
import com.jarvis.topper.ui.theme.JarvisCyan
import com.jarvis.topper.ui.theme.JarvisTextSecondary

@Composable
fun BottomNavigationBar(navController: NavHostController) {
    val items = listOf(
        Triple(Screen.Home, "Home", Icons.Filled.Home),
        Triple(Screen.Missions, "Missions", Icons.Filled.TrackChanges),
        Triple(Screen.Universe, "Universe", Icons.Filled.Explore),
        Triple(Screen.JarvisChat, "JARVIS", Icons.Filled.SmartToy),
        Triple(Screen.HeroProfile, "Hero", Icons.Filled.Person)
    )
    val entry by navController.currentBackStackEntryAsState()
    val currentRoute = entry?.destination?.route
    NavigationBar(containerColor = JarvisCardBg) {
        items.forEach { (screen, label, icon) ->
            val selected = currentRoute == screen.route
            NavigationBarItem(
                selected = selected,
                onClick = {
                    navController.navigate(screen.route, navOptions {
                        launchSingleTop = true
                        restoreState = true
                        popUpTo(Screen.Home.route) { saveState = true }
                    })
                },
                icon = { Icon(icon, contentDescription = label) },
                label = if (selected) ({ Text(label) }) else null,
                alwaysShowLabel = false,
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = JarvisCyan,
                    selectedTextColor = JarvisCyan,
                    unselectedIconColor = JarvisTextSecondary,
                    indicatorColor = JarvisCyan.copy(alpha = 0.12f)
                )
            )
        }
    }
}
