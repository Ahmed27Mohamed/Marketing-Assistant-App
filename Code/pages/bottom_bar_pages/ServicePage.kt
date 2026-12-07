class ServicePage : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        AdsPage(
            onPlatformAdsClick = { navigator.push(CampaignPage()) },
            onSocialAdsClick = { navigator.push(DetailsSocialMedia()) },
            onStoreAdsClick = { navigator.push(DetailsStoreServices()) }
        )
    }
}

@Composable
fun AdsPage(
    onPlatformAdsClick: () -> Unit,
    onSocialAdsClick: () -> Unit,
    onStoreAdsClick: () -> Unit
) {
    val languageState = LocalAppLanguage.current.value
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            verticalArrangement = Arrangement.spacedBy(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AdsCard(
                text = Strings.get("platformAds", languageState),
                icon = Res.drawable.platformads,
                onClick = onPlatformAdsClick,
                modifier = Modifier.fillMaxWidth()
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(32.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                AdsCard(
                    text = Strings.get("socialAds", languageState),
                    icon = Res.drawable.socialads,
                    onClick = onSocialAdsClick,
                    modifier = Modifier.weight(1f)
                )
                AdsCard(
                    text = Strings.get("storeAds", languageState),
                    icon = Res.drawable.storeads,
                    onClick = onStoreAdsClick,
                    modifier = Modifier.weight(1f)
                )
            }
    }
}

@Composable
fun AdsCard(
    text: String,
    icon: DrawableResource,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .height(120.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(icon),
                contentDescription = null,
                modifier = Modifier.size(60.dp),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text, textAlign = TextAlign.Center, fontSize = 14.sp)
        }
    }
}