package com.example.myapplication.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration

private val DarkColorScheme = darkColorScheme(
    primary = accentBlue,//- это акцентный цвет
   // secondary = , //- это акцент с прозрачностью 0.5
    background = bgMainDarkTheme,    //- это основной фон
    onBackground = txtMainWhite,   //- это самый яркий текст, белый/чёрный
    surface =  bgSecDarkTheme,  //- это дополнительный фон (белый/серо-синий посветлее). На нём уже все элементы
    onSurface = txtMainGrey,    //- это серый текст

)

private val LightColorScheme = lightColorScheme(
    primary = accentOrange,//- это акцентный цвет
   // secondary = , //- это акцент с прозрачностью 0.5
    background = bgMainLightTheme,    //- это основной фон
    onBackground = txtMainBlack,   //- это самый яркий текст, белый/чёрный
    surface =  bgSecLightTheme,  //- это дополнительный фон (белый/серо-синий посветлее). На нём уже все элементы
    onSurface = txtMainGrey,    //- это серый текст
)

@Composable
fun MyApplicationTheme(
    accentColor: Color = mainAccent,  // ← просто принимаем цвет
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    content: @Composable () -> Unit
) {
    val darkTheme = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }
    val colorScheme = if (darkTheme) {
        darkColorScheme(
            primary = accentColor,
            secondary = accentColor.copy(alpha = 0.5f),
            background = bgMainDarkTheme,
            surface = bgSecDarkTheme,
            onBackground = txtMainWhite,
            onSurface = txtMainGrey
        )
    } else {
        lightColorScheme(
            primary = accentColor,
            secondary = accentColor.copy(alpha = 0.5f),
            background = bgMainLightTheme,
            surface = bgSecLightTheme,
            onBackground = txtMainBlack,
            onSurface = txtMainGrey
        )
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(),
        content = content
    )
}