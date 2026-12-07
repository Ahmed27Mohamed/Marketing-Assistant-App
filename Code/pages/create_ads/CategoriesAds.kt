class CategoriesAds(private val viewModel: CreateAdViewModel) : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        AdTargetingScreen(navigator, viewModel)
    }
}

@Composable
fun AdTargetingScreen(navigator: Navigator, viewModel: CreateAdViewModel) {

    var showResumeDialog by remember {
        mutableStateOf(viewModel.tempCategories.value.isNotEmpty())
    }
    val language = LocalAppLanguage.current.value
    val categories = viewModel.textCategories.value

    LaunchedEffect(Unit) {
        snapshotFlow { viewModel.textCategories.value }
            .collect {
                viewModel.saveTempCategories()
            }
    }

    if (showResumeDialog) {
        AlertDialog(
            onDismissRequest = { showResumeDialog = false },
            title = { Text("استكمال الاهتمامات") },
            text = { Text("هل تريد استكمال الاختيارات السابقة أم إدخال جديدة؟") },
            confirmButton = {
                Button(onClick = {
                    showResumeDialog = false
                    viewModel.textCategories.value = viewModel.tempCategories.value
                }) {
                    Text("استكمال")
                }
            },
            dismissButton = {
                Button(onClick = {
                    viewModel.clearTempCategories()
                    showResumeDialog = false
                }) {
                    Text("جديد")
                }
            }
        )
    }

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = Strings.get("ad_targeting_title", language),
            onBackClick = { navigator.pop() }
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Icon(
                painter = painterResource(Res.drawable.groups),
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(mainColor)
                    .padding(15.dp)
            )

            Text(
                text = Strings.get("ad_targeting_title", language),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF003366),
                textAlign = TextAlign.Center
            )

            Text(
                text = Strings.get("ad_targeting_subtitle", language),
                fontSize = 14.sp,
                color = Color.Gray,
                modifier = Modifier.padding(vertical = 8.dp),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            AdTargetingCard(
                title = Strings.get("ad_targeting_title", language),
                subtitle = categories,
                icon = Res.drawable.category,
                onClick = { navigator.push(CategoriesScreen(viewModel)) }
            )

            Spacer(modifier = Modifier.height(32.dp))

            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = Strings.get("ad_targeting_notes_title", language),
                    fontWeight = FontWeight.Bold,
                    color = Color.Red,
                    fontSize = 16.sp
                )

                Text(
                    text = Strings.get("ad_targeting_note1", language),
                    color = Color.Red,
                    fontSize = 14.sp
                )

                Text(
                    text = Strings.get("ad_targeting_note2", language),
                    color = Color.Red,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun AdTargetingCard(title: String, subtitle: String, icon: DrawableResource, onClick: () -> Unit) {
    Card(
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Icon(
                painter = painterResource(icon),
                contentDescription = null,
                tint = mainColor
            )

            Column(
                modifier = Modifier.weight(1f),
            ) {
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    color = mainColor,
                    fontSize = 16.sp
                )

                Text(
                    text = subtitle,
                    color = Color(0xFFFF9900),
                    fontSize = 14.sp
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Icon(
                painter = BackArrowIconiOS(),
                contentDescription = null,
                tint = mainColor,
                modifier = Modifier.size(30.dp)
            )
        }
    }
}