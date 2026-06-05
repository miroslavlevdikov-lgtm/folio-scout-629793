package gbcorp.c000.folioscout.pro.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontFamily
import gbcorp.c000.folioscout.pro.R

val provider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = R.array.com_google_android_gms_fonts_certs
)

val HeadingFamily = FontFamily(Font(GoogleFont("Cormorant Garamond"), provider, weight = FontWeight.Bold))
val BodyFamily = FontFamily(Font(GoogleFont("Montserrat"), provider, weight = FontWeight.Normal))

val AppTypography = Typography(
    displayLarge   = TextStyle(fontFamily = HeadingFamily, fontWeight = FontWeight.ExtraBold,  fontSize = 36.sp, letterSpacing = (-0.5).sp),
    headlineMedium = TextStyle(fontFamily = HeadingFamily, fontWeight = FontWeight.Bold,       fontSize = 26.sp),
    titleLarge     = TextStyle(fontFamily = HeadingFamily, fontWeight = FontWeight.Bold,       fontSize = 22.sp),
    titleMedium    = TextStyle(fontFamily = HeadingFamily, fontWeight = FontWeight.SemiBold,   fontSize = 18.sp),
    bodyLarge      = TextStyle(fontFamily = BodyFamily,    fontWeight = FontWeight.Normal,     fontSize = 16.sp),
    bodyMedium     = TextStyle(fontFamily = BodyFamily,    fontWeight = FontWeight.Normal,     fontSize = 13.sp),
    labelLarge     = TextStyle(fontFamily = BodyFamily,    fontWeight = FontWeight.SemiBold,   fontSize = 13.sp, letterSpacing = 1.5.sp),
    labelSmall     = TextStyle(fontFamily = BodyFamily,    fontWeight = FontWeight.Medium,     fontSize = 10.sp, letterSpacing = 0.5.sp),
)

@Composable
fun ProductAppHJVLLTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary             = Primary,
            onPrimary           = OnPrimary,
            primaryContainer    = PrimaryContainer,
            onPrimaryContainer  = OnPrimaryContainer,
            secondary           = Secondary,
            onSecondary         = OnSecondary,
            secondaryContainer  = SecondaryContainer,
            background          = Background,
            onBackground        = OnBackground,
            surface             = Surface,
            onSurface           = OnSurface,
            surfaceVariant      = SurfaceVariant,
            onSurfaceVariant    = OnSurfaceVariant,
            outline             = Outline,
        ),
        typography = AppTypography,
        content = content
    )
}
