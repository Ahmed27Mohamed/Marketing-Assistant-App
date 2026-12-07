@Composable
fun StoreServices(viewModel: CreateAdViewModel) {
    val navigator = LocalNavigator.currentOrThrow
    val languageState = LocalAppLanguage.current.value
    StoreServicesSection(
        onClickWebWord = {
            navigator.push(CreateStoreServices(viewModel))
            viewModel.updateNameAds(Strings.get("create_wordpress", languageState))
        },
        onClickWebCode = {
            navigator.push(CreateStoreServices(viewModel))
            viewModel.updateNameAds(Strings.get("create_web", languageState))
        },
        onClickSEO = {
            navigator.push(CreateStoreServices(viewModel))
            viewModel.updateNameAds(Strings.get("seo", languageState))
        },
        onClickBackLink = {
            navigator.push(CreateStoreServices(viewModel))
            viewModel.updateNameAds(Strings.get("back_link", languageState))
        },
        onClickVisitWeb = {
            navigator.push(CreateStoreServices(viewModel))
            viewModel.updateNameAds(Strings.get("visit_web", languageState))
        },
        onClickDevelopApp = {
            navigator.push(CreateStoreServices(viewModel))
            viewModel.updateNameAds(Strings.get("create_app", languageState))
        },
        onClickGestBoost = {
            navigator.push(CreateStoreServices(viewModel))
            viewModel.updateNameAds(Strings.get("gestBoost", languageState))
        }
    )
}

@Composable
fun StoreServicesSection(
    onClickWebWord: () -> Unit,
    onClickWebCode: () -> Unit,
    onClickSEO: () -> Unit,
    onClickBackLink: () -> Unit,
    onClickVisitWeb: () -> Unit,
    onClickDevelopApp: () -> Unit,
    onClickGestBoost: () -> Unit,
) {
    val languageState = LocalAppLanguage.current

    var create_wordpress by remember { mutableStateOf("") }
    var create_web by remember { mutableStateOf("") }
    var create_app by remember { mutableStateOf("") }
    var seo by remember { mutableStateOf("") }
    var back_link by remember { mutableStateOf("") }
    var visit_web by remember { mutableStateOf("") }
    var gestBoost by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        val db = Firebase.database.reference().child("pause_platform").child("store_Ads")
        db.valueEvents.collect { snapshot ->
            if (snapshot.child("webWordPress").exists) {
                create_wordpress = snapshot.child("webWordPress").value as? String ?: ""
            }
            if (snapshot.child("webSite").exists) {
                create_web = snapshot.child("webSite").value as? String ?: ""
            }
            if (snapshot.child("Application").exists) {
                create_app = snapshot.child("Application").value as? String ?: ""
            }
            if (snapshot.child("seo").exists) {
                seo = snapshot.child("seo").value as? String ?: ""
            }
            if (snapshot.child("backLink").exists) {
                back_link = snapshot.child("backLink").value as? String ?: ""
            }
            if (snapshot.child("visitWeb").exists) {
                visit_web = snapshot.child("visitWeb").value as? String ?: ""
            }
            if (snapshot.child("gest_boost").exists) {
                gestBoost = snapshot.child("gest_boost").value as? String ?: ""
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),

    ) {
        Text(
            text = Strings.get("store_service", languageState.value),
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = mainColor,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        val scope = rememberCoroutineScope()
        val snackbarHostState = remember { SnackbarHostState() }
        Box(modifier = Modifier.fillMaxWidth()) {
            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier.align(Alignment.BottomCenter)
            )
        }
        if (create_wordpress.equals("webWordPress")) {
            StoreServiceItemPause(Strings.get("create_wordpress", languageState.value)) {
                scope.launch {
                    snackbarHostState.showSnackbar(Strings.get("Pause", languageState.value))                }
            }
        } else {
            StoreServiceItem(Strings.get("create_wordpress", languageState.value), onClickWebWord)
        }
        if (create_web.equals("webSite")) {
            StoreServiceItemPause(Strings.get("create_web", languageState.value)) {
                scope.launch {
                    snackbarHostState.showSnackbar(Strings.get("Pause", languageState.value))                }
            }
        } else {
            StoreServiceItem(Strings.get("create_web", languageState.value), onClickWebCode)
        }
        if (create_app.equals("Application")) {
            StoreServiceItemPause(Strings.get("create_app", languageState.value)) {
                scope.launch {
                    snackbarHostState.showSnackbar(Strings.get("Pause", languageState.value))                }
            }
        } else {
            StoreServiceItem(Strings.get("create_app", languageState.value), onClickDevelopApp)
        }
        if (seo.equals("seo")) {
            StoreServiceItemPause(Strings.get("seo", languageState.value)) {
                scope.launch {
                    snackbarHostState.showSnackbar(Strings.get("Pause", languageState.value))                }
            }
        } else {
            StoreServiceItem(Strings.get("seo", languageState.value), onClickSEO)
        }
        if (back_link.equals("backLink")) {
            StoreServiceItemPause(Strings.get("back_link", languageState.value)) {
                scope.launch {
                    snackbarHostState.showSnackbar(Strings.get("Pause", languageState.value))                }
            }
        } else {
            StoreServiceItem(Strings.get("back_link", languageState.value), onClickBackLink)
        }
        if (visit_web.equals("visitWeb")) {
            StoreServiceItemPause(Strings.get("visit_web", languageState.value)) {
                scope.launch {
                    snackbarHostState.showSnackbar(Strings.get("Pause", languageState.value))                }
            }
        } else {
            StoreServiceItem(Strings.get("visit_web", languageState.value), onClickVisitWeb)
        }
        if (gestBoost.equals("gest_boost")) {
            StoreServiceItemPause(Strings.get("gestBoost", languageState.value)) {
                scope.launch {
                    snackbarHostState.showSnackbar(Strings.get("Pause", languageState.value))                }
            }
        } else {
            StoreServiceItem(Strings.get("gestBoost", languageState.value), onClickGestBoost)
        }
    }
}

@Composable
fun StoreServiceItemPause(serviceName: String, onClick: () -> Unit) {
    val languageState = LocalAppLanguage.current
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(containerColor = Color.DarkGray),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = serviceName,
                fontSize = 18.sp,
                color = Color.Unspecified,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Start
            )
            Box(
                modifier = Modifier
                    .background(Color.Unspecified, RoundedCornerShape(24.dp))
                    .clickable { onClick() }
                    .padding(horizontal = 20.dp, vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = Strings.get("details", languageState.value),
                    color = Color.Unspecified,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun StoreServiceItem(serviceName: String, onClick: () -> Unit) {
    val languageState = LocalAppLanguage.current
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = serviceName,
                fontSize = 18.sp,
                color = Color.Black,
                modifier = Modifier.weight(1f),
                textAlign = TextAlign.Start
            )
            Box(
                modifier = Modifier
                    .background(mainColor, RoundedCornerShape(24.dp))
                    .clickable { onClick() }
                    .padding(horizontal = 20.dp, vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = Strings.get("details", languageState.value),
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}