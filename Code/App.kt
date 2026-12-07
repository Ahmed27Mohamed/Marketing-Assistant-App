@Composable
fun App() {
   val languageState = remember { mutableStateOf(LanguageSettings.getSavedLanguage()) }

   val layoutDirection = when (languageState.value) {
      AppLanguage.AR -> LayoutDirection.Rtl
      AppLanguage.EN -> LayoutDirection.Ltr
   }

   CompositionLocalProvider(
      LocalAppLanguage provides languageState,
      LocalLayoutDirection provides layoutDirection
   ) {
      AdsAppTheme {
         InternetWrapper {
            Navigator(LoginScreen())
         }
      }
   }
}