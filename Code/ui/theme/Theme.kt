@OptIn(ExperimentalResourceApi::class)
@Composable
fun ArabicFontFamily(): FontFamily = FontFamily(
    Font(resource = Res.font.notosansarabic)
)

@Composable
fun AppTypography(): Typography {
    val arabicFont = ArabicFontFamily()
    return Typography(
        bodyLarge = TextStyle(fontFamily = arabicFont, fontSize = 18.sp),
        bodyMedium = TextStyle(fontFamily = arabicFont, fontSize = 16.sp),
        bodySmall = TextStyle(fontFamily = arabicFont, fontSize = 14.sp)
    )
}

@Composable
fun AdsAppTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        typography = AppTypography(),
        content = content
    )
}