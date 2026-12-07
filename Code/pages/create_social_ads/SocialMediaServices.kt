@Composable
fun SocialMediaServices(viewModel: CreateAdViewModel) {
    val navigator = LocalNavigator.currentOrThrow
    SocialMediaServicesUi(navigator, viewModel)
}

@Composable
fun SocialMediaServicesUi(navigator: Navigator, viewModel: CreateAdViewModel) {
    val languageState = LocalAppLanguage.current

    var google_map by remember { mutableStateOf("") }
    var facebook by remember { mutableStateOf("") }
    var instagram by remember { mutableStateOf("") }
    var snapchat by remember { mutableStateOf("") }
    var linked_in by remember { mutableStateOf("") }
    var x by remember { mutableStateOf("") }
    var youtube by remember { mutableStateOf("") }
    var telegram by remember { mutableStateOf("") }
    var twitch by remember { mutableStateOf("") }
    var discord by remember { mutableStateOf("") }
    var kick by remember { mutableStateOf("") }
    var tiktok by remember { mutableStateOf("") }
    LaunchedEffect(Unit) {
        val db = Firebase.database.reference().child("pause_platform").child("social_Ads")
        db.valueEvents.collect { snapshot ->
            if (snapshot.child("googleMap").exists) {
                google_map = snapshot.child("googleMap").value as? String ?: ""
            }
            if (snapshot.child("facebook").exists) {
                facebook = snapshot.child("facebook").value as? String ?: ""
            }
            if (snapshot.child("instgram").exists) {
                instagram = snapshot.child("instgram").value as? String ?: ""
            }
            if (snapshot.child("telegram").exists) {
                telegram = snapshot.child("telegram").value as? String ?: ""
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
            if (snapshot.child("linkedIn").exists) {
                linked_in = snapshot.child("linkedIn").value as? String ?: ""
            }
            if (snapshot.child("discord").exists) {
                discord = snapshot.child("discord").value as? String ?: ""
            }
            if (snapshot.child("twitch").exists) {
                twitch = snapshot.child("twitch").value as? String ?: ""
            }
            if (snapshot.child("kick").exists) {
                kick = snapshot.child("kick").value as? String ?: ""
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
    ) {
        Text(
            text = Strings.get("social_media_service", languageState.value),
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = mainColor,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Text(
            text = Strings.get("boost_raction", languageState.value),
            fontSize = 16.sp,
            color = Color.Gray,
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

        LazyRow(
            contentPadding = PaddingValues(5.dp),
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (facebook.equals("facebook")) {
                item {
                    SocialMediaItemPause(
                        Strings.get("facebook", languageState.value),
                        Res.drawable.facebook
                    ) {
                        scope.launch {
                            snackbarHostState.showSnackbar(Strings.get("Pause", languageState.value))                        }
                    }
                }
            } else {
                item {
                    SocialMediaItem(
                        Strings.get("facebook", languageState.value),
                        Res.drawable.facebook
                    ) {
                        navigator.push(CreateSocialMediaService(viewModel))
                        viewModel.updateNameAds(Strings.get("facebook", languageState.value))
                    }
                }
            }
            if (instagram.equals("instgram")) {
                item {
                    SocialMediaItemPause(
                        Strings.get("instagram", languageState.value),
                        Res.drawable.instgram
                    ) {
                        scope.launch {
                            snackbarHostState.showSnackbar(Strings.get("Pause", languageState.value))                        }
                    }
                }
            } else {
                item {
                    SocialMediaItem(
                        Strings.get("instagram", languageState.value),
                        Res.drawable.instgram
                    ) {
                        navigator.push(CreateSocialMediaService(viewModel))
                        viewModel.updateNameAds(Strings.get("instagram", languageState.value))
                    }
                }
            }
            if (tiktok.equals("tiktok")) {
                item { SocialMediaItemPause(Strings.get("tiktik", languageState.value), Res.drawable.tiktok) {
                    scope.launch {
                        snackbarHostState.showSnackbar(Strings.get("Pause", languageState.value))                    }
                } }
            } else {
            item {
                SocialMediaItem(Strings.get("tiktik", languageState.value), Res.drawable.tiktok) {
                    navigator.push(CreateSocialMediaService(viewModel))
                    viewModel.updateNameAds(Strings.get("tiktik", languageState.value))
                }
            }
        }
            if (youtube.equals("youtube")) {
                item { SocialMediaItemPause(Strings.get("youtube", languageState.value), Res.drawable.youtube) {
                    scope.launch {
                        snackbarHostState.showSnackbar(Strings.get("Pause", languageState.value))                    }
                } }
            } else {
                item {
                    SocialMediaItem(
                        Strings.get("youtube", languageState.value),
                        Res.drawable.youtube
                    ) {
                        navigator.push(CreateSocialMediaService(viewModel))
                        viewModel.updateNameAds(Strings.get("youtube", languageState.value))
                    }
                }
            }
            if (x.equals("x")) {
                item { SocialMediaItemPause(Strings.get("x", languageState.value), Res.drawable.x) {
                    scope.launch {
                        snackbarHostState.showSnackbar(Strings.get("Pause", languageState.value))                    }
                } }
            } else {
                item {
                    SocialMediaItem(Strings.get("x", languageState.value), Res.drawable.x) {
                        navigator.push(CreateSocialMediaService(viewModel))
                        viewModel.updateNameAds(Strings.get("x", languageState.value))
                    }
                }
            }
            if (snapchat.equals("snapChat")) {
                item { SocialMediaItemPause(Strings.get("snapchat", languageState.value), Res.drawable.snapchat) {
                    scope.launch {
                        snackbarHostState.showSnackbar(Strings.get("Pause", languageState.value))                    }
                } }
            } else {
                item {
                    SocialMediaItem(
                        Strings.get("snapchat", languageState.value),
                        Res.drawable.snapchat
                    ) {
                        navigator.push(CreateSocialMediaService(viewModel))
                        viewModel.updateNameAds(Strings.get("snapchat", languageState.value))
                    }
                }
            }
            if (linked_in.equals("linkedIn")) {
                item { SocialMediaItemPause(Strings.get("linked_in", languageState.value), Res.drawable.linkedin) {
                    scope.launch {
                        snackbarHostState.showSnackbar(Strings.get("Pause", languageState.value))                    }
                } }
            } else {
                item {
                    SocialMediaItem(
                        Strings.get("linked_in", languageState.value),
                        Res.drawable.linkedin
                    ) {
                        navigator.push(CreateSocialMediaService(viewModel))
                        viewModel.updateNameAds(Strings.get("linked_in", languageState.value))
                    }
                }
            }
            if (telegram.equals("telegram")) {
                item { SocialMediaItemPause(Strings.get("telegram", languageState.value), Res.drawable.telegram) {
                    scope.launch {
                        snackbarHostState.showSnackbar(Strings.get("Pause", languageState.value))                    }
                } }
            } else {
                item {
                    SocialMediaItem(
                        Strings.get("telegram", languageState.value),
                        Res.drawable.telegram
                    ) {
                        navigator.push(CreateSocialMediaService(viewModel))
                        viewModel.updateNameAds(Strings.get("telegram", languageState.value))
                    }
                }
            }
            if (twitch.equals("twitch")) {
                item { SocialMediaItemPause(Strings.get("twitch", languageState.value), Res.drawable.twitch) {
                    scope.launch {
                        snackbarHostState.showSnackbar(Strings.get("Pause", languageState.value))                    }
                } }
            } else {
                item {
                    SocialMediaItem(
                        Strings.get("twitch", languageState.value),
                        Res.drawable.twitch
                    ) {
                        navigator.push(CreateSocialMediaService(viewModel))
                        viewModel.updateNameAds(Strings.get("twitch", languageState.value))
                    }
                }
            }
            if (discord.equals("discord")) {
                item { SocialMediaItemPause(Strings.get("discord", languageState.value), Res.drawable.discord) {
                    scope.launch {
                        snackbarHostState.showSnackbar(Strings.get("Pause", languageState.value))                    }
                } }
            } else {
                item {
                    SocialMediaItem(
                        Strings.get("discord", languageState.value),
                        Res.drawable.discord
                    ) {
                        navigator.push(CreateSocialMediaService(viewModel))
                        viewModel.updateNameAds(Strings.get("discord", languageState.value))
                    }
                }
            }
            if (kick.equals("kick")) {
                item { SocialMediaItemPause(Strings.get("kick", languageState.value), Res.drawable.kick) {
                    scope.launch {
                        snackbarHostState.showSnackbar(Strings.get("Pause", languageState.value))                    }
                } }
            } else {
                item {
                    SocialMediaItem(Strings.get("kick", languageState.value), Res.drawable.kick) {
                        navigator.push(CreateSocialMediaService(viewModel))
                        viewModel.updateNameAds(Strings.get("kick", languageState.value))
                    }
                }
            }
            if (google_map.equals("googleMap")) {
                item { SocialMediaItemPause(Strings.get("google_map", languageState.value), Res.drawable.googlemaps) {
                    scope.launch {
                        snackbarHostState.showSnackbar(Strings.get("Pause", languageState.value))                    }
                } }
            } else {
                item {
                    SocialMediaItem(
                        Strings.get("google_map", languageState.value),
                        Res.drawable.googlemaps
                    ) {
                        navigator.push(CreateSocialMediaService(viewModel))
                        viewModel.updateNameAds(Strings.get("google_map", languageState.value))
                    }
                }
            }
        }
    }
}

@Composable
fun SocialMediaItemPause(name: String, iconRes: DrawableResource, onClickItem: ()->Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .background(color = Color.DarkGray)
            .padding(2.dp)
            .clickable { onClickItem() }
    ) {
        Box(
            modifier = Modifier
                .size(72.dp)
                .background(
                    color = Color.DarkGray,
                    shape = RoundedCornerShape(50)
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = name,
                modifier = Modifier.size(36.dp),
                tint = Color.Unspecified
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = name,
            fontSize = 16.sp,
            color = Color.Unspecified,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun SocialMediaItem(name: String, iconRes: DrawableResource, onClickItem: ()->Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(2.dp)
            .clickable { onClickItem() }
    ) {
        Box(
            modifier = Modifier
                .size(72.dp)
                .background(
                    color = Color(0xFFF5F5F5),
                    shape = RoundedCornerShape(50)
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = name,
                modifier = Modifier.size(36.dp),
                tint = Color.Unspecified
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = name,
            fontSize = 16.sp,
            color = mainColor,
            textAlign = TextAlign.Center
        )
    }
}