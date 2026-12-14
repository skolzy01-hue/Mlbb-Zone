package com.kuzey.mlbbzone.data

enum class HeroRole(val label: String) {
    TANK("Tank"),
    FIGHTER("Savaşçı"),
    ASSASSIN("Suikastçı"),
    MAGE("Büyücü"),
    MARKSMAN("Nişancı"),
    SUPPORT("Destek")
}

/** Kahramanın önerilen buildi: dizilim (item adları), amblem ve Savaş Büyüsü. */
data class HeroBuild(
    val items: List<String>,
    val emblem: String,
    val battleSpell: String
)

data class Hero(
    val name: String,
    val role: HeroRole,
    val lanes: List<String>,
    val imageUrl: String? = null,
    val passive: String = "Açıklama eklenecek",
    val skills: String = "Açıklama eklenecek",
    val build: HeroBuild? = null
)

data class Item(
    val name: String,
    val category: String,
    val imageUrl: String? = null,
    val activeDesc: String = "Açıklama eklenecek",
    val passiveDesc: String = "Açıklama eklenecek"
)
