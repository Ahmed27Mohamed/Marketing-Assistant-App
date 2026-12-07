class HomePage : Screen {
    @Composable
    override fun Content() {
        InternetWrapper {
            HomePageContent()
        }
    }
}

@Composable
fun HomePageContent() {
    val language = LocalAppLanguage.current.value
    val scroll = rememberScrollState()
    Column(modifier = Modifier.fillMaxSize().verticalScroll(scroll)) {
        SelectPlatformPage(CreateAdViewModel(language))
        SocialMediaServices(CreateAdViewModel(language))
        StoreServices(CreateAdViewModel(language))
        HelpPage()
    }
}