

@Composable
fun InternetWrapper(content: @Composable () -> Unit) {
    var isConnected by remember { mutableStateOf(true) }
    val languageState = LocalAppLanguage.current.value

    LaunchedEffect(Unit) {
        isConnected = isOnline()
    }

    if (isConnected) {
        content()
    } else {
        Column(
            modifier = Modifier.fillMaxSize().padding(32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                painter = painterResource(Res.drawable.nointernet),
                contentDescription = null,
                tint = mainColor,
                modifier = Modifier.size(150.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = Strings.get("no_internet", languageState),
                fontSize = 20.sp,
                color = mainColor
            )
            Spacer(modifier = Modifier.height(20.dp))
            Button(
                onClick = {
                    CoroutineScope(Dispatchers.Default).launch {
                        isConnected = isOnline()
                    }
                },
                colors = ButtonDefaults.buttonColors(mainColor),
                modifier = Modifier.width(150.dp),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    text = Strings.get("re_connecion", languageState),
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}