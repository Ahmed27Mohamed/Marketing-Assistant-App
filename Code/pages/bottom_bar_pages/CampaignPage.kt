class CampaignPage : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        AdsCards(navigator)
    }
}

data class GeneralAdInfo(
    val name_platform: String = "",
    val goal_ads: String = "",
    val view: String = "0",
    val cost: Int = 0,
    val salaryClick: Int = 0,
    val cpc: String = "",
    val salary: String = "",
    val convertor: String = "",
    val status: String = "Request",
    val time: String = ""
)

@Composable
fun AdsCards(navigator: Navigator) {
    val scope = rememberCoroutineScope()
    val languageState = LocalAppLanguage.current
    var campaignList by remember { mutableStateOf<List<GeneralAdInfo>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    LaunchedEffect(Unit) {
        val uid = Firebase.auth.currentUser?.uid
        if (uid != null) {
            val db = Firebase.database
                .reference("users")
                .child(uid)
                .child("Ads")

            db.valueEvents.collect { snapshot ->
                val items = snapshot.children.mapNotNull { snap ->
                    if (snap.child("Remove").exists) {
                        return@mapNotNull null
                    }
                    val name_platform = snap.child("name_platform").value?.toString()
                    val view = snap.child("view").value?.toString()
                    val cost = snap.child("cost").value?.toString()
                    val cpc = snap.child("cpc").value?.toString()
                    val salaryClick = snap.child("salaryClick").value?.toString()
                    val salary = snap.child("salary").value?.toString()
                    val convertor = snap.child("convertor").value?.toString()
                    val time = snap.child("time_created").value?.toString()!!
                    val status = snap.child("status").value?.toString()!!

                    if (name_platform != null && view != null && convertor != null && salary != null && cost != null && cpc != null && salaryClick != null && status != null) {
                        GeneralAdInfo(
                            name_platform = name_platform,
                            view = view,
                            cost = cost.toInt(),
                            salary = salary,
                            cpc = cpc,
                            salaryClick = salaryClick.toInt(),
                            convertor = convertor,
                            status = status,
                            time = time
                        )
                    } else null
                }

                campaignList = items.reversed()
                isLoading = false
            }
        }
    }
    var pauseBoolean by remember { mutableStateOf<Boolean?>(null) }
    var showPauseDialog by remember { mutableStateOf(false) }
    var showActiveDialog by remember { mutableStateOf(false) }
    var showRemoveDialog by remember { mutableStateOf(false) }
    var selectedAdIndex by remember { mutableStateOf(-1) }
    if (isLoading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = mainColor)
        }
    } else {
        Scaffold(
            topBar = {
                TopAppBar(Strings.get("campaign", languageState.value), {navigator.pop()})
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier
                    .padding(padding)
                    .padding(horizontal = 20.dp)
                    .fillMaxSize()
            ) {
                items(campaignList.size) { index ->
                    val ad = campaignList[index]
                    when (ad.status) {
                        "Request" -> pauseBoolean = true
                        "Active" -> pauseBoolean = true
                        "Pause" -> pauseBoolean = false
                    }
                    AdsCard(
                        icon = when (ad.name_platform.trim()) {
                            Strings.get("google", AppLanguage.AR) -> Res.drawable.google
                            Strings.get("facebook", AppLanguage.AR) -> Res.drawable.facebook
                            Strings.get("instagram", AppLanguage.AR) -> Res.drawable.instgram
                            Strings.get(
                                "facebook & instagram",
                                AppLanguage.AR
                            ) -> Res.drawable.fa0in

                            Strings.get("youtube", AppLanguage.AR) -> Res.drawable.youtube
                            Strings.get("tiktik", AppLanguage.AR) -> Res.drawable.tiktok
                            Strings.get("snapchat", AppLanguage.AR) -> Res.drawable.snapchat
                            Strings.get("x", AppLanguage.AR) -> Res.drawable.x
                            Strings.get("amazon", AppLanguage.AR) -> Res.drawable.amazon
                            else -> Res.drawable.person
                        },
                        view = ad.view,
                        cost = ad.cost.toString(),
                        status = when (ad.status) {
                            "Request" -> Strings.get("Request", languageState.value)
                            "Active" -> Strings.get("Active", languageState.value)
                            "Pause" -> Strings.get("Pause", languageState.value)
                            else -> {
                                ""
                            }
                        },
                        colorStatus = when (ad.status) {
                            "Request" -> yellow
                            "Active" -> Color.Green
                            "Pause" -> yellow
                            else -> yellow
                        },
                        salary = ad.salary,
                        cpc = ad.cpc,
                        salaryClick = ad.salaryClick.toString(),
                        convertor = ad.convertor,
                        onClickEdit = {
                            selectedAdIndex = index
                            navigator.push(
                                EditAds(
                                    campaignList[index],
                                    viewModel = CreateAdViewModel(languageState.value)
                                )
                            )
                        },
                        onClickPause = {
                            selectedAdIndex = index
                            if (pauseBoolean != null) {
                                if (pauseBoolean == true) {
                                    showPauseDialog = true
                                } else {
                                    showActiveDialog = true
                                }
                            }
                        },
                        onClickRemove = {
                            selectedAdIndex = index
                            showRemoveDialog = true
                        },
                        onClickDateSalary = {
                            navigator.push(DateSalaryPage())
                        },
                        colorPause = when (ad.status) {
                            "Request" -> mainColor
                            "Active" -> mainColor
                            "Pause" -> yellow
                            else -> mainColor
                        },
                        nameIcon = when (ad.name_platform.trim()) {
                            Strings.get("google", AppLanguage.AR) -> Strings.get(
                                "google_Ads",
                                languageState.value
                            )

                            Strings.get("facebook", AppLanguage.AR) -> Strings.get(
                                "facebook_Ads",
                                languageState.value
                            )

                            Strings.get("instagram", AppLanguage.AR) -> Strings.get(
                                "instagram_Ads",
                                languageState.value
                            )

                            Strings.get(
                                "facebook & instagram",
                                AppLanguage.AR
                            ) -> Strings.get("facebook & instagram_Ads", languageState.value)

                            Strings.get("youtube", AppLanguage.AR) -> Strings.get(
                                "youtube_Ads",
                                languageState.value
                            )

                            Strings.get("tiktik", AppLanguage.AR) -> Strings.get(
                                "tiktik_Ads",
                                languageState.value
                            )

                            Strings.get("snapchat", AppLanguage.AR) -> Strings.get(
                                "snapchat_Ads",
                                languageState.value
                            )

                            Strings.get("x", AppLanguage.AR) -> Strings.get(
                                "x_Ads",
                                languageState.value
                            )

                            Strings.get("amazon", AppLanguage.AR) -> Strings.get(
                                "amazon_Ads",
                                languageState.value
                            )

                            else -> "Unknown Platform"
                        }
                    )
                }
            }
        }
        if (showRemoveDialog && selectedAdIndex >= 0) {
            val selectedAd = campaignList[selectedAdIndex]
            PlatformAlertDialog(
                title = Strings.get("remove_campaign_title", languageState.value),
                message = Strings.get("remove_campaign_message", languageState.value),
                onConfirm = {
                    val uid = Firebase.auth.currentUser?.uid
                    if (uid != null) {
                        scope.launch {
                            val db = Firebase.database
                                .reference("users")
                                .child(uid)
                                .child("Ads")
                                .child(selectedAd.time)
                            db.updateChildren(
                                mapOf(
                                    "Remove" to "yes",
                                    "status" to "remove"
                                )
                            )
                        }
                        showRemoveDialog = false
                    } else {
                        showRemoveDialog = false
                    }
                },
                onDismiss = {
                    showRemoveDialog = false
                }
            )
        }
        if (showPauseDialog && selectedAdIndex >= 0) {
            val selectedAd = campaignList[selectedAdIndex]
            PlatformAlertDialog(
                title = Strings.get("pause_campaign_title", languageState.value),
                message = Strings.get("pause_campaign_message", languageState.value),
                onConfirm = {
                    val uid = Firebase.auth.currentUser?.uid
                    if (uid != null) {
                        scope.launch {
                            val db = Firebase.database
                                .reference("users")
                                .child(uid)
                                .child("Ads")
                                .child(selectedAd.time)
                            db.updateChildren(mapOf("status" to "Pause"))
                            showPauseDialog = false
                        }
                    } else {
                        showPauseDialog = false
                    }
                },
                onDismiss = {
                    showPauseDialog = false
                }
            )
        }

        if (showActiveDialog && selectedAdIndex >= 0) {
            val selectedAd = campaignList[selectedAdIndex]
            PlatformAlertDialog(
                title = Strings.get("active_campaign_title", languageState.value),
                message = Strings.get("active_campaign_message", languageState.value),
                onConfirm = {
                    val uid = Firebase.auth.currentUser?.uid
                    if (uid != null) {
                        scope.launch {
                            val db = Firebase.database
                                .reference("users")
                                .child(uid)
                                .child("Ads")
                                .child(selectedAd.time)
                            db.updateChildren(mapOf("status" to "Request"))
                            showActiveDialog = false
                        }
                    } else {
                        showActiveDialog = false
                    }
                },
                onDismiss = {
                    showActiveDialog = false
                }
            )
        }

    }
}

@Composable
fun PlatformAlertDialog(
    title: String,
    message: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    val languageState = LocalAppLanguage.current.value
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.3f)),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .width(300.dp)
                .wrapContentHeight(),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = message,
                    fontSize = 14.sp,
                    color = Color.DarkGray
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onDismiss) {
                        Text(text = Strings.get("cancel", languageState), color = Color.Gray)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    TextButton(onClick = onConfirm) {
                        Text(text = Strings.get("yes", languageState), color = Color.Red)
                    }
                }
            }
        }
    }
}

@Composable
fun AdsCard(
    icon: DrawableResource,
    nameIcon: String,
    status: String,
    colorStatus: Color,
    view: String,
    cost: String,
    salary: String,
    cpc: String,
    salaryClick: String,
    convertor: String,
    colorPause: Color,
    onClickDateSalary: () -> Unit,
    onClickRemove: () -> Unit,
    onClickEdit: () -> Unit,
    onClickPause: () -> Unit,
) {
    val languageState = LocalAppLanguage.current.value
    Spacer(modifier = Modifier.height(20.dp))
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = mainColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(icon),
                        contentDescription = null,
                        tint = Color.Unspecified,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(nameIcon, color = Color.White, fontWeight = FontWeight.Bold)
                }

                Box(
                    modifier = Modifier
                        .background(color = colorStatus, shape = RoundedCornerShape(12.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        status,
                        color = Color.Black,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.Start
                ) {
                    Text(text = Strings.get("Salary", languageState), color = Color.Gray, fontSize = 12.sp)
                    Text(salary, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.End
                ) {
                    Text(text = Strings.get("CPC", languageState), color = Color.Gray, fontSize = 12.sp)
                    Text(cpc, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.Start
                ) {
                    Text(text = Strings.get("Views", languageState), color = Color.Gray, fontSize = 12.sp)
                    Text(view, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.End
                ) {
                    Text(text = Strings.get("Cost", languageState), color = Color.Gray, fontSize = 12.sp)
                    Text(cost, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.Start
                ) {
                    Text(text = Strings.get("Salary_Click", languageState), color = Color.Gray, fontSize = 12.sp)
                    Text(
                        salaryClick,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }

                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.End
                ) {
                    Text(text = Strings.get("Convertor", languageState), color = Color.Gray, fontSize = 12.sp)
                    Text(
                        convertor,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                TextButton(onClick = { onClickPause() }) {
                    Box(
                        modifier = Modifier
                            .size(20.dp)
                            .clip(CircleShape)
                            .background(colorPause),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painter = painterResource(Res.drawable.pause),
                            contentDescription = "pause",
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = Strings.get("pause", languageState), color = Color.White)
                }
                TextButton(onClick = { onClickEdit() }) {
                    Icon(
                        painter = painterResource(Res.drawable.edit),
                        contentDescription = "edit",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = Strings.get("edit", languageState), color = Color.White)
                }
                TextButton(onClick = { onClickRemove() }) {
                    Icon(
                        painter = painterResource(Res.drawable.delete),
                        contentDescription = "remove",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = Strings.get("remove", languageState), color = Color.White)
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                TextButton(onClick = { onClickDateSalary() }) {
                    Text(text = Strings.get("dateSalary", languageState), color = Color.White)
                }
            }
        }
    }
}