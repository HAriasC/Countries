package com.code.countries.presentation.navigation

sealed class Screen(val route: String) {
    data object CountriesList : Screen(route = "countries_list")
    data object Favorites : Screen("favorites")
    data object CountryDetail : Screen(route = "country_detail/{countryId}") {
        fun withArgs(countryId: String): String {
            return "country_detail/$countryId"
        }
    }
}