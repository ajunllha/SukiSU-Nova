package com.kaer.starsu.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * StarSU font style switch point.
 *
 * Previewed for the user (easysu-font-round.png / easysu-font-thin.png) but not
 * finalized yet, so the default stays [EasySuFontStyle.SYSTEM] and the app
 * looks exactly as before. Once a style is chosen, flip [variant] and drop the
 * bundled font files into res/font, then point [fontFamily] at them:
 * - ROUND: an open rounded CJK font (e.g. ZCOOL KuaiLe / 站酷快乐体, OFL),
 *   subset to keep the APK small.
 * - THIN: system sans at light weights with wider letter spacing, or a
 *   bundled Noto Sans CJK Light subset (OFL).
 * - HAND: handwriting feel (preview easysu-font-hand.png); cursive family for
 *   display/headline/title, clear sans body. Bundle an OFL handwriting CJK
 *   font (e.g. Ma Shan Zheng / 马善政, OFL) subset for the real look.
 * - TECH: futuristic mono feel (preview easysu-font-tech.png); monospace
 *   family, bold weights, wide letter spacing for uppercase Latin accents
 *   and tabular numbers, heavy CJK titles.
 * Only open-licensed fonts (OFL) may be bundled; do not ship commercial fonts.
 */
enum class EasySuFontStyle {
    SYSTEM,
    ROUND,
    THIN,
    HAND,
    TECH,
}

object EasySuFontConfig {
    /** Change this one line to switch the whole Material typography. */
    val variant: EasySuFontStyle = EasySuFontStyle.SYSTEM

    /**
     * Font family for the chosen style. SYSTEM uses the platform default;
     * ROUND/THIN currently fall back to it too until the bundled font files
     * land in res/font (then: FontFamily(Font(R.font.xxx, FontWeight...))).
     */
    val fontFamily: FontFamily
        get() = when (variant) {
            EasySuFontStyle.SYSTEM -> FontFamily.Default
            EasySuFontStyle.ROUND -> FontFamily.Default
            EasySuFontStyle.THIN -> FontFamily.Default
            // Until a bundled handwriting font lands, cursive is the closest
            // platform family; body text overrides back to Default below.
            EasySuFontStyle.HAND -> FontFamily.Cursive
            EasySuFontStyle.TECH -> FontFamily.Monospace
        }
}

private fun TextStyle.withEasySuFont(
    weight: FontWeight,
    letterSpacing: Float,
    family: FontFamily = EasySuFontConfig.fontFamily,
): TextStyle = copy(
    fontFamily = family,
    fontWeight = weight,
    letterSpacing = letterSpacing.sp,
)

fun easySuTypography(style: EasySuFontStyle = EasySuFontConfig.variant): Typography {
    val base = Typography(
        bodyLarge = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Normal,
            fontSize = 16.sp,
            lineHeight = 24.sp,
            letterSpacing = 0.5.sp
        )
    )
    return when (style) {
        EasySuFontStyle.SYSTEM -> base
        // Rounded/cute: heavier weights everywhere, tight spacing.
        EasySuFontStyle.ROUND -> Typography(
            displayLarge = base.displayLarge.withEasySuFont(FontWeight.ExtraBold, 0f),
            displayMedium = base.displayMedium.withEasySuFont(FontWeight.ExtraBold, 0f),
            displaySmall = base.displaySmall.withEasySuFont(FontWeight.ExtraBold, 0f),
            headlineLarge = base.headlineLarge.withEasySuFont(FontWeight.Bold, 0f),
            headlineMedium = base.headlineMedium.withEasySuFont(FontWeight.Bold, 0f),
            headlineSmall = base.headlineSmall.withEasySuFont(FontWeight.Bold, 0f),
            titleLarge = base.titleLarge.withEasySuFont(FontWeight.Bold, 0f),
            titleMedium = base.titleMedium.withEasySuFont(FontWeight.Bold, 0.1f),
            titleSmall = base.titleSmall.withEasySuFont(FontWeight.Bold, 0.1f),
            bodyLarge = base.bodyLarge.withEasySuFont(FontWeight.SemiBold, 0.2f),
            bodyMedium = base.bodyMedium.withEasySuFont(FontWeight.SemiBold, 0.2f),
            bodySmall = base.bodySmall.withEasySuFont(FontWeight.SemiBold, 0.2f),
            labelLarge = base.labelLarge.withEasySuFont(FontWeight.Bold, 0.1f),
            labelMedium = base.labelMedium.withEasySuFont(FontWeight.Bold, 0.1f),
            labelSmall = base.labelSmall.withEasySuFont(FontWeight.Bold, 0.1f),
        )
        // Thin/premium: light weights, wide letter spacing.
        EasySuFontStyle.THIN -> Typography(
            displayLarge = base.displayLarge.withEasySuFont(FontWeight.Thin, 1f),
            displayMedium = base.displayMedium.withEasySuFont(FontWeight.Thin, 1f),
            displaySmall = base.displaySmall.withEasySuFont(FontWeight.Light, 0.8f),
            headlineLarge = base.headlineLarge.withEasySuFont(FontWeight.Light, 0.8f),
            headlineMedium = base.headlineMedium.withEasySuFont(FontWeight.Light, 0.6f),
            headlineSmall = base.headlineSmall.withEasySuFont(FontWeight.Light, 0.6f),
            titleLarge = base.titleLarge.withEasySuFont(FontWeight.Light, 0.6f),
            titleMedium = base.titleMedium.withEasySuFont(FontWeight.Normal, 0.8f),
            titleSmall = base.titleSmall.withEasySuFont(FontWeight.Normal, 0.8f),
            bodyLarge = base.bodyLarge.withEasySuFont(FontWeight.Light, 1f),
            bodyMedium = base.bodyMedium.withEasySuFont(FontWeight.Light, 1f),
            bodySmall = base.bodySmall.withEasySuFont(FontWeight.Light, 1f),
            labelLarge = base.labelLarge.withEasySuFont(FontWeight.Normal, 1.2f),
            labelMedium = base.labelMedium.withEasySuFont(FontWeight.Normal, 1.2f),
            labelSmall = base.labelSmall.withEasySuFont(FontWeight.Normal, 1.2f),
        )
        // Handwriting/casual: cursive display/headline/title, clear sans body.
        EasySuFontStyle.HAND -> Typography(
            displayLarge = base.displayLarge.withEasySuFont(FontWeight.Bold, 0.5f),
            displayMedium = base.displayMedium.withEasySuFont(FontWeight.Bold, 0.5f),
            displaySmall = base.displaySmall.withEasySuFont(FontWeight.Bold, 0.5f),
            headlineLarge = base.headlineLarge.withEasySuFont(FontWeight.Bold, 0.5f),
            headlineMedium = base.headlineMedium.withEasySuFont(FontWeight.Bold, 0.5f),
            headlineSmall = base.headlineSmall.withEasySuFont(FontWeight.Bold, 0.5f),
            titleLarge = base.titleLarge.withEasySuFont(FontWeight.Bold, 0.5f),
            titleMedium = base.titleMedium.withEasySuFont(FontWeight.SemiBold, 0.5f),
            titleSmall = base.titleSmall.withEasySuFont(FontWeight.SemiBold, 0.5f),
            bodyLarge = base.bodyLarge.withEasySuFont(FontWeight.Normal, 0.5f, FontFamily.Default),
            bodyMedium = base.bodyMedium.withEasySuFont(FontWeight.Normal, 0.5f, FontFamily.Default),
            bodySmall = base.bodySmall.withEasySuFont(FontWeight.Normal, 0.5f, FontFamily.Default),
            labelLarge = base.labelLarge.withEasySuFont(FontWeight.SemiBold, 0.5f),
            labelMedium = base.labelMedium.withEasySuFont(FontWeight.SemiBold, 0.5f),
            labelSmall = base.labelSmall.withEasySuFont(FontWeight.SemiBold, 0.5f),
        )
        // Tech/futuristic: monospace, bold, wide spacing, tabular numbers.
        EasySuFontStyle.TECH -> Typography(
            displayLarge = base.displayLarge.withEasySuFont(FontWeight.ExtraBold, 2f),
            displayMedium = base.displayMedium.withEasySuFont(FontWeight.ExtraBold, 2f),
            displaySmall = base.displaySmall.withEasySuFont(FontWeight.ExtraBold, 1.5f),
            headlineLarge = base.headlineLarge.withEasySuFont(FontWeight.Bold, 1.5f),
            headlineMedium = base.headlineMedium.withEasySuFont(FontWeight.Bold, 1.5f),
            headlineSmall = base.headlineSmall.withEasySuFont(FontWeight.Bold, 1.2f),
            titleLarge = base.titleLarge.withEasySuFont(FontWeight.Bold, 1.2f),
            titleMedium = base.titleMedium.withEasySuFont(FontWeight.Bold, 1.2f),
            titleSmall = base.titleSmall.withEasySuFont(FontWeight.Bold, 1.2f),
            bodyLarge = base.bodyLarge.withEasySuFont(FontWeight.Medium, 0.8f),
            bodyMedium = base.bodyMedium.withEasySuFont(FontWeight.Medium, 0.8f),
            bodySmall = base.bodySmall.withEasySuFont(FontWeight.Medium, 0.8f),
            labelLarge = base.labelLarge.withEasySuFont(FontWeight.Bold, 1.5f),
            labelMedium = base.labelMedium.withEasySuFont(FontWeight.Bold, 1.5f),
            labelSmall = base.labelSmall.withEasySuFont(FontWeight.Bold, 1.5f),
        )
    }
}

val Typography: Typography = easySuTypography()
