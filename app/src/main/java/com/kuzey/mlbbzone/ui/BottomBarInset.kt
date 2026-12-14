package com.kuzey.mlbbzone.ui

import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** Yüzen alt barın yüksekliği. Kaydırılan ekranlar son öğeyi bu kadar yukarıda bitirir. */
val BottomBarClearance: Dp = 112.dp

/** Ekranların alt boşluğu: sekme içeriği tam ekran olduğu için ekranlar bunu kendi kaydırma alanına ekler. */
val LocalBottomBarInset = compositionLocalOf { 0.dp }
