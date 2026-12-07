class AddPage : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val language = LocalAppLanguage.current.value
        val viewModel = remember { CreateAdViewModel(language) }
        AddPageUi(navigator, viewModel)
    }
}

@Composable
fun AddPageUi(navigator: Navigator, viewModel: CreateAdViewModel) {
    val languageState = LocalAppLanguage.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(10.dp),
    ) {
        Text(
            text = Strings.get("select_platform_ads", languageState.value),
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = mainColor,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        CardsPlatform(navigator, viewModel, languageState.value)
    }
}