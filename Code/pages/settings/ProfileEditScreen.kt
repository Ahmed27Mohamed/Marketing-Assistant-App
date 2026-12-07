class ProfileEditScreen : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        ProfileEditContent(navigator)
    }
}

@Composable
fun ProfileEditContent(navController: Navigator) {
    val firstName = rememberSaveable { mutableStateOf("") }
    val lastName = rememberSaveable { mutableStateOf("") }
    val password = rememberSaveable { mutableStateOf("") }
    val phone = rememberSaveable { mutableStateOf("") }
    val countryCode = remember { mutableStateOf("") }
    val email = rememberSaveable { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(true) }
    val lang = LocalAppLanguage.current.value

    LaunchedEffect(Unit) {
        val uid = Firebase.auth.currentUser?.uid
        if (uid != null) {
            val db = Firebase.database.reference().child("users").child(uid)

            db.valueEvents.collect { snapshot ->
                val firstName1 = snapshot.child("first_name").value as? String ?: ""
                val lastName1 = snapshot.child("last_name").value as? String ?: ""
                val email1 = snapshot.child("email").value as? String ?: ""
                val password1 = snapshot.child("password").value as? String ?: ""
                val phone1 = snapshot.child("phone_number").value as? String ?: ""
                val codePhoneNumber1 = snapshot.child("code_phone_number").value as? String ?: ""
                firstName.value = firstName1
                lastName.value = lastName1
                email.value = email1
                phone.value = phone1
                password.value = password1
                countryCode.value = codePhoneNumber1
                isLoading = false
            }
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = Strings.get("profile_edit_title", lang),
            onBackClick = { navController.pop() }
        )
        if (isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                androidx.compose.material3.CircularProgressIndicator(
                    color = mainColor
                )
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                val scope = rememberCoroutineScope()

                val snackbarHostState = remember { SnackbarHostState() }
                Box(modifier = Modifier.fillMaxWidth()) {
                    SnackbarHost(
                        hostState = snackbarHostState,
                        modifier = Modifier.align(Alignment.BottomCenter)
                    )
                }

                OutlinedTextField(
                    value = firstName.value,
                    onValueChange = { firstName.value = it },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    label = { Text(Strings.get("first_name", lang), color = Color.Gray) },
                    placeholder = { Text("") },
                    leadingIcon = {
                        Icon(
                            painter = painterResource(Res.drawable.person),
                            contentDescription = "person Icon",
                            tint = mainColor
                        )
                    },
                )

                OutlinedTextField(
                    value = lastName.value,
                    onValueChange = { lastName.value = it },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    label = { Text(Strings.get("last_name", lang), color = Color.Gray) },
                    placeholder = { Text("") },
                    leadingIcon = {
                        Icon(
                            painter = painterResource(Res.drawable.person),
                            contentDescription = "person2 Icon",
                            tint = mainColor
                        )
                    },
                )

                OutlinedTextField(
                    value = email.value,
                    onValueChange = { email.value = it },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    label = { Text(Strings.get("email", lang), color = Color.Gray) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    placeholder = { Text("") },
                    leadingIcon = {
                        Icon(
                            painter = painterResource(Res.drawable.mail),
                            contentDescription = "mail Icon",
                            tint = mainColor
                        )
                    },
                )
                CountryCodeWithPhoneInput(
                    phoneValue = phone.value,
                    onPhoneChange = { phone.value = it },
                    countryCode = countryCode.value,
                    onCountryCodeChange = { countryCode.value = it },
                    isError = false,
                    hint = Strings.get("phone_number", lang),
                    textError = Strings.get("phone_error", lang),
                    image = Res.drawable.call
                )

                InformationTextFieldPassword(
                    value = password.value,
                    onValueChange = { password.value = it },
                    isError = false,
                    hint = Strings.get("password", lang),
                    textError = Strings.get("password_error", lang),
                    image = Res.drawable.lock
                )

                Button(
                    onClick = {
                        scope.launch {
                            val user = Firebase.auth.currentUser
                            if (user != null) {
                                try {
                                    val uid = user.uid
                                    val dbRef =
                                        Firebase.database.reference().child("users").child(uid)
                                    dbRef.updateChildren(
                                        mapOf(
                                            "first_name" to firstName.value,
                                            "last_name" to lastName.value,
                                            "email" to email.value,
                                            "phone_number" to phone.value,
                                            "code_phone_number" to countryCode.value,
                                        )
                                    )
                                    snackbarHostState.showSnackbar(Strings.get("save_success", lang))
                                    navController.pop()
                                } catch (e: Exception) {
                                    snackbarHostState.showSnackbar(Strings.get("save_failed", lang) + ": ${e.message}")
                                }
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(containerColor = mainColor)
                ) {
                    Text(Strings.get("save_changes", lang), color = Color.White, fontSize = 16.sp)
                }

                var showDialog by remember { mutableStateOf(false) }
                if (showDialog) {
                    AlertDialog(
                        onDismissRequest = { showDialog = false },
                        title = { Text(Strings.get("delete_account_confirm_title", lang)) },
                        text = { Text(Strings.get("delete_account_confirm_message", lang)) },
                        confirmButton = {
                            Button(onClick = {
                                showDialog = false
                                scope.launch {
                                    val user = Firebase.auth.currentUser
                                    if (user != null) {
                                        try {
                                            val credential = EmailAuthProvider.credential(
                                                email.value,
                                                password.value
                                            )

                                            user.reauthenticate(credential)

                                            user.delete()

                                            Firebase.database.reference("users").child(user.uid)
                                                .removeValue()

                                            snackbarHostState.showSnackbar(Strings.get("delete_account_success", lang))
                                            navController.replaceAll(LoginScreen())
                                        } catch (e: Exception) {
                                            snackbarHostState.showSnackbar(Strings.get("delete_account_failed", lang) + ": ${e.message}")
                                        }
                                    }
                                }
                            }) {
                                Text(Strings.get("confirm", lang))
                            }
                        },
                        dismissButton = {
                            Button(onClick = { showDialog = false }) {
                                Text(Strings.get("cancel", lang))
                            }
                        }
                    )
                }

                Button(
                    onClick = { showDialog = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF44336))
                ) {
                    Text(Strings.get("delete_account", lang), color = Color.White, fontSize = 16.sp)
                }

            }
        }
    }
}