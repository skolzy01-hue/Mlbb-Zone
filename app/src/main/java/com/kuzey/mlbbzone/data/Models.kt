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

/** Kahramanın tek bir yeteneği: pasif, Q, W veya ulti. */
data class HeroAbility(
    val slot: String,
    val name: String,
    val tags: String,
    val cooldown: String?,
    val description: String,
    val icon: String? = null
)

data class Hero(
    val name: String,
    val role: HeroRole,
    val lanes: List<String>,
    val imageUrl: String? = null,
    val passive: String = "Açıklama eklenecek",
    val skills: String = "Açıklama eklenecek",
    val build: HeroBuild? = null,
    val abilities: List<HeroAbility> = emptyList()
)

data class Item(
    val name: String,
    val category: String,
    val imageUrl: String? = null,
    val activeDesc: String = "Açıklama eklenecek",
    val passiveDesc: String = "Açıklama eklenecek"
)
