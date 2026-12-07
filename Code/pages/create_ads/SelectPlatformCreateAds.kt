class SelectPlatformCreateAds(private val viewModel: CreateAdViewModel) : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        SelectPlatformUi(navigator, viewModel)
    }
}

@Composable
fun SelectPlatformUi(navigator: Navigator, viewModel: CreateAdViewModel) {
    val lang = LocalAppLanguage.current
    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = Strings.get("select_paltform", lang.value),
            onBackClick = { navigator.pop() }
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
        ) {
            Text(
                text = Strings.get("select_paltform", lang.value),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = mainColor,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            CardsPlatformUi(navigator, viewModel, lang.value)
        }
    }
}

@Composable
fun CardsPlatformUi(navigator: Navigator, viewModel: CreateAdViewModel, lang: AppLanguage) {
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
            if (snapshot.child("instagram").exists) {
                instagram = snapshot.child("instagram").value as? String ?: ""
            }
            if (snapshot.child("amazon").exists) {
                amazon = snapshot.child("amazon").value as? String ?: ""
            }
            if (snapshot.child("snapchat").exists) {
                snapchat = snapshot.child("snapchat").value as? String ?: ""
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
            if (snapshot.child("facebook_instagram").exists) {
                facebook_instagram = snapshot.child("facebook_instagram").value as? String ?: ""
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

    Row(
        modifier = Modifier.fillMaxWidth().padding(10.dp),
        horizontalArrangement = Arrangement.spacedBy(20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (instagram.equals("instagram")) {
            PlatformCardPause(
                Strings.get("instagram", lang), Res.drawable.instgram,
                Modifier.weight(1f)
            ) {
                scope.launch {
                    snackbarHostState.showSnackbar(Strings.get("Pause", lang))
                }
            }
        } else {
            PlatformCard(
                Strings.get("instagram", lang),
                Res.drawable.instgram,
                isSelected = selectedPlatform == Strings.get("instagram", lang),
                Modifier.weight(1f)
            ) {
                viewModel.updateNameAds(Strings.get("instagram", lang))
                navigator.pop()
            }
        }
        if (facebook.equals("facebook")) {
            PlatformCardPause(
                Strings.get("facebook", lang), Res.drawable.facebook,
                Modifier.weight(1f)
            ) {
                scope.launch {
                    snackbarHostState.showSnackbar(Strings.get("Pause", lang))
                }
            }
        } else {
            PlatformCard(
                Strings.get("facebook", lang),
                Res.drawable.facebook,
                isSelected = selectedPlatform == Strings.get("facebook", lang),
                Modifier.weight(1f)
            ) {
                viewModel.updateNameAds(Strings.get("facebook", lang))
                navigator.pop()
            }
        }
    }
    Row(
        modifier = Modifier.fillMaxWidth().padding(10.dp),
        horizontalArrangement = Arrangement.spacedBy(20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (tiktok.equals("tiktik")) {
            PlatformCardPause(
                Strings.get("tiktik", lang), Res.drawable.tiktok,
                Modifier.weight(1f)
            ) {
                scope.launch {
                    snackbarHostState.showSnackbar(Strings.get("Pause", lang))
                }
            }
        } else {
            PlatformCard(
                Strings.get("tiktik", lang),
                Res.drawable.tiktok,
                isSelected = selectedPlatform == Strings.get("tiktik", lang),
                Modifier.weight(1f)
            ) {
                viewModel.updateNameAds(Strings.get("tiktik", lang))
                navigator.pop()
            }
        }
        if (facebook_instagram.equals("facebook & instagram")) {
            PlatformCardPause(
                Strings.get("facebook & instagram", lang), Res.drawable.fa0in,
                Modifier.weight(1f)
            ) {
                scope.launch {
                    snackbarHostState.showSnackbar(Strings.get("Pause", lang))
                }
            }
        } else {
            PlatformCard(
                Strings.get("facebook & instagram", lang),
                Res.drawable.fa0in,
                isSelected = selectedPlatform == Strings.get("facebook & instagram", lang),
                Modifier.weight(1f)
            ) {
                viewModel.updateNameAds(Strings.get("facebook & instagram", lang))
                navigator.pop()
            }
        }
    }
    Row(
        modifier = Modifier.fillMaxWidth().padding(10.dp),
        horizontalArrangement = Arrangement.spacedBy(20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (youtube.equals("youtube")) {
            PlatformCardPause(
                Strings.get("youtube", lang), Res.drawable.youtube,
                Modifier.weight(1f)
            ) {
                scope.launch {
                    snackbarHostState.showSnackbar(Strings.get("Pause", lang))
                }
            }
        } else {
            PlatformCard(
                Strings.get("youtube", lang),
                Res.drawable.youtube,
                isSelected = selectedPlatform == Strings.get("youtube", lang),
                Modifier.weight(1f)
            ) {
                viewModel.updateNameAds(Strings.get("youtube", lang))
                navigator.pop()
            }
        }
        if (google.equals("google")) {
            PlatformCardPause(
                Strings.get("google", lang), Res.drawable.google,
                Modifier.weight(1f)
            ) {
                scope.launch {
                    snackbarHostState.showSnackbar(Strings.get("Pause", lang))
                }
            }
        } else {
        PlatformCard(
            Strings.get("google", lang),
            Res.drawable.google,
            isSelected = selectedPlatform == Strings.get("google", lang),
            Modifier.weight(1f)
        ) {
            viewModel.updateNameAds(Strings.get("google", lang))
            navigator.pop()
        }
    }
}
    Row(
        modifier = Modifier.fillMaxWidth().padding(10.dp),
        horizontalArrangement = Arrangement.spacedBy(20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (snapchat.equals("snapchat")) {
            PlatformCardPause(
                Strings.get("snapchat", lang), Res.drawable.snapchat,
                Modifier.weight(1f)
            ) {
                scope.launch {
                    snackbarHostState.showSnackbar(Strings.get("Pause", lang))
                }
            }
        } else {
            PlatformCard(
                Strings.get("snapchat", lang),
                Res.drawable.snapchat,
                isSelected = selectedPlatform == Strings.get("snapchat", lang),
                Modifier.weight(1f)
            ) {
                viewModel.updateNameAds(Strings.get("snapchat", lang))
                navigator.pop()
            }
        }
        if (x.equals("x")) {
            PlatformCardPause(
                Strings.get("x", lang), Res.drawable.x,
                Modifier.weight(1f)
            ) {
                scope.launch {
                    snackbarHostState.showSnackbar(Strings.get("Pause", lang))
                }
            }
        } else {
            PlatformCard(
                Strings.get("x", lang),
                Res.drawable.x,
                isSelected = selectedPlatform == Strings.get("x", lang),
                Modifier.weight(1f)
            ) {
                viewModel.updateNameAds(Strings.get("x", lang))
                navigator.pop()
            }
        }
    }
    Row(
        modifier = Modifier.fillMaxWidth().padding(10.dp),
        horizontalArrangement = Arrangement.spacedBy(20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (amazon.equals("amazon")) {
            PlatformCardPause(
                Strings.get("amazon", lang), Res.drawable.amazon,
                Modifier.weight(1f)
            ) {
                scope.launch {
                    snackbarHostState.showSnackbar(Strings.get("Pause", lang))
                }
            }
        } else {
            PlatformCard(
                Strings.get("amazon", lang),
                Res.drawable.amazon,
                isSelected = selectedPlatform == Strings.get("amazon", lang),
                Modifier.weight(1f)
            ) {
                viewModel.updateNameAds(Strings.get("amazon", lang))
                navigator.pop()
            }
        }
    }
}