class WalletPage : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow

        val balance = rememberSaveable { mutableStateOf(0) }
        var isLoading by remember { mutableStateOf(true) }

        LaunchedEffect(Unit) {
            val uid = Firebase.auth.currentUser?.uid
            if (uid != null) {
                val db = Firebase.database.reference().child("users").child(uid).child("wallet")
                db.valueEvents.collect { snapshot ->
                    val balance1 = (snapshot.child("balance").value as? Number)?.toInt() ?: 0
                    balance.value = balance1
                    isLoading = false
                }
            }
        }

        WalletScreen(
            isLoading = isLoading,
            onClickDepost = { navigator.push(DepostScreen()) },
            onClickRepeat = { navigator.push(RefundPage()) },
            onClickCalculator = { navigator.push(CalculatorScreen()) },
            onClickAccount = { navigator.push(BalanceAccountWalletPage()) },
            balance = balance.value
        )
    }
}

@Composable
fun WalletScreen(
    isLoading: Boolean,
    onClickDepost: () -> Unit,
    onClickRepeat: () -> Unit,
    onClickCalculator: () -> Unit,
    onClickAccount: () -> Unit,
    balance: Int
) {
    var isComplaintScreen by remember { mutableStateOf(false) }
    var isLoading1 by remember { mutableStateOf(false) }
    val isError = remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val languageState = LocalAppLanguage.current.value
    if (isComplaintScreen) {
        ComplaintsScreen(
            onSend = { title, message ->
                if (title.trim().isNotEmpty() && message.trim().isNotEmpty()) {
                    isError.value = false
                    isLoading1 = true

                    val uid = Firebase.auth.currentUser?.uid
                    if (uid != null) {
                        val complaintRef = Firebase.database.reference("users").child(uid)
                        val now = getCurrentDateTime()
                        val complaintData = mapOf(
                            "title" to title,
                            "message" to message,
                            "time" to now
                        )

                        scope.launch {
                            try {
                                complaintRef.child("Complaints_And_Suggestions").child(now)
                                    .setValue(complaintData)
                                isLoading1 = false
                                isComplaintScreen = false
                            } catch (e: Exception) {
                                isLoading1 = false
                            }
                        }
                    } else {
                        isLoading1 = false
                    }
                } else {
                    isError.value = true
                }
            },
            onBack = {
                isComplaintScreen = false
            },
            isError = isError
        )
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8F2FA))
                .padding(16.dp)
        ) {
            Card(
                onClick = {},
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = mainColor),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = Strings.get("wallet_balance", languageState),
                        color = Color.White,
                        fontSize = 18.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    if (isLoading) {
                        androidx.compose.material3.CircularProgressIndicator(
                            color = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    } else {
                        Text(
                            text = "$balance ${Strings.get("currency", languageState)}",
                            color = Color.White,
                            fontSize = 24.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround,
            ) {
                ActionButton(
                    icon = Res.drawable.calculate,
                    label = Strings.get("calculator", languageState),
                ) { onClickCalculator() }

                ActionButton(
                    icon = Res.drawable.add,
                    label = Strings.get("deposit", languageState),
                ) { onClickDepost() }

                ActionButton(
                    icon = Res.drawable.refresh,
                    label = Strings.get("refund", languageState),
                ) { onClickRepeat() }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = onClickAccount,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = mainColor),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    Strings.get("account_statement", languageState),
                    color = Color.White,
                    fontSize = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = { isComplaintScreen = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = mainColor),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    Strings.get("wallet_support", languageState),
                    color = Color.White,
                    fontSize = 16.sp
                )
            }

        }
    }
}

@Composable
fun ActionButton(icon: DrawableResource, label: String, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(8.dp)
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = label,
            modifier = Modifier
                .size(75.dp)
                .padding(8.dp),
            tint = mainColor
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(label, fontSize = 16.sp, color = mainColor, minLines = 2, maxLines = 2, textAlign = TextAlign.Center)
    }
}

@Composable
fun ComplaintsScreen(
    onSend: (String, String) -> Unit,
    onBack: () -> Unit,
    isError: MutableState<Boolean>
) {
    var subject by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    val languageState = LocalAppLanguage.current
    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = Strings.get("shakawy_call", languageState.value),
            onBackClick = { onBack() }
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            OutlinedTextField(
                value = subject,
                onValueChange = { subject = it },
                label = { Text(Strings.get("subject", languageState.value)) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = message,
                onValueChange = { message = it },
                label = { Text(Strings.get("message", languageState.value)) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
            )

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = {
                    onSend(subject, message)
                },
                colors = ButtonDefaults.buttonColors(mainColor),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    Strings.get("send", languageState.value),
                    fontSize = 20.sp,
                    color = Color.White
                )
            }

            Spacer(Modifier.height(24.dp))

            TemporaryErrorMessage(isError)
        }
    }
}

@Composable
fun TemporaryErrorMessage(isError: MutableState<Boolean>) {
    val languageState = LocalAppLanguage.current.value
    if (isError.value) {
        Text(
            text = Strings.get("error_msg", languageState),
            fontSize = 18.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(),
            color = Color.Red
        )
        LaunchedEffect(isError.value) {
            delay(2000)
            isError.value = false
        }
    }
}