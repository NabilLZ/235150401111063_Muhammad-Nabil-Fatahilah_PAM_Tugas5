package com.filkom.mycv2

sealed class Screen(val route: String) {
    data object Login : Screen("login_screen")

    data object Daftar : Screen("daftar_screen")

    data object Detail : Screen("detail_screen/{nim}/{nama}") {
        fun createRoute(nim: String, nama: String) = "detail_screen/$nim/$nama"
    }
}