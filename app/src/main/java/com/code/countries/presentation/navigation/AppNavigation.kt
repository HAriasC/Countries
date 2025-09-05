package com.code.countries.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.code.countries.presentation.ui.detail.CountryDetailScreen
import com.code.countries.presentation.ui.favorites.FavoritesScreen
import com.code.countries.presentation.ui.home.CountriesScreen

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.CountriesList.route
    ) {
        composable(route = Screen.CountriesList.route) {
            CountriesScreen(
                onCountryClick = { countryOfficialName ->
                    navController.navigate(
                        route = Screen.CountryDetail.withArgs(countryId = countryOfficialName)
                    )
                }
            )
        }

        composable(route = Screen.Favorites.route) {
            FavoritesScreen(
                onCountryClick = { countryId ->
                    navController.navigate(route = Screen.CountryDetail.withArgs(countryId))
                }
            )
        }

        composable(
            route = Screen.CountryDetail.route,
            arguments = listOf(navArgument(name = "countryId") { type = NavType.StringType })
        ) { backStackEntry ->
            CountryDetailScreen(
                onNavigateUp = { navController.popBackStack() }
            )
        }
    }
}