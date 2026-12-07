class DateSalaryPage : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        dateSalaryUi(navigator)
    }
}

@Composable
fun dateSalaryUi(navigator: Navigator) {
    val languageState = LocalAppLanguage.current.value
    val scope = rememberCoroutineScope()
    val uid = Firebase.auth.currentUser?.uid
    var currentDate by remember {
        mutableStateOf(getCurrentDateTime().substring(0, 10))
    }
    var budget by remember { mutableStateOf<String?>(null) }
    var loading by remember { mutableStateOf(false) }

    fun toEuropeanDigits(input: String?): String {
        if (input.isNullOrEmpty()) return ""
        val sb = StringBuilder(input.length)
        for (ch in input) {
            when (ch) {
                in '\u0660'..'\u0669' -> {
                    val d = (ch.code - 0x0660) + '0'.code
                    sb.append(d.toChar())
                }
                in '\u06F0'..'\u06F9' -> {
                    val d = (ch.code - 0x06F0) + '0'.code
                    sb.append(d.toChar())
                }
                else -> sb.append(ch)
            }
        }
        return sb.toString()
    }

    fun loadBudgetForDate(date: String) {
        if (uid == null) return
        scope.launch {
            loading = true
            try {
                val db = Firebase.database.reference()
                    .child("users")
                    .child(uid)
                    .child("Ads")
                val targetDateNormalized = toEuropeanDigits(date).trim()
                db.valueEvents.collect { snapshot ->
                    var foundBudget: String? = null
                    outer@ for (adSnap in snapshot.children) {
                        val dateSalarySnap = adSnap.child("dateSalary")
                        for (dateSnap in dateSalarySnap.children) {
                            val dRaw = dateSnap.child("date").value as? String ?: continue
                            val dNormalized = toEuropeanDigits(dRaw).trim()
                            if (dNormalized == targetDateNormalized) {
                                // cost ممكن يكون Number أو String — نتعامل مع الحالتين
                                val costVal = dateSnap.child("cost").value
                                val costInt = when (costVal) {
                                    is Number -> costVal.toLong().toInt()
                                    is String -> costVal.toIntOrNull() ?: 0
                                    else -> 0
                                }
                                foundBudget = costInt.toString()
                                break@outer
                            }
                        }
                    }
                    budget = foundBudget
                    loading = false
                }
            } catch (e: Exception) {
                budget = null
                loading = false
            }
        }
    }

    fun changeDate(days: Int) {
        currentDate = addDaysToDate(currentDate, days)
    }

    LaunchedEffect(currentDate) {
        loadBudgetForDate(currentDate)
    }

    Column(Modifier.fillMaxSize()) {
        TopAppBar(
            title = Strings.get("dateSalary", languageState),
            onBackClick = { navigator.pop() }
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = { changeDate(-1) }) {
                    Text("<", fontSize = 45.sp)
                }

                Text(
                    text = currentDate,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                TextButton(onClick = { changeDate(1) }) {
                    Text(">", fontSize = 45.sp)
                }
            }

            Spacer(Modifier.height(20.dp))

            if (loading) {
                CircularProgressIndicator()
            } else {
                if (budget != null) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentHeight()
                            .padding(10.dp),
                        colors = CardDefaults.cardColors(containerColor = mainColor),
                        elevation = CardDefaults.cardElevation(5.dp)
                    ) {
                        Column(
                            Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = Strings.get("budget_for_day", languageState),
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Spacer(Modifier.height(10.dp))
                            Text(
                                text = "$budget ${Strings.get("currency", languageState)}",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = yellow
                            )
                        }
                    }
                } else {
                    Text(
                        text = Strings.get("no_budget", languageState),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color.Gray,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}