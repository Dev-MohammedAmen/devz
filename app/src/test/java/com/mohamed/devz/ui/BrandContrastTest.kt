package com.mohamed.devz.ui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import com.mohamed.devz.ui.theme.DarkExtendedColors
import com.mohamed.devz.ui.theme.DevzDarkColorScheme
import com.mohamed.devz.ui.theme.DevzLightColorScheme
import com.mohamed.devz.ui.theme.LightExtendedColors
import org.junit.Assert.assertTrue
import org.junit.Test

/** Guards WCAG AA (4.5:1) for body-size text on the surfaces the app is built from. */
class BrandContrastTest {

    private fun contrast(a: Color, b: Color): Float {
        val (light, dark) = listOf(a.luminance(), b.luminance()).sortedDescending()
        return (light + 0.05f) / (dark + 0.05f)
    }

    private fun assertReadable(name: String, text: Color, surface: Color) {
        val ratio = contrast(text, surface)
        assertTrue("$name is $ratio:1", ratio >= 4.5f)
    }

    @Test
    fun `labels stay readable on every stop of the brand gradient`() {
        listOf("dark" to DarkExtendedColors, "light" to LightExtendedColors).forEach { (theme, colors) ->
            colors.brandGradient.forEachIndexed { index, stop ->
                assertReadable("$theme stop $index", colors.onBrand, stop)
            }
        }
    }

    @Test
    fun `text stays readable on page and card surfaces`() {
        listOf("dark" to DevzDarkColorScheme, "light" to DevzLightColorScheme).forEach { (theme, scheme) ->
            listOf(scheme.background, scheme.surfaceContainer, scheme.surfaceContainerHigh).forEach { surface ->
                assertReadable("$theme onSurface", scheme.onSurface, surface)
                assertReadable("$theme onSurfaceVariant", scheme.onSurfaceVariant, surface)
                assertReadable("$theme primary", scheme.primary, surface)
            }
        }
    }
}
