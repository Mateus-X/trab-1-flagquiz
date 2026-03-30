package com.example.trabalhomobile3

import java.text.Normalizer
import java.util.Locale

object TextCleaner {

    fun normalize(value: String): String {
        val text = Normalizer.normalize(value.trim(), Normalizer.Form.NFD)
        return text
            .replace("\\p{InCombiningDiacriticalMarks}+".toRegex(), "")
            .lowercase(Locale.ROOT)
    }
}
