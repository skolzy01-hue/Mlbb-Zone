package com.kuzey.mlbbzone.data

/** Oyun içi terimlerin tek bir satırı: ad ve açıklama. */
data class GameTerm(val name: String, val description: String)

/** Terim bölümü: başlık (ör. "Nitelik Rehberi") ve o bölümdeki terimler. */
data class GameTermSection(val title: String, val terms: List<GameTerm>)

private fun t(name: String, description: String) = GameTerm(name, description)

val GAME_TERMS: List<GameTermSection> = listOf(
    GameTermSection(
        "Nitelik Rehberi",
        listOf(
            t("Can Çalma", "Temel Saldırılarla verilen hasara oranla Can yenileme özelliği."),
            t("Beceri Can Çalması", "Becerilerle verilen hasara oranla Can yenileme özelliği."),
            t("Hibrit Can Çalma", "Can Çalma (Temel Saldırılar) + Beceri Can Çalması (Beceriler)."),
            t("Fiziksel Savunma", "Alınan Fiziksel Hasarı azaltan bir özellik."),
            t("Büyü Direnci", "Alınan Büyü Hasarını azaltan bir özellik."),
            t("Fiziksel Zırh Delme", "Rakiplerin Fiziksel Savunmasını azaltan bir özellik."),
            t("Büyü Nüfuzu", "Rakiplerin Büyü Direncini azaltan bir özellik.")
        )
    ),
    GameTermSection(
        "Durum Rehberi",
        listOf(
            t("Dondurma", "Üst Seviyeli Kontrol Etkisi: Rakibin hareket etmesini, Temel Saldırı atmasını ve beceri kullanmasını engeller. Bu etki çok sayıda beceriyi kesintiye uğratabilir."),
            t("Taşlaşma", "Üst Seviyeli Kontrol Etkisi: Rakibin hareket etmesini, Temel Saldırı atmasını ve beceri kullanmasını engeller. Bu etki çok sayıda beceriyi kesintiye uğratabilir."),
            t("Havaya Savurma", "Üst Seviyeli Kontrol Etkisi: Rakibin hareket etmesini, Temel Saldırı atmasını ve beceri kullanmasını engeller. Çok sayıda beceriyi ve Sıçrama veya Atılma etkisini kesintiye uğratabilir."),
            t("Dönüşme", "Üst Seviyeli Kontrol Etkisi: Rakibin beceri kullanmasını ve Temel Saldırı atmasını engeller ve onu bir yaratığa dönüştürür. Bu etki çok sayıda beceriyi kesintiye uğratabilir."),
            t("Baskılama", "Nihai Seviyeli Kontrol Etkisi: Rakibin hareket etmesini, Temel Saldırı atmasını ve beceri kullanmasını engeller. Çok sayıda beceriyi ve Sıçrama veya Atılma etkisini bozabilir. Bu etkiden kurtulunamaz.")
        )
    ),
    GameTermSection(
        "Genel Terimler",
        listOf(
            t("Uyarlanabilir Nüfuz", "Kahramanın ekstra Fiziksel Saldırısı ekstra Büyü Gücünden daha yüksekse, özellik kısmında yazan miktar kadar Fiziksel Zırh Delmeyi arttırır. Kahramanın ekstra Büyü Gücü ekstra Fiziksel Saldırısından daha yüksekse, özellik kısmında yazan miktar kadar Büyü Nüfuzunu arttırır. (her ikisi de birbirine eşitse, hangisinin seçileceği kahramanın hasar türüne göre belirlenir.)"),
            t("Uyarlanabilir Hasar", "Kahramanın ekstra Fiziksel Saldırısı ekstra Büyü Gücünden daha yüksekse, özellik kısmında yazan miktar kadar Fiziksel Hasarı arttırır. Kahramanın ekstra Büyü Gücü ekstra Fiziksel Saldırısından daha yüksekse, özellik kısmında yazan miktar kadar Büyü Hasarını arttırır. (her ikisi de birbirine eşitse, hangisinin seçileceği kahramanın hasar türüne göre belirlenir.)"),
            t("Baskın", "Dolaşarak rakibe pusu atmaya denir."),
            t("Kaplumbağa", "Savaş alanının benzersiz bir canavarı. Bu canavarı kesen kahramanlar özel bir Güçlendirme ile Altın kazanır."),
            t("Lord", "Savaş alanının benzersiz bir canavarı. Bu canavarı kesen kahramanlar Altın kazanır ve rakibin üssüne saldırması için Lord'u yardıma çağırır.")
        )
    )
)
