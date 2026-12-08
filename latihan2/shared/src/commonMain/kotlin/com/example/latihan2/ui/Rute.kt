package com.example.latihan2.ui

import androidx.navigation.NavHostController
import kotlinx.serialization.Serializable

@Serializable object RuteBeranda
@Serializable object RuteForm
@Serializable data class RuteDetail(val id: Int)
@Serializable object RuteAsisten
@Serializable object RuteProfil

fun NavHostController.pindahTab(rute: Any) {
    navigate(rute) {
        popUpTo(graph.startDestinationId)
        launchSingleTop = true
    }
}