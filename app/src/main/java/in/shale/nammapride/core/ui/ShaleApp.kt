package `in`.shale.nammapride.core.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Feedback
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import `in`.shale.nammapride.feature.auth.AdminLoginScreen
import `in`.shale.nammapride.feature.dashboard.DashboardScreen
import `in`.shale.nammapride.feature.feedback.FeedbackScreen
import `in`.shale.nammapride.feature.gallery.GalleryScreen
import `in`.shale.nammapride.feature.meals.MealsScreen
import `in`.shale.nammapride.feature.stars.StarsScreen

private enum class Route(val label: String) {
    Home("Home"), Meals("Meals"), Gallery("Gallery"), Stars("Stars"), Feedback("Feedback"), Admin("Admin")
}

@Composable
fun ShaleApp() {
    val navController = rememberNavController()
    val current by navController.currentBackStackEntryAsState()
    val active = current?.destination?.route ?: Route.Home.name

    Scaffold(
        bottomBar = {
            NavigationBar {
                listOf(Route.Home, Route.Meals, Route.Gallery, Route.Stars, Route.Feedback).forEach { route ->
                    NavigationBarItem(
                        selected = active == route.name,
                        onClick = { navController.navigate(route.name) { launchSingleTop = true } },
                        icon = {
                            val icon = when (route) {
                                Route.Home -> Icons.Default.Home
                                Route.Meals -> Icons.Default.Restaurant
                                Route.Gallery -> Icons.Default.Image
                                Route.Stars -> Icons.Default.Star
                                Route.Feedback -> Icons.Default.Feedback
                                Route.Admin -> Icons.Default.Home
                            }
                            Icon(icon, contentDescription = route.label)
                        },
                        label = { Text(route.label) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Route.Home.name,
            modifier = Modifier.padding(padding)
        ) {
            composable(Route.Home.name) { DashboardScreen(onOpenAdmin = { navController.navigate(Route.Admin.name) }) }
            composable(Route.Meals.name) { MealsScreen() }
            composable(Route.Gallery.name) { GalleryScreen() }
            composable(Route.Stars.name) { StarsScreen() }
            composable(Route.Feedback.name) { FeedbackScreen() }
            composable(Route.Admin.name) { AdminLoginScreen() }
        }
    }
}
