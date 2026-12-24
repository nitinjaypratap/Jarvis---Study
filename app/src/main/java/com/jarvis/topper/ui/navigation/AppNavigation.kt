package com.jarvis.topper.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.padding
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.jarvis.topper.ui.screens.boot.BootScreen
import com.jarvis.topper.ui.screens.dashboard.DashboardScreen
import com.jarvis.topper.ui.screens.hero.HeroProfileScreen
import com.jarvis.topper.ui.screens.privacy.PrivacyScreen
import com.jarvis.topper.ui.screens.registration.RegistrationScreen
import com.jarvis.topper.ui.screens.settings.SettingsScreen
import com.jarvis.topper.ui.screens.welcome.WelcomeScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.Boot.route) {
        composable(Screen.Boot.route) {
            BootScreen { hasProfile ->
                navController.navigate(if (hasProfile) Screen.Main.route else Screen.Welcome.route) {
                    popUpTo(Screen.Boot.route) { inclusive = true }
                }
            }
        }
        composable(Screen.Welcome.route) {
            WelcomeScreen {
                navController.navigate(Screen.Registration.route) {
                    popUpTo(Screen.Welcome.route) { inclusive = true }
                }
            }
        }
        composable(Screen.Registration.route) {
            RegistrationScreen(onProfileCreated = {
                navController.navigate(Screen.Main.route) {
                    popUpTo(Screen.Registration.route) { inclusive = true }
                }
            })
        }
        composable(Screen.Main.route) { MainScreen(navController) }
        composable(Screen.Settings.route) {
            SettingsScreen(
                onBack = { navController.popBackStack() },
                onProfileDeleted = {
                    navController.navigate(Screen.Welcome.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Privacy.route) {
            PrivacyScreen(
                onBack = { navController.popBackStack() },
                onProfileDeleted = {
                    navController.navigate(Screen.Welcome.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}

@Composable
private fun MainScreen(rootNavController: NavHostController) {
    val tabController = rememberNavController()
    androidx.compose.material3.Scaffold(
        containerColor = com.jarvis.topper.ui.theme.JarvisDarkBg,
        bottomBar = { BottomNavigationBar(tabController) }
    ) { padding ->
        NavHost(
            navController = tabController,
            startDestination = Screen.Home.route,
            modifier = androidx.compose.ui.Modifier.padding(padding)
        ) {
            composable(Screen.Home.route) {
                DashboardScreen(
                    onOpenMissions = { tabController.navigate(Screen.Missions.route) },
                    onOpenJarvis = { tabController.navigate(Screen.JarvisChat.route) }
                )
            }
            composable(Screen.Missions.route) { BasicFeatureScreen("MISSION CONTROL", "Your learning missions will appear here.") }
            composable(Screen.Universe.route) { BasicFeatureScreen("KNOWLEDGE GALAXY", "Explore subjects and unlock new worlds.") }
            composable(Screen.JarvisChat.route) { BasicFeatureScreen("JARVIS", "Your offline study mentor is ready. AI chat will be added in a later phase.") }
            composable(Screen.HeroProfile.route) {
                HeroProfileScreen(
                    onSettings = { rootNavController.navigate(Screen.Settings.route) },
                    onPrivacy = { rootNavController.navigate(Screen.Privacy.route) }
                )
            }
        }
    }
}
