package com.recphone.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

enum class ThemeStyle { SAMSUNG, XIAOMI, HUAWEI, PIXEL, GENERIC, CUSTOM }

/**
 * هر سبک یک پالت رنگی مستقل دارد. این‌ها بازطراحی نزدیک به حس هر برند هستند،
 * نه کپی دقیق رابط اختصاصی آن برند (که از طریق API عمومی اندروید ممکن نیست).
 */
private data class ThemeColors(val primary: Color, val background: Color, val surface: Color)

private val palettes = mapOf(
    ThemeStyle.SAMSUNG to ThemeColors(Color(0xFF1C64F2), Color(0xFF0B0D10), Color(0xFF161A1F)),
    ThemeStyle.XIAOMI to ThemeColors(Color(0xFFFF6900), Color(0xFF0C0C0C), Color(0xFF1A1A1A)),
    ThemeStyle.HUAWEI to ThemeColors(Color(0xFFE2001A), Color(0xFF0A0A0A), Color(0xFF181818)),
    ThemeStyle.PIXEL to ThemeColors(Color(0xFF8AB4F8), Color(0xFF131314), Color(0xFF1E1F20)),
    ThemeStyle.GENERIC to ThemeColors(Color(0xFF2ECC71), Color(0xFF0B0D0C), Color(0xFF181C1A)),
    ThemeStyle.CUSTOM to ThemeColors(Color(0xFF2ECC71), Color(0xFF0B0D0C), Color(0xFF181C1A)),
)

@Composable
fun RecPhoneTheme(style: ThemeStyle = ThemeStyle.GENERIC, darkMode: Boolean = true, content: @Composable () -> Unit) {
    val p = palettes[style] ?: palettes.getValue(ThemeStyle.GENERIC)
    val scheme = if (darkMode) {
        darkColorScheme(primary = p.primary, background = p.background, surface = p.surface)
    } else {
        lightColorScheme(primary = p.primary)
    }
    MaterialTheme(colorScheme = scheme, content = content)
}
