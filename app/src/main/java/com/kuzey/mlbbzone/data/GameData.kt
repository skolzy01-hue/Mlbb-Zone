package com.kuzey.mlbbzone.data

// Kahraman ve item verileri uygulamanın içinde tutulur.
// Yeni kahraman ya da item eklemek için bu listeleri düzenleyip yeni sürüm yayınlarsın.
object GameData {

    val heroes: List<Hero> = listOf(
        Hero("Tigreal", HeroRole.TANK, listOf("Dolaşım")),
        Hero("Akai", HeroRole.TANK, listOf("Dolaşım", "Orman")),
        Hero("Franco", HeroRole.TANK, listOf("Dolaşım")),
        Hero("Balmond", HeroRole.FIGHTER, listOf("EXP", "Orman")),
        Hero("Alucard", HeroRole.FIGHTER, listOf("Orman", "EXP")),
        Hero("Zilong", HeroRole.FIGHTER, listOf("EXP", "Orman")),
        Hero("Saber", HeroRole.ASSASSIN, listOf("Orman", "Dolaşım")),
        Hero("Karina", HeroRole.ASSASSIN, listOf("Orman")),
        Hero("Fanny", HeroRole.ASSASSIN, listOf("Orman")),
        Hero("Alice", HeroRole.MAGE, listOf("EXP", "Orta")),
        Hero("Eudora", HeroRole.MAGE, listOf("Orta")),
        Hero("Nana", HeroRole.MAGE, listOf("Orta", "Dolaşım")),
        Hero("Miya", HeroRole.MARKSMAN, listOf("Alt")),
        Hero("Layla", HeroRole.MARKSMAN, listOf("Alt")),
        Hero("Bruno", HeroRole.MARKSMAN, listOf("Alt")),
        Hero("Rafaela", HeroRole.SUPPORT, listOf("Dolaşım")),
        Hero("Estes", HeroRole.SUPPORT, listOf("Dolaşım")),
        Hero("Angela", HeroRole.SUPPORT, listOf("Dolaşım"))
    )

    val items: List<Item> = listOf(
        Item("Antik Zırh", "Savunma"),
        Item("Athena Kalkanı", "Savunma"),
        Item("Avcı Darbesi", "Fiziksel"),
        Item("Yıldız Tırpanı", "Büyü"),
        Item("Umutsuzluk Kılıcı", "Fiziksel"),
        Item("Kutsal Kristal", "Büyü")
    )

    val allLanes: List<String> = listOf("EXP", "Orta", "Alt", "Orman", "Dolaşım")
}
