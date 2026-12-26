package com.example

import androidx.compose.ui.graphics.Color
import com.example.ui.screens.formatColoredQuranText
import org.junit.Assert.assertEquals
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun page106DivineWordsAreCrimsonRed() {
        val sample = "بِسْمِ ٱللَّهِ ٱلرَّحْمَٰنِ ٱلرَّحِيمِ قُلِ ٱللَّهُ يُفْتِيكُمْ وَهُوَ يَرِثُهَا رَّبِّهِمْ وَٱللَّهُ بِكُلِّ شَىْءٍ"
        val styled = formatColoredQuranText(sample, isDarkBg = false)
        val redSubstrings = styled.spanStyles
            .filter { it.item.color == Color(0xFFD32F2F) }
            .map { styled.text.substring(it.start, it.end) }
        assertEquals(
            listOf("ٱللَّهِ", "ٱللَّهُ", "وَهُوَ", "رَّبِّهِمْ", "وَٱللَّهُ"),
            redSubstrings
        )
    }
}
