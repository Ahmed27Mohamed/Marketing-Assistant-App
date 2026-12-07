class HelpScreen : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        HelpScreenUi(navigator)
    }
}

@Composable
fun HelpScreenUi(navigator: Navigator) {
    val languageState = LocalAppLanguage.current
    val localizedFaqList = getLocalizedFaqList(languageState.value)
    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = Strings.get("help_FAQ", languageState.value),
            onBackClick = { navigator.pop() }
        )
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(bottom = 32.dp)
        ) {
            items(localizedFaqList) { faq ->
                HelpCardUI(
                    title = faq.question,
                    onClick = {
                        navigator.push(HelpDetailsScreen(faq.question, faq.id))
                    },
                )
            }
        }
    }
}

@Composable
fun HelpCardUI(
    title: String,
    onClick: () -> Unit
) {
    OutlinedCard(
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = mainColor
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Icon(
                painter = BackArrowIconiOS(),
                contentDescription = null,
                tint = mainColor,
                modifier = Modifier.size(30.dp)
            )
        }
    }
}

data class FAQItem(
    val id: Int,
    val question: String,
)

fun getLocalizedFaqList(lang: AppLanguage): List<FAQItem> {
    return (1..27).map { id ->
        val key = "faq_${id}_q"
        FAQItem(id = id, question = Strings.get(key, lang))
    }
}