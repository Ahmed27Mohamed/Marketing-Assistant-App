@Composable
fun SelectPlatformPage(viewModel: CreateAdViewModel) {
    val navigator = LocalNavigator.currentOrThrow
    val imageUrls = remember { mutableStateListOf<String>() }
    var isLoading by remember { mutableStateOf(true) }
    LaunchedEffect(Unit) {
        val uid = Firebase.auth.currentUser?.uid
        if (uid != null) {
            val db = Firebase.database.reference("image_slider")
            db.valueEvents.collect { snapshot ->
                val images = listOfNotNull(
                    snapshot.child("img1").value?.toString(),
                    snapshot.child("img2").value?.toString(),
                    snapshot.child("img3").value?.toString(),
                    snapshot.child("img4").value?.toString()
                )
                imageUrls.clear()
                imageUrls.addAll(images)
                isLoading = false
            }
        }
    }
    SelectPlatformPageUi(navigator, viewModel, imageUrls, isLoading)
}

@Composable
fun SelectPlatformPageUi(
    navigator: Navigator,
    viewModel: CreateAdViewModel,
    imageUrls: List<String>,
    isLoading: Boolean
) {
    val languageState = LocalAppLanguage.current
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (isLoading) {
            Box(
                modifier = Modifier.fillMaxWidth().height(200.dp),
                contentAlignment = Alignment.Center
            ) {
                androidx.compose.material3.CircularProgressIndicator(color = mainColor)
            }
        } else {
            AutoImageSlider(
                imageUrls = imageUrls,
                modifier = Modifier.fillMaxWidth()
            )
        }
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(10.dp),
            ) {
                Text(
                    text = Strings.get("platform_Ads", languageState.value),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = mainColor,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                CardsPlatform(navigator, viewModel, languageState.value)
            }
    }
}

@Composable
fun CardsPlatform(navigator: Navigator, viewModel: CreateAdViewModel, language: AppLanguage) {
    val selectedPlatform = viewModel.nameAds.value

    var google by remember { mutableStateOf("") }
    var facebook_instagram by remember { mutableStateOf("") }
    var facebook by remember { mutableStateOf("") }
    var instagram by remember { mutableStateOf("") }
    var snapchat by remember { mutableStateOf("") }
    var amazon by remember { mutableStateOf("") }
    var x by remember { mutableStateOf("") }
    var youtube by remember { mutableStateOf("") }
    var tiktok by remember { mutableStateOf("") }
    LaunchedEffect(Unit) {
        val db = Firebase.database.reference().child("pause_platform").child("Ads")
        db.valueEvents.collect { snapshot ->
            if (snapshot.child("google").exists) {
                google = snapshot.child("google").value as? String ?: ""
            }
            if (snapshot.child("facebook").exists) {
                facebook = snapshot.child("facebook").value as? String ?: ""
            }
            if (snapshot.child("instgram").exists) {
                instagram = snapshot.child("instgram").value as? String ?: ""
            }
            if (snapshot.child("amazon").exists) {
                amazon = snapshot.child("amazon").value as? String ?: ""
            }
            if (snapshot.child("snapChat").exists) {
                snapchat = snapshot.child("snapChat").value as? String ?: ""
            }
            if (snapshot.child("youtube").exists) {
                youtube = snapshot.child("youtube").value as? String ?: ""
            }
            if (snapshot.child("x").exists) {
                x = snapshot.child("x").value as? String ?: ""
            }
            if (snapshot.child("tiktok").exists) {
                tiktok = snapshot.child("tiktok").value as? String ?: ""
            }
            if (snapshot.child("fa0in").exists) {
                facebook_instagram = snapshot.child("fa0in").value as? String ?: ""
            }
        }
    }
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    Box(modifier = Modifier.fillMaxWidth()) {
        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }

    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(5.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (google.equals("google")) {
            item {
                PlatformCardPause(
                    Strings.get("google", language), Res.drawable.google,
                ) {
                    scope.launch {
                        snackbarHostState.showSnackbar(Strings.get("Pause", language))
                    }
                }
            }
        } else {
            item {
                PlatformCard(
                    Strings.get("google", language), Res.drawable.google,
                    isSelected = selectedPlatform == Strings.get("google", language)
                ) {
                    viewModel.updateNameAds(Strings.get("google", language))
                    navigator.push(CreateAdsScreen(viewModel))
                }
            }
        }
        if (youtube.equals("youtube")) {
            item {
                PlatformCardPause(
                    Strings.get("youtube", language), Res.drawable.youtube,
                ) {
                    scope.launch {
                        snackbarHostState.showSnackbar(Strings.get("Pause", language))                    }
                }
            }
        } else {
            item {
                PlatformCard(
                    Strings.get("youtube", language), Res.drawable.youtube,
                    isSelected = selectedPlatform == Strings.get("youtube", language)
                ) {
                    viewModel.updateNameAds(Strings.get("youtube", language))
                    navigator.push(CreateAdsScreen(viewModel))
                }
            }
        }
        if (tiktok.equals("tiktok")) {
            item {
                PlatformCardPause(
                    Strings.get("tiktik", language), Res.drawable.tiktok,
                ) {
                    scope.launch {
                        snackbarHostState.showSnackbar(Strings.get("Pause", language))                    }
                }
            }
        } else {
            item {
                PlatformCard(
                    Strings.get("tiktik", language), Res.drawable.tiktok,
                    isSelected = selectedPlatform == Strings.get("tiktik", language)
                ) {
                    viewModel.updateNameAds(Strings.get("tiktik", language))
                    navigator.push(CreateAdsScreen(viewModel))
                }
            }
        }
        if (snapchat.equals("snapChat")) {
            item {
                PlatformCardPause(
                    Strings.get("snapchat", language), Res.drawable.snapchat,
                ) {
                    scope.launch {
                        snackbarHostState.showSnackbar(Strings.get("Pause", language))                    }
                }
            }
        } else {
            item {
                PlatformCard(
                    Strings.get("snapchat", language), Res.drawable.snapchat,
                    isSelected = selectedPlatform == Strings.get("snapchat", language)
                ) {
                    viewModel.updateNameAds(Strings.get("snapchat", language))
                    navigator.push(CreateAdsScreen(viewModel))
                }
            }
        }
        if (instagram.equals("instgram")) {
            item {
                PlatformCardPause(
                    Strings.get("instagram", language), Res.drawable.instgram,
                ) {
                    scope.launch {
                        snackbarHostState.showSnackbar(Strings.get("Pause", language))                    }
                }
            }
        } else {
            item {
                PlatformCard(
                    Strings.get("instagram", language), Res.drawable.instgram,
                    isSelected = selectedPlatform == Strings.get("instagram", language)
                ) {
                    viewModel.updateNameAds(Strings.get("instagram", language))
                    navigator.push(CreateAdsScreen(viewModel))
                }
            }
        }
        if (facebook.equals("facebook")) {
            item {
                PlatformCardPause(
                    Strings.get("facebook", language), Res.drawable.facebook,
                ) {
                    scope.launch {
                        snackbarHostState.showSnackbar(Strings.get("Pause", language))                    }
                }
            }
        } else {
            item {
                PlatformCard(
                    Strings.get("facebook", language), Res.drawable.facebook,
                    isSelected = selectedPlatform == Strings.get("facebook", language)
                ) {
                    viewModel.updateNameAds(Strings.get("facebook", language))
                    navigator.push(CreateAdsScreen(viewModel))
                }
            }
        }
        if (facebook_instagram.equals("fa0in")) {
            item {
                PlatformCardPause(
                    Strings.get("facebook & instagram", language), Res.drawable.fa0in,
                ) {
                    scope.launch {
                        snackbarHostState.showSnackbar(Strings.get("Pause", language))                    }
                }
            }
        } else {
            item {
                PlatformCard(
                    Strings.get("facebook & instagram", language), Res.drawable.fa0in,
                    isSelected = selectedPlatform == Strings.get("facebook & instagram", language)
                ) {
                    viewModel.updateNameAds(Strings.get("facebook & instagram", language))
                    navigator.push(CreateAdsScreen(viewModel))
                }
            }
        }
        if (x.equals("x")) {
            item {
                PlatformCardPause(
                    Strings.get("x", language), Res.drawable.x,
                ) {
                    scope.launch {
                        snackbarHostState.showSnackbar(Strings.get("Pause", language))                    }
                }
            }
        } else {
            item {
                PlatformCard(
                    Strings.get("x", language), Res.drawable.x,
                    isSelected = selectedPlatform == Strings.get("x", language)
                ) {
                    viewModel.updateNameAds(Strings.get("x", language))
                    navigator.push(CreateAdsScreen(viewModel))
                }
            }
        }
        if (amazon.equals("amazon")) {
            item {
                PlatformCardPause(
                    Strings.get("amazon", language), Res.drawable.amazon,
                ) {
                    scope.launch {
                        snackbarHostState.showSnackbar(Strings.get("Pause", language))                    }
                }
            }
        } else {
            item {
                PlatformCard(
                    Strings.get("amazon", language), Res.drawable.amazon,
                    isSelected = selectedPlatform == Strings.get("amazon", language)
                ) {
                    viewModel.updateNameAds(Strings.get("amazon", language))
                    navigator.push(CreateAdsScreen(viewModel))
                }
            }
        }
    }
}

@Composable
fun PlatformCardPause(
    name: String,
    iconRes: DrawableResource,
    modifier: Modifier = Modifier,
    onClickCard: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.DarkGray),
        modifier = modifier.height(130.dp).width(100.dp).padding(horizontal = 2.dp)
            .clickable { onClickCard() }
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = name,
                modifier = Modifier.size(60.dp),
                tint = Color.Unspecified
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = name,
                fontSize = 18.sp,
                color = Color.Unspecified
            )
        }
    }
}

@Composable
fun PlatformCard(
    name: String,
    iconRes: DrawableResource,
    isSelected: Boolean = false,
    modifier: Modifier = Modifier,
    onClickCard: () -> Unit
) {
    val backgroundColor = if (isSelected) mainColor else Color.White

    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        modifier = modifier.height(130.dp).width(100.dp).padding(horizontal = 2.dp)
            .clickable { onClickCard() }
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = name,
                modifier = Modifier.size(60.dp),
                tint = Color.Unspecified
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = name,
                fontSize = 18.sp,
                color = if (isSelected) Color.White else mainColor
            )
        }
    }
}