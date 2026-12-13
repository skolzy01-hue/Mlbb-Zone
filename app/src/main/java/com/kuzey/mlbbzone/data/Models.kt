package com.kuzey.mlbbzone.data

enum class HeroRole(val label: String) {
    TANK("Tank"),
    FIGHTER("Savaşçı"),
    ASSASSIN("Suikastçı"),
    MAGE("Büyücü"),
    MARKSMAN("Nişancı"),
    SUPPORT("Destek")
}

data class Hero(
    val name: String,
    val role: HeroRole,
    val lanes: List<String>,
    val imageUrl: String? = null,
    val passive: String = "Açıklama eklenecek",
    val skills: String = "Açıklama eklenecek"
)

data class Item(
    val name: String,
    val category: String,
    val imageUrl: String? = null,
    val activeDesc: String = "Açıklama eklenecek",
    val passiveDesc: String = "Açıklama eklenecek",
    /** Fiyat ve sabit özellikler, her satır ayrı. Boşsa kart gösterilmez. */
    val stats: String = ""
)
