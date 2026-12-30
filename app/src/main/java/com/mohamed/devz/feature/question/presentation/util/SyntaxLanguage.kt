package com.mohamed.devz.feature.question.presentation.util

enum class SyntaxLanguage(
    val label: String
) {
    KOTLIN("Kotlin"),
    JAVASCRIPT("JavaScript"),
    PYTHON("Python"),
    GENERIC("Other")
}

/** Highlighting rules for a language name coming from the backend. */
fun syntaxLanguageOf(name: String): SyntaxLanguage =
    SyntaxLanguage.entries.firstOrNull { it.label.equals(name, ignoreCase = true) } ?: SyntaxLanguage.GENERIC
