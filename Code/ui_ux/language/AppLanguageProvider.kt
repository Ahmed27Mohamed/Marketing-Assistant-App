val LocalAppLanguage = staticCompositionLocalOf { mutableStateOf(AppLanguage.AR) }

@Composable
fun AppLanguageProvider(
    languageState: MutableState<AppLanguage>,
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalAppLanguage provides languageState,
        LocalLayoutDirection provides when (languageState.value) {
            AppLanguage.AR -> LayoutDirection.Rtl
            AppLanguage.EN -> LayoutDirection.Ltr
        }
    ) {
        content()
    }
}