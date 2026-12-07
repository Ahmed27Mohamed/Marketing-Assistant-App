class HomeScreen : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        var hasPan by remember { mutableStateOf<Boolean?>(null) }
        var whatsApp by remember { mutableStateOf("") }
        LaunchedEffect(Unit) {
            val db2 = Firebase.database.reference("contact")
            db2.valueEvents.collect { snapshot ->
                whatsApp = snapshot.child("whatsApp").value?.toString() ?: ""
            }
        }
        LaunchedEffect(Unit) {
            val uid = Firebase.auth.currentUser?.uid
            if (uid != null) {
                val db = Firebase.database.reference("users").child(uid)
                db.valueEvents.collect { snapshot ->
                    val isBanned = snapshot.child("Pan").exists
                    hasPan = isBanned
                }
            }
        }
        if (hasPan == true) {
            AlertDialog(
                onDismissRequest = {},
                title = { Text("الحساب محظور") },
                text = { Text("تم حظر حسابك. يرجى التواصل مع الدعم لحل المشكلة.") },
                confirmButton = {
                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            val link = "https://wa.me/+2$whatsApp"
                            if (whatsApp.isNotBlank()) {
                                openLink(link)
                            }
                        }
                    ) {
                        Text("التواصل مع الدعم")
                    }
                }
            )
        } else {
            InternetWrapper {
                HomeContent(navigator)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, InternalVoyagerApi::class)
@Composable
fun HomeContent(navigator: Navigator) {

    val languageState = LocalAppLanguage.current
    var namePage by rememberSaveable { mutableStateOf(Strings.get("home", languageState.value)) }
    var currentTab by rememberSaveable { mutableStateOf<Screen>(HomePage()) }

    var hasUnreadNotification by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        val uid = Firebase.auth.currentUser?.uid
        if (uid != null) {
            val db = Firebase.database
                .reference("users")
                .child(uid)
                .child("notification")

            db.valueEvents.collect { snapshot ->
                var foundUnread = false
                snapshot.children.forEach { snap ->
                    if (!snap.child("read").exists) {
                        foundUnread = true
                    }
                }
                hasUnreadNotification = foundUnread
            }
        }
    }

    val screens = listOf(
        BottomTabItem(
            Strings.get("home", languageState.value),
            HomePage(),
            Res.drawable.home
        ),
        BottomTabItem(
            Strings.get("service", languageState.value),
            ServicePage(),
            Res.drawable.campaign
        ),
        BottomTabItem(
            Strings.get("add", languageState.value),
            AddPage(),
            Res.drawable.add
        ),
        BottomTabItem(
            Strings.get("wallet", languageState.value),
            WalletPage(),
            Res.drawable.wallet
        ),
        BottomTabItem(
            Strings.get("setting", languageState.value),
            SettingsPage(),
            Res.drawable.settings
        ),
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier.align(Alignment.CenterStart),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                painter = painterResource(Res.drawable.logo),
                                contentDescription = "شعار التطبيق",
                                modifier = Modifier.padding(end = 20.dp).size(40.dp),
                                tint = Color.Unspecified
                            )
                            Text(
                                text = namePage,
                                fontSize = 20.sp,
                                color = Color.White
                            )
                        }
                        IconButton(
                            onClick = {
                                navigator.push(NotificationsScreen())
                            },
                            modifier = Modifier.align(Alignment.CenterEnd)
                        ) {
                            Box {
                                Icon(
                                    painter = painterResource(Res.drawable.notifications),
                                    contentDescription = "الإشعارات",
                                    tint = Color.White
                                )
                                if (hasUnreadNotification) {
                                    Box(
                                        modifier = Modifier
                                            .size(10.dp)
                                            .align(Alignment.TopEnd)
                                            .padding(end = 2.dp, top = 2.dp)
                                            .background(Color.Red, shape = CircleShape)
                                    )
                                }
                            }
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = mainColor
                )
            )
        },
        bottomBar = {
            NavigationBar {
                screens.forEach { item ->
                    val selected = item.screen == currentTab
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            currentTab = item.screen
                            namePage = item.title
                        },
                        icon = {
                            Icon(
                                painter = painterResource(item.icon),
                                contentDescription = item.title,
                                tint = if (selected) MaterialTheme.colorScheme.primary else Color.Gray
                            )
                        },
                        label = {
                            Text(
                                item.title,
                                color = if (selected) MaterialTheme.colorScheme.primary else Color.Gray
                            )
                        }
                    )
                }
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            currentTab.Content()
        }
    }

}

data class BottomTabItem(
    val title: String,
    val screen: Screen,
    val icon: DrawableResource
)