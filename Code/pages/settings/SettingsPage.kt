class SettingsPage : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val languageState = LocalAppLanguage.current.value
        val userName = rememberSaveable { mutableStateOf("User Name") }
        var isLoading by remember { mutableStateOf(true) }

        LaunchedEffect(Unit) {
            val uid = Firebase.auth.currentUser?.uid
            if (uid != null) {
                val db = Firebase.database.reference().child("users").child(uid)

                db.valueEvents.collect { snapshot ->
                    val firstName = snapshot.child("first_name").value as? String ?: ""
                    val lastName = snapshot.child("last_name").value as? String ?: ""
                    userName.value = "$firstName $lastName"
                    isLoading = false
                }
            }
        }

        ProfileSettingsScreen(
            isLoading = isLoading,
            onClickEditProfile = { navigator.push(ProfileEditScreen()) },
            onClickPlans = {  navigator.push(PlanAds(CreateAdViewModel(languageState))) },
            onClickHelp = { navigator.push(HelpScreen()) },
            onClickSupport = { navigator.push(SupportPage()) },
            onClickLanguage = { navigator.push(LanguageScreen()) },
            onClickAddSubEmail = { navigator.push(AddSubEmailScreen()) },
            onClickPrivacy = { openLink("https://bolo.marketing/privacy-policy/") },
            onClickLogout = { navigator.replaceAll(LoginScreen()) },
            userName = userName.value
        )
    }
}

@Composable
fun ProfileSettingsScreen(
    isLoading: Boolean,
    onClickEditProfile: () -> Unit,
    onClickPlans: () -> Unit,
    onClickHelp: () -> Unit,
    onClickSupport: () -> Unit,
    onClickLanguage: () -> Unit,
    onClickAddSubEmail: () -> Unit,
    onClickPrivacy: () -> Unit,
    onClickLogout: () -> Unit,
    userName: String,
) {
    val languageState = LocalAppLanguage.current.value
    val scroll = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scroll)
            .background(Color.White)
            .padding(horizontal = 16.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            painter = painterResource(Res.drawable.person),
            contentDescription = "User Avatar",
            tint = Color.White,
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(mainColor)
                .padding(16.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        if (isLoading) {
            androidx.compose.material3.CircularProgressIndicator(
                color = mainColor,
                modifier = Modifier.size(20.dp)
            )
        } else {
            Text(text = userName, color = mainColor, fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(24.dp))

        SettingsItem(title = Strings.get("edit_your_profile", languageState), Res.drawable.edit) { onClickEditProfile() }
        SettingsItem(title = Strings.get("add_sub_email", languageState), Res.drawable.mail) { onClickAddSubEmail() }
        SettingsItem(title = Strings.get("plan_Ads", languageState), Res.drawable.campaign) { onClickPlans() }
        SettingsItem(title = Strings.get("help_FAQ", languageState), Res.drawable.help) { onClickHelp() }
        SettingsItem(title = Strings.get("support", languageState), Res.drawable.help2) { onClickSupport() }
        SettingsItem(title = Strings.get("change_language", languageState), Res.drawable.language) { onClickLanguage() }
        SettingsItem(title = Strings.get("privacy", languageState), Res.drawable.privacy) { onClickPrivacy() }

        Card(
            onClick = {
                CoroutineScope(Dispatchers.Main).launch {
                    Firebase.auth.signOut()
                    onClickLogout()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F2FA))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(Res.drawable.logout),
                        contentDescription = "تسجيل الخروج",
                        tint = Color.Red
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = Strings.get("logout", languageState), fontSize = 16.sp, color = Color.Red)
                }
            }
        }

    }
}

@Composable
fun SettingsItem(title: String, icon: DrawableResource, onClick: () -> Unit) {
    Card(
        onClick = { onClick() },
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F2FA))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(icon),
                    contentDescription = title,
                    tint = mainColor
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = title, fontSize = 16.sp, color = mainColor)
            }
            Icon(
                painter = BackArrowIconiOS(),
                modifier = Modifier.size(30.dp),
                contentDescription = "Arrow",
                tint = mainColor
            )
        }
    }
}