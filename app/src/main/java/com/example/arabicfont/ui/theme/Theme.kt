package com.example.arabicfont.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.arabicfont.R
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont

val provider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = R.array.com_google_android_gms_fonts_certs
)
val AlexandriaFont = FontFamily(
    Font(googleFont = GoogleFont("Alexandria"), fontProvider = provider, weight = FontWeight.Bold),
    Font(googleFont = GoogleFont("Alexandria"), fontProvider = provider, weight = FontWeight.Normal)
)

val NotoKufiFont = FontFamily(
    Font(googleFont = GoogleFont("Noto Kufi Arabic"), fontProvider = provider, weight = FontWeight.Bold),
    Font(googleFont = GoogleFont("Noto Kufi Arabic"), fontProvider = provider, weight = FontWeight.Normal)
)
val RobotoFont = FontFamily(
    Font(googleFont = GoogleFont("Roboto"), fontProvider = provider, weight = FontWeight.Bold),
    Font(googleFont = GoogleFont("Roboto"), fontProvider = provider, weight = FontWeight.Normal)
)
val InterFont = FontFamily(
    Font(googleFont = GoogleFont("Inter"), fontProvider = provider, weight = FontWeight.Bold),
    Font(googleFont = GoogleFont("Inter"), fontProvider = provider, weight = FontWeight.Normal)
)

val AppTypography = Typography(
    // Large, expressive headers (Alexandria)
    displayLarge = TextStyle(
        fontFamily = AlexandriaFont,
        fontWeight = FontWeight.Bold,
        fontSize = 57.sp
    ),

    // Standard section headers (Noto Kufi)
    headlineMedium = TextStyle(
        fontFamily = NotoKufiFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 28.sp
    ),

    // UI Titles and Body (Noto Kufi)
    titleLarge = TextStyle(
        fontFamily = NotoKufiFont,
        fontWeight = FontWeight.Medium,
        fontSize = 22.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = NotoKufiFont,
        fontSize = 16.sp
    )
)

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
fun ArabicFontTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    // You can define color schemes here too
    val colorScheme = if (darkTheme) darkColorScheme() else lightColorScheme()

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography, // Your Noto Kufi + Alexandria setup
        content = content
    )
}

//@Composable
//fun ArabicFontTheme(
//    darkTheme: Boolean = isSystemInDarkTheme(),
//    // Dynamic color is available on Android 12+
//    dynamicColor: Boolean = true,
//    content: @Composable () -> Unit
//) {
//    val colorScheme = when {
//        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
//            val context = LocalContext.current
//            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
//        }
//
//        darkTheme -> DarkColorScheme
//        else -> LightColorScheme
//    }
//
//    MaterialTheme(
//        colorScheme = colorScheme,
//        typography = Typography,
//        content = content
//    )
//}