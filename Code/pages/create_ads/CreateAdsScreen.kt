class CreateAdsScreen(private val viewModel: CreateAdViewModel) : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        CreateAdsContent(navigator, viewModel)
    }
}

@Composable
fun CreateAdsContent(
    navigator: Navigator,
    viewModel: CreateAdViewModel
) {
    val languageState = LocalAppLanguage.current

    LaunchedEffect(Unit) {
        snapshotFlow {
            listOf(
                viewModel.nameAds.value,
                viewModel.categories.value,
                viewModel.genderANDold.value,
                viewModel.location.value,
                viewModel.timeANDsalary.value,
                viewModel.goalAds.value,
                viewModel.keywords.value
            )
        }.collect {
            viewModel.saveTempAdFull()
        }
    }

    var showResumeDialog by remember {
        mutableStateOf(viewModel.tempAdData.value.isNotEmpty())
    }

    if (showResumeDialog) {
        AlertDialog(
            onDismissRequest = { showResumeDialog = false },
            title = { Text("استكمال الإعلان") },
            text = { Text("هل تريد استكمال الإعلان السابق أم بدء إعلان جديد؟") },
            confirmButton = {
                Button(onClick = {
                    viewModel.restoreTempAd()
                    showResumeDialog = false
                }) {
                    Text("استكمال")
                }
            },
            dismissButton = {
                Button(onClick = {
                    viewModel.clearTempAd()
                    showResumeDialog = false
                }) {
                    Text("جديد")
                }
            }
        )
    }

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = Strings.get("create_ad_by_experts", languageState.value),
            onBackClick = { navigator.pop() }
        )
        Column(
            modifier = Modifier.fillMaxSize().padding(20.dp).verticalScroll(rememberScrollState())
        ) {
            Text(text = Strings.get("ad_content", languageState.value), fontSize = 20.sp)
            Spacer(Modifier.height(20.dp))
            CardsAdsCreate(
                viewModel,
                title = Strings.get("select_platform", languageState.value),
                nameAds = viewModel.nameAds.value,
                Res.drawable.earth
            ) {
                navigator.push(SelectPlatformCreateAds(viewModel))
            }
            CardsAdsCreate(
                viewModel,
                title = Strings.get("target_categories", languageState.value),
                nameAds = viewModel.categories.value,
                Res.drawable.groups
            ) {
                navigator.push(CategoriesAds(viewModel))
            }
            CardsAdsCreate(
                viewModel,
                title = Strings.get("gender_and_age", languageState.value),
                nameAds = viewModel.genderANDold.value,
                Res.drawable.groups
            ) {
                navigator.push(GenderAndOld(viewModel))
            }
            CardsAdsCreate(
                viewModel,
                title = Strings.get("select_location", languageState.value),
                nameAds = viewModel.location.value,
                Res.drawable.location
            ) {
                navigator.push(LocationAds(viewModel))
            }
            CardsAdsCreate(
                viewModel,
                title = Strings.get("duration_and_budget", languageState.value),
                nameAds = viewModel.timeANDsalary.value,
                Res.drawable.schedule
            ) {
                navigator.push(TimeAndSalary(viewModel))
            }
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = viewModel.keywords.value,
                onValueChange = { viewModel.keywords.value = it },
                label = { Text(Strings.get("search_hint", languageState.value), fontSize = 16.sp) }
            )
            Spacer(modifier = Modifier.height(10.dp))
            CardsAdsCreate(
                viewModel,
                title = Strings.get("ad_goal", languageState.value),
                nameAds = viewModel.goalAds.value,
                Res.drawable.flag
            ) {
                navigator.push(GoalAds(viewModel))
            }
            val scope = rememberCoroutineScope()
            var isError by remember { mutableStateOf(false) }
            var isErrorText by remember { mutableStateOf(Strings.get("error_add_details", languageState.value)) }
            if (isError) {
                Text(
                    text = isErrorText,
                    color = Color.Red,
                    fontSize = 16.sp
                )
                Spacer(Modifier.height(20.dp))
            }
            var isLoading by remember { mutableStateOf(false) }
            Button(
                onClick = {
                    isLoading = true
                    if (viewModel.keywords.value.isNotBlank()) {
                        if (viewModel.budget.value > 0) {
                            if (viewModel.gender.value != "النوع") {
                                if (viewModel.categories.value != "صفحة فارغة حاليا") {
                                    if (viewModel.locationCountry.value != "اختيار البلد" &&
                                        viewModel.locationCity.value != "اختيار المدينة") {

                                        val uid = Firebase.auth.currentUser?.uid
                                        val userWalletRef =
                                            Firebase.database.reference("users")
                                                .child(uid ?: "unknown_user")
                                        scope.launch {
                                            try {
                                                val now = getCurrentDateTime()
                                                val completedCards = viewModel.getCompletedCards()
                                                val goalAdsData =
                                                    completedCards.associateWith { cardName ->
                                                        when (cardName) {

                                                            // ================== Google Search ==================
                                                            Strings.get("Search_ads", languageState.value) -> mapOf(
                                                                "final_url" to viewModel.googleSearchFinalUrl.value,
                                                                "display_url1" to viewModel.googleSearchDisplayUrl1.value,
                                                                "display_url2" to viewModel.googleSearchDisplayUrl2.value,
                                                                "headlines" to viewModel.googleSearchHeadlines.toList(),
                                                                "descriptions" to viewModel.googleSearchDescriptions.toList(),
                                                                "cpc" to viewModel.googleSearchCpc.value,
                                                                "clicks" to viewModel.googleSearchCpc2.value
                                                            )

                                                            // ================== Google Display ==================
                                                            Strings.get("Advertising_network_ads", languageState.value) -> mapOf(
                                                                "final_url" to viewModel.googleDisplayFinalUrl.value,
                                                                "url1" to viewModel.googleDisplayUrl1.value,
                                                                "url2" to viewModel.googleDisplayUrl2.value,
                                                                "headline" to viewModel.googleDisplayHeadline.value,
                                                                "description" to viewModel.googleDisplayDescription.value,
                                                                "responsive_headlines" to viewModel.googleDisplayResponsiveHeadlines.toList(),
                                                                "responsive_descriptions" to viewModel.googleDisplayResponsiveDescriptions.toList(),
                                                                "business_name" to viewModel.googleDisplayBusinessName.value,
                                                                "cpc" to viewModel.googleDisplayCpc.value,
                                                                "clicks" to viewModel.googleDisplayCpc2.value,
                                                            )

                                                            // ================== Google Shopping ==================
                                                            Strings.get("Shopping_ads", languageState.value) -> mapOf(
                                                                "cpc" to viewModel.googleShoppingCpc.value,
                                                                "clicks" to viewModel.googleShoppingCpc.value,
                                                                "store_name" to viewModel.googleShoppingStoreName.value,
                                                                "product_title" to viewModel.googleShoppingProductTitle.value,
                                                                "product_description" to viewModel.googleShoppingProductDescription.value,
                                                                "product_link" to viewModel.googleShoppingProductLink.value,
                                                                "product_id" to viewModel.googleShoppingProductId.value,
                                                                "product_image" to viewModel.googleShoppingProductImage.value
                                                            )

                                                            // ================== Google App ==================
                                                            Strings.get("App_ads", languageState.value) -> mapOf(
                                                                "app_id" to viewModel.googleAppId.value,
                                                                "headlines" to viewModel.googleAppHeadlines.toList(),
                                                                "descriptions" to viewModel.googleAppDescriptions.toList(),
                                                                "app_url" to viewModel.googleAppUrl.value,
                                                                "image_urls" to viewModel.googleAppImageUrls.toList(),
                                                                "video_urls" to viewModel.googleAppVideoUrls.toList()
                                                            )

                                                            // ================== Google Call Only ==================
                                                            Strings.get("Contact_ads_only", languageState.value) -> mapOf(
                                                                "cpc" to viewModel.googleCallOnlyCpc.value,
                                                                "clicks" to viewModel.googleCallOnlyCpc2.value,
                                                                "phone_number" to viewModel.googleCallOnlyPhoneNumber.value,
                                                                "headline1" to viewModel.googleCallOnlyHeadline1.value,
                                                                "headline2" to viewModel.googleCallOnlyHeadline2.value,
                                                                "description1" to viewModel.googleCallOnlyDescription1.value,
                                                                "description2" to viewModel.googleCallOnlyDescription2.value,
                                                                "business_name" to viewModel.googleCallOnlyBusinessName.value
                                                            )

                                                            // ================== SnapChat Ads ==================
                                                            Strings.get("SnapAdsViews", languageState.value) -> mapOf(
                                                                "description" to viewModel.snapChatAd1Description.value,
                                                                "text_story" to viewModel.snapChatAd1TextStory.value,
                                                                "main_text" to viewModel.snapChatAd1MainText.value,
                                                                "title" to viewModel.snapChatAd1Title.value,
                                                                "cta" to viewModel.snapChatAd1CTA.value,
                                                                "video_size" to viewModel.snapChatAd1VideoSize.value,
                                                                "video_time" to viewModel.snapChatAd1VideoTime.value,
                                                                "note" to viewModel.snapChatAd1Note.value
                                                            )

                                                            Strings.get("SnapCollectionAds", languageState.value) -> mapOf(
                                                                "description" to viewModel.snapChatAd2Description.value,
                                                                "text_story" to viewModel.snapChatAd2TextStory.value,
                                                                "main_text" to viewModel.snapChatAd2MainText.value,
                                                                "image" to viewModel.snapChatAd2Image.value,
                                                                "note" to viewModel.snapChatAd2Note.value
                                                            )

                                                            Strings.get("SnapStoryAds", languageState.value) -> mapOf(
                                                                "description" to viewModel.snapChatAd3Description.value,
                                                                "text_story" to viewModel.snapChatAd3TextStory.value,
                                                                "main_text" to viewModel.snapChatAd3MainText.value,
                                                                "image" to viewModel.snapChatAd3Image.value,
                                                                "note" to viewModel.snapChatAd3Note.value
                                                            )

                                                            // ================== TikTok ==================
                                                            Strings.get("AdsInFeed", languageState.value) -> mapOf(
                                                                "description" to viewModel.tiktokInFeedDescription.value,
                                                                "main_text" to viewModel.tiktokInFeedMainText.value,
                                                                "cta" to viewModel.tiktokInFeedCTA.value,
                                                                "video_size" to viewModel.tiktokInFeedVideoSize.value,
                                                                "video_code" to viewModel.tiktokInFeedVideoCode.value,
                                                                "file_size" to viewModel.tiktokInFeedFileSize.value,
                                                                "note" to viewModel.tiktokInFeedNote.value
                                                            )

                                                            Strings.get("AdsTopView", languageState.value) -> mapOf(
                                                                "description" to viewModel.tiktokTopViewDescription.value,
                                                                "main_text" to viewModel.tiktokTopViewMainText.value,
                                                                "video_size" to viewModel.tiktokTopViewVideoSize.value,
                                                                "video_code" to viewModel.tiktokTopViewVideoCode.value,
                                                                "video_time" to viewModel.tiktokTopViewVideoTime.value,
                                                                "note" to viewModel.tiktokTopViewNote.value
                                                            )

                                                            Strings.get("AdsBranded", languageState.value) -> mapOf(
                                                                "description" to viewModel.tiktokHashtagDescription.value,
                                                                "tag" to viewModel.tiktokHashtagTag.value,
                                                                "text" to viewModel.tiktokHashtagText.value,
                                                                "video_size" to viewModel.tiktokHashtagVideoSize.value,
                                                                "video_code" to viewModel.tiktokHashtagVideoCode.value,
                                                                "video_time" to viewModel.tiktokHashtagVideoTime.value,
                                                                "note" to viewModel.tiktokHashtagNote.value
                                                            )

                                                            Strings.get("AdsSpark", languageState.value) -> mapOf(
                                                                "description" to viewModel.tiktokSparkDescription.value,
                                                                "main_text" to viewModel.tiktokSparkMainText.value,
                                                                "video_size" to viewModel.tiktokSparkVideoSize.value,
                                                                "video_code" to viewModel.tiktokSparkVideoCode.value,
                                                                "video_time" to viewModel.tiktokSparkVideoTime.value,
                                                                "note" to viewModel.tiktokSparkNote.value
                                                            )

                                                            Strings.get("AdsAppInstall", languageState.value) -> mapOf(
                                                                "salary" to viewModel.tiktokAppSalary.value,
                                                                "strategy" to viewModel.tiktokAppStrategy.value,
                                                                "main_text" to viewModel.tiktokAppMainText.value,
                                                                "display_name" to viewModel.tiktokAppDisplayName.value,
                                                                "video_code" to viewModel.tiktokAppVideoCode.value,
                                                                "cta" to viewModel.tiktokAppCTA.value,
                                                                "link" to viewModel.tiktokAppLink.value,
                                                                "app_id" to viewModel.tiktokAppID.value,
                                                                "icon" to viewModel.tiktokAppIcon.value,
                                                                "video" to viewModel.tiktokAppVideo.value,
                                                                "video_size" to viewModel.tiktokAppVideoSize.value,
                                                                "video_time" to viewModel.tiktokAppVideoTime.value,
                                                                "photo" to viewModel.tiktokAppPhoto.value,
                                                                "photo_size" to viewModel.tiktokAppPhotoSize.value,
                                                                "file_size" to viewModel.tiktokAppFileSize.value,
                                                                "format" to viewModel.tiktokAppFormat.value
                                                            )

                                                            // ================== YouTube ==================
                                                            Strings.get("TrueView1AdsYoutube", languageState.value) -> mapOf(
                                                                "description" to viewModel.youtubeInStreamDescription.value,
                                                                "text_story" to viewModel.youtubeInStreamTextStory.value,
                                                                "main_text" to viewModel.youtubeInStreamMainText.value,
                                                                "title" to viewModel.youtubeInStreamTitle.value,
                                                                "video" to viewModel.youtubeInStreamVideo.value,
                                                                "video_time" to viewModel.youtubeInStreamVideoTime.value,
                                                                "note" to viewModel.youtubeInStreamNote.value,
                                                                "story" to viewModel.youtubeInStreamStory.value
                                                            )

                                                            Strings.get("TrueView2AdsYoutube", languageState.value) -> mapOf(
                                                                "description" to viewModel.youtubeDiscoveryDescription.value,
                                                                "text_story" to viewModel.youtubeDiscoveryTextStory.value,
                                                                "main_text" to viewModel.youtubeDiscoveryMainText.value,
                                                                "title" to viewModel.youtubeDiscoveryTitle.value,
                                                                "video" to viewModel.youtubeDiscoveryVideo.value,
                                                                "note" to viewModel.youtubeDiscoveryNote.value,
                                                                "story" to viewModel.youtubeDiscoveryStory.value
                                                            )

                                                            Strings.get("BumperAdsYoutube", languageState.value) -> mapOf(
                                                                "description" to viewModel.youtubeBumperDescription.value,
                                                                "text_story" to viewModel.youtubeBumperTextStory.value,
                                                                "main_text" to viewModel.youtubeBumperMainText.value,
                                                                "video" to viewModel.youtubeBumperVideo.value,
                                                                "video_time" to viewModel.youtubeBumperVideoTime.value,
                                                                "note" to viewModel.youtubeBumperNote.value,
                                                                "story" to viewModel.youtubeBumperStory.value
                                                            )

                                                            Strings.get("InFeedAdsYoutube", languageState.value) -> mapOf(
                                                                "description" to viewModel.youtubeInFeedDescription.value,
                                                                "text_story" to viewModel.youtubeInFeedTextStory.value,
                                                                "main_text" to viewModel.youtubeInFeedMainText.value,
                                                                "video" to viewModel.youtubeInFeedVideo.value,
                                                                "story" to viewModel.youtubeInFeedStory.value,
                                                                "note" to viewModel.youtubeInFeedNote.value
                                                            )

                                                            Strings.get("ShortsAdsYoutube", languageState.value) -> mapOf(
                                                                "description" to viewModel.youtubeShortsDescription.value,
                                                                "text_story" to viewModel.youtubeShortsTextStory.value,
                                                                "main_text" to viewModel.youtubeShortsMainText.value,
                                                                "story" to viewModel.youtubeShortsStory.value,
                                                                "video" to viewModel.youtubeShortsVideo.value,
                                                                "video_time" to viewModel.youtubeShortsVideoTime.value
                                                            )

                                                            // ================== Facebook & Instagram ==================
                                                            Strings.get("Awareness", languageState.value) -> mapOf(
                                                                "post_link" to viewModel.postLink1.value,
                                                                "cta" to viewModel.ctaPostLink1.value,
                                                                "name_screen" to viewModel.nameScreen.value,
                                                                "action_screen" to viewModel.actionScreen.value
                                                            )

                                                            Strings.get("Traffic", languageState.value) -> mapOf(
                                                                "post_link" to viewModel.postLink2.value,
                                                                "cta" to viewModel.ctaPostLink2.value,
                                                                "name_screen" to viewModel.nameScreen.value,
                                                                "action_screen" to viewModel.actionScreen.value
                                                            )

                                                            Strings.get("Engagement", languageState.value) -> mapOf(
                                                                "post_link" to viewModel.postLink3.value,
                                                                "cta" to viewModel.ctaPostLink3.value,
                                                                "name_screen" to viewModel.nameScreen.value,
                                                                "action_screen" to viewModel.actionScreen.value
                                                            )

                                                            Strings.get("Sales", languageState.value) -> mapOf(
                                                                "post_link" to viewModel.postLink4.value,
                                                                "link_product" to viewModel.textPostLink4.value,
                                                                "cta" to viewModel.ctaPostLink4.value,
                                                                "name_screen" to viewModel.nameScreen.value,
                                                                "action_screen" to viewModel.actionScreen.value
                                                            )

                                                            Strings.get("App Promotion", languageState.value) -> mapOf(
                                                                "google_play" to viewModel.postLink5.value,
                                                                "app_store" to viewModel.AppStorePostLink5.value,
                                                                "cta" to viewModel.ctaPostLink5.value,
                                                                "name_screen" to viewModel.nameScreen.value,
                                                                "action_screen" to viewModel.actionScreen.value
                                                            )

                                                            else -> emptyMap()
                                                        }
                                                    }

                                                val generalAdInfo = mapOf(
                                                    "name_platform" to viewModel.nameAds.value,
                                                    "plan_ads" to viewModel.planAds.value,
                                                    "content_post_ads" to viewModel.contentPost.value,
                                                    "time_days_ads" to viewModel.time_days_ads.value,
                                                    "salary" to viewModel.salary2.value,
                                                    "time_and_salary_ads" to viewModel.timeANDsalary.value,
                                                    "keywords" to viewModel.keywords.value,
                                                    "view" to "0",
                                                    "cost" to 0,
                                                    "salaryClick" to 0,
                                                    "cpc" to 0,
                                                    "convertor" to "",
                                                    "time_created" to now,
                                                    "status" to "Request"
                                                )
                                                val genderAndAge = mapOf(
                                                    "gender" to viewModel.gender.value,
                                                    "age_from" to viewModel.agefrom.value,
                                                    "age_to" to viewModel.ageto.value,
                                                    "gender_and_old_ads" to viewModel.genderANDold.value
                                                )
                                                val interestData = mapOf(
                                                    "text_categories" to viewModel.textCategories.value,
                                                    "categories_ads" to viewModel.categories.value
                                                )
                                                val locationData = mapOf(
                                                    "location_country" to viewModel.locationCountry.value,
                                                    "location_city" to viewModel.locationCity.value,
                                                    "location_banned" to viewModel.locationBanned.value,
                                                    "location_importand" to viewModel.locationImportand.value,
                                                    "location_ads" to viewModel.location.value
                                                )
                                                val extraData = mapOf(
                                                    "whatsApp" to viewModel.whatsApp.value,
                                                    "callPhone" to viewModel.callPhone.value,
                                                    "socialNedia" to viewModel.socialNedia.value,
                                                )
                                                val adRef = userWalletRef.child("Ads").child(now)
                                                try {
                                                    adRef.setValue(generalAdInfo)
                                                    val adData = mapOf(
                                                        "GenderAndAge" to genderAndAge,
                                                        "InterestData" to interestData,
                                                        "LocationData" to locationData,
                                                        "GoalAdsData" to goalAdsData,
                                                        "ExtraInformation" to extraData
                                                    )
                                                    adRef.updateChildren(adData)
                                                    viewModel.clearTempAd()
                                                    isLoading = false
                                                    navigator.pop()
                                                } catch (e: Exception) {
                                                    isLoading = false
                                                }
                                            } catch (e: Exception) {
                                                isLoading = false
                                            }
                                        }
                                    } else {
                                        isError = true
                                        isLoading = false
                                    }
                                } else {
                                    isError = true
                                    isLoading = false
                                }
                            } else {
                                isError = true
                                isLoading = false
                            }
                        } else {
                            isError = true
                            isLoading = false
                        }
                    } else {
                        isError = true
                        isLoading = false
                    }
                },
                enabled = !isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .height(50.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(mainColor)
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        color = Color.White,
                        strokeWidth = 2.dp,
                        modifier = Modifier.size(20.dp)
                    )
                } else {
                    Text(
                        text = Strings.get("create_btn", languageState.value),
                        fontSize = 20.sp
                    )
                }
            }
        }
    }
}