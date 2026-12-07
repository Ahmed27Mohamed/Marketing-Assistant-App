class LanguageScreen : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val languageState = LocalAppLanguage.current

        LanguageContent(
            currentLang = languageState.value,
            onClickBack = { navigator.pop() },
            onLanguageSelected = { selectedLang ->
                if (languageState.value != selectedLang) {
                    languageState.value = selectedLang
                    LanguageSettings.saveLanguage(selectedLang)
                }
            }
        )
    }
}

@Composable
fun LanguageContent(
    currentLang: AppLanguage,
    onClickBack: () -> Unit,
    onLanguageSelected: (AppLanguage) -> Unit,
) {
    var selectedLanguage by rememberSaveable { mutableStateOf(currentLang) }

    Column(Modifier.fillMaxSize()) {
        TopAppBar(
            title = Strings.get("change_language", currentLang),
            onBackClick = onClickBack
        )

        Column(
            horizontalAlignment = Alignment.Start,
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            Text(
                text = Strings.get("select_language", currentLang),
                fontSize = 20.sp,
                color = mainColor
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = selectedLanguage == AppLanguage.AR,
                    onClick = { selectedLanguage = AppLanguage.AR }
                )
                Text(text = Strings.get("arabic", currentLang))
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = selectedLanguage == AppLanguage.EN,
                    onClick = { selectedLanguage = AppLanguage.EN }
                )
                Text(text = Strings.get("english", currentLang))
            }

            Spacer(modifier = Modifier.height(30.dp))

            Button(
                onClick = {
                    onLanguageSelected(selectedLanguage)
                    onClickBack()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(mainColor),
            ) {
                Text(text = Strings.get("save", currentLang), fontSize = 20.sp)
            }
        }
    }
}