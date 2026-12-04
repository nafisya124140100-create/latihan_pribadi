package com.example.latihan2.ui

import kotlinx.serialization.Serializable

@Serializable object RuteBeranda
@Serializable object RuteForm
@Serializable data class RuteDetail(val id: Int)
@Serializable object RuteAsisten
@Serializable object RuteProfil

fun NavHostController.pindahTab(rute: Any) {
    navigate(rute) {
        popUpTo(graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}