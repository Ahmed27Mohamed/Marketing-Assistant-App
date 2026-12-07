data class DepostItem(
    val amount: Double,
    val status: String,
    val imageUrl: String,
    val time: String
)

class BalanceAccountWalletPage : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        BalanceAccountWalletContent(navigator)
    }
}

@Composable
fun BalanceAccountWalletContent(navigator: Navigator) {
    var depostList by remember { mutableStateOf<List<DepostItem>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    val languageState = LocalAppLanguage.current.value

    LaunchedEffect(Unit) {
        val uid = Firebase.auth.currentUser?.uid
        if (uid != null) {
            val db = Firebase.database
                .reference("users")
                .child(uid)
                .child("wallet")
                .child("depost")

            db.valueEvents.collect { snapshot ->
                val items = snapshot.children.mapNotNull { snap ->
                    val amount = snap.child("depost_amount").value?.toString()?.toDoubleOrNull()
                    val status = snap.child("status").value?.toString()
                    val image = snap.child("image").value?.toString()
                    val time = snap.child("time").value?.toString()

                    if (amount != null && image != null && status != null && time != null) {
                        DepostItem(amount, status, image, time)
                    } else null
                }

                depostList = items.reversed()
                isLoading = false
            }
        }
    }

    Column(Modifier.fillMaxSize()) {
        TopAppBar(
            title = Strings.get("wallet_title", languageState),
            onBackClick = { navigator.pop() }
        )
        if (isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                androidx.compose.material3.CircularProgressIndicator(
                    color = mainColor
                )
            }
        } else {
            Column(Modifier.fillMaxSize().padding(20.dp)) {
                val total = depostList.sumOf { it.amount }

                Text(
                    text = "${Strings.get("total", languageState)}: $total ${Strings.get("currency", languageState)}",
                    fontSize = 30.sp,
                    textAlign = TextAlign.Center,
                    color = mainColor,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(16.dp))

                LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = 32.dp)) {
                    items(depostList) { item ->
                        DepostCard(item, languageState)
                        Spacer(modifier = Modifier.height(20.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun DepostCard(item: DepostItem, lang: AppLanguage) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = mainColor)
    ) {
        Column(
            Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                "${Strings.get("time", lang)}: ${item.time}",
                fontSize = 16.sp,
                color = Color.White,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            Text(
                "${Strings.get("amount", lang)}: ${item.amount} ${Strings.get("currency", lang)}",
                fontSize = 16.sp,
                color = Color.White,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            Text(
                "${Strings.get("status", lang)}: ${item.status}",
                fontSize = 16.sp,
                color = Color.White,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            Base64Image(
                base64String = item.imageUrl,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .padding(5.dp)
            )
        }
    }
}

@OptIn(ExperimentalEncodingApi::class)
@Composable
fun Base64Image(
    base64String: String,
    modifier: Modifier = Modifier,
    contentDescription: String = "صورة Base64"
) {
    val imageBytes = remember(base64String) {
        try {
            val pureBase64 = if (base64String.startsWith("data:")) {
                base64String.substringAfter(",")
            } else {
                base64String
            }
            Base64.decode(pureBase64)
        } catch (e: Exception) {
            null
        }
    }
    val painter = rememberImagePainter(
        request = ImageRequest(data = imageBytes!!)
    )
        Image(
            painter = painter,
            contentDescription = contentDescription,
            modifier = modifier,
            contentScale = ContentScale.FillWidth
        )
}