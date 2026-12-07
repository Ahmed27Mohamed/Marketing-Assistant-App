class CalculatorScreen : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        CalculatorContent(
            onClickBack = { navigator.pop() }
        )
    }
}

@Composable
fun CalculatorContent(onClickBack: () -> Unit) {
    val languageState = LocalAppLanguage.current.value
    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = Strings.get("title_calculate", languageState),
            onBackClick = { onClickBack() }
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8F0FF))
                .padding(horizontal = 16.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CurrencyConverterUI()
        }
    }
}

@Composable
fun CurrencyConverterUI() {
    var amount by remember { mutableStateOf("") }
    var result1 by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    var fromCurrency by rememberSaveable { mutableStateOf("USDT") }
    val toCurrency = "EGP"
    val languageState = LocalAppLanguage.current.value

    var exchangeRate by remember { mutableStateOf<Double?>(null) }

    LaunchedEffect(fromCurrency) {
        val dbRef = Firebase.database.reference().child("exchange_rates").child(fromCurrency)
        dbRef.valueEvents.collect { snapshot ->
            val value = snapshot.child("balance").value?.toString()?.toDoubleOrNull() ?: 0.0
            exchangeRate = value
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            OutlinedTextField(
                value = amount,
                onValueChange = {
                    amount = it
                    result1 = it
                },
                placeholder = { Text("0") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType =  KeyboardType.Number),
                shape = RoundedCornerShape(50),
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(8.dp))

            CurrencyDropdownSmall(
                selected = fromCurrency,
                onSelect = { fromCurrency = it }
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Image(
            painter = painterResource(Res.drawable.transfer),
            contentDescription = null,
            modifier = Modifier.size(34.dp),
            colorFilter = ColorFilter.tint(mainColor)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = if (result.isNotEmpty()) result else "",
                onValueChange = {},
                readOnly = true,
                singleLine = true,
                shape = RoundedCornerShape(50),
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(8.dp))

            OutlinedButton(
                onClick = { },
                shape = RoundedCornerShape(50),
                modifier = Modifier.height(36.dp)
            ) {
                Text(toCurrency, fontSize = 14.sp)
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                result = if (result1.isNotEmpty() && exchangeRate != null) {
                    (result1.toDouble() * exchangeRate!!).toString()
                } else ""
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = mainColor)
        ) {
            Text(text = Strings.get("calculate", languageState), color = Color.White, fontSize = 16.sp)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CurrencyDropdownSmall(
    selected: String,
    onSelect: (String) -> Unit
) {
    val currencies = listOf("USDT", "SAR", "EUR", "GBP", "AED")
    var expanded by remember { mutableStateOf(false) }

    Box {
        OutlinedButton(
            onClick = { expanded = true },
            shape = RoundedCornerShape(50),
            modifier = Modifier.height(36.dp)
        ) {
            Text(selected, fontSize = 14.sp)
            ExposedDropdownMenuDefaults.TrailingIcon(expanded)
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            currencies.forEach { currency ->
                DropdownMenuItem(
                    text = { Text(currency) },
                    onClick = {
                        onSelect(currency)
                        expanded = false
                    }
                )
            }
        }
    }
}