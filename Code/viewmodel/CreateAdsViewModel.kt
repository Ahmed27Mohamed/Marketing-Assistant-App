class CreateAdViewModel(val language: AppLanguage) : ScreenModel {

    var isNameError = mutableStateOf(false)
    var isGoalError = mutableStateOf(false)
    var isCategoriesError = mutableStateOf(false)
    var isGenderError = mutableStateOf(false)
    var isLocationError = mutableStateOf(false)
    var isTimeError = mutableStateOf(false)
    var isContentError = mutableStateOf(false)
    var isPlanError = mutableStateOf(false)

    var nameAds = mutableStateOf("")
        private set

    fun updateNameAds(name: String) {
        nameAds.value = name
    }

    var textField = mutableStateOf("")
    var goalAds = mutableStateOf("")
        private set

    fun updateGoalAdsLink(link: String) {
        textField.value = link
    }
    fun updateGoalAds(goal: String) {
        goalAds.value = "$goal : $textField"
    }

    var selectedBehaviors = mutableStateListOf<String>()
        private set

    var textCategories = mutableStateOf("")
        private set

    var categories = mutableStateOf("")
        private set

    fun toggleBehavior(behavior: String) {
        if (selectedBehaviors.contains(behavior)) {
            selectedBehaviors.remove(behavior)
        } else {
            selectedBehaviors.add(behavior)
        }
        updateCategories()
    }

    fun loadSelectedBehaviorsFromCategories() {
        if (categories.value != "") {
            val cleaned = categories.value
                .removePrefix("(")
                .removeSuffix(")")
                .trim()

            selectedBehaviors.clear()
            if (cleaned.isNotEmpty() && cleaned != "") {
                selectedBehaviors.addAll(cleaned.split(",").map { it.trim() })
            }
        }
    }

    fun updateCategories() {
        textCategories.value = if (selectedBehaviors.isEmpty()) {
            ""
        } else {
            selectedBehaviors.joinToString(", ")
        }
        categories.value = "(${textCategories.value})"
    }

    fun textCategories(ca: String) {
        textCategories.value = ca
    }

    var agefrom = mutableStateOf("")
    var ageto = mutableStateOf("")
    var gender = mutableStateOf("")

    var genderANDold = mutableStateOf("")
        private set

    fun updateGenderAndOld(gender1: String, agefrom1: Int, ageto1: Int) {
        gender.value = gender1
        agefrom.value = "$agefrom1"
        ageto.value = "$ageto1"
        genderANDold.value = "${Strings.get("Type", language)}:  $gender1 , ${Strings.get("Age from", language)}:  $agefrom1 , ${Strings.get("Age to", language)}:  $ageto1"
    }

    var locationCountry = mutableStateOf("")
    var locationCity = mutableStateOf("")
    var locationBanned = mutableStateOf("")
    var locationImportand = mutableStateOf("")

    var location = mutableStateOf("")
        private set

    fun updateLocation(country: String, city: String, banned: String, importand: String) {
        locationCountry.value = country
        locationCity.value = city
        locationBanned.value = banned
        locationImportand.value = importand
        location.value = "${Strings.get("Country11", language)}:  $country , ${Strings.get("city11", language)}:  $city ,  ${Strings.get("Banned Area", language)}:  $banned ,  ${Strings.get("Important Area", language)}:  $importand"
        saveTempLocation()
    }

    var time_days_ads = mutableStateOf("")
    var salary2 = mutableStateOf("")
    var budget = mutableStateOf(0.0)
    var timeANDsalary = mutableStateOf("")
        private set

    fun updateTimeAndSalary(time1: String, salary1: String, budget1: Double) {
        time_days_ads.value = time1
        salary2.value = salary1
        budget.value = budget1
        timeANDsalary.value = "${Strings.get("Duration11", language)}:  $time1 , ${Strings.get("budget11", language)}:  $salary1"
        saveTempTimeBudget()
    }

    val tempAdData = mutableStateOf<Map<String, Any>>(emptyMap())

    fun saveTempAdFull() {
        tempAdData.value = mapOf(
            "nameAds" to nameAds.value,
            "planAds" to planAds.value,
            "keywords" to keywords.value,

            "gender" to gender.value,
            "ageFrom" to agefrom.value,
            "ageTo" to ageto.value,
            "genderANDold" to genderANDold.value,

            "categories" to categories.value,
            "textCategories" to textCategories.value,

            "locationCountry" to locationCountry.value,
            "locationCity" to locationCity.value,
            "locationBanned" to locationBanned.value,
            "locationImportand" to locationImportand.value,
            "location" to location.value,

            "timeDays" to time_days_ads.value,
            "salary" to salary2.value,
            "timeANDsalary" to timeANDsalary.value,

            "goalAds" to goalAds.value,

            "whatsApp" to whatsApp.value,
            "callPhone" to callPhone.value,
            "socialNedia" to socialNedia.value
        )
    }

    fun restoreTempAd() {
        val temp = tempAdData.value
        if (temp.isEmpty()) return

        nameAds.value = temp["nameAds"] as? String ?: ""
        planAds.value = temp["planAds"] as? String ?: ""
        keywords.value = temp["keywords"] as? String ?: ""

        gender.value = temp["gender"] as? String ?: ""
        agefrom.value = temp["ageFrom"] as? String ?: ""
        ageto.value = temp["ageTo"] as? String ?: ""
        genderANDold.value = temp["genderANDold"] as? String ?: ""

        categories.value = temp["categories"] as? String ?: ""
        textCategories.value = temp["textCategories"] as? String ?: ""

        locationCountry.value = temp["locationCountry"] as? String ?: ""
        locationCity.value = temp["locationCity"] as? String ?: ""
        locationBanned.value = temp["locationBanned"] as? String ?: ""
        locationImportand.value = temp["locationImportand"] as? String ?: ""
        location.value = temp["location"] as? String ?: ""

        time_days_ads.value = temp["timeDays"] as? String ?: ""
        salary2.value = temp["salary"] as? String ?: ""
        timeANDsalary.value = temp["timeANDsalary"] as? String ?: ""

        goalAds.value = temp["goalAds"] as? String ?: ""

        whatsApp.value = temp["whatsApp"] as? String ?: ""
        callPhone.value = temp["callPhone"] as? String ?: ""
        socialNedia.value = temp["socialNedia"] as? String ?: ""
    }

    fun clearTempAd() {
        tempAdData.value = emptyMap()
    }

    val tempGenderAge = mutableStateOf<Map<String, Any>>(emptyMap())

    fun saveTempGenderAge(
        gender: String,
        from: Int,
        to: Int
    ) {
        tempGenderAge.value = mapOf(
            "gender" to gender,
            "from" to from,
            "to" to to
        )
    }

    fun clearTempGenderAge() {
        tempGenderAge.value = emptyMap()
    }

    val tempGoalAds = mutableStateOf<Map<String, Any>>(emptyMap())

    fun saveTempGoalAds(data: Map<String, Any>) {
        tempGoalAds.value = data
    }

    fun clearTempGoalAds() {
        tempGoalAds.value = emptyMap()
    }

    val tempCategories = mutableStateOf("")

    fun saveTempCategories() {
        tempCategories.value = textCategories.value
    }

    fun clearTempCategories() {
        tempCategories.value = ""
    }

    var tempLocation = mutableStateOf<Map<String, Any>>(emptyMap())

    fun saveTempLocation() {
        tempLocation.value = mapOf(
            "country" to locationCountry.value,
            "cities" to locationCity.value,
            "banned" to locationBanned.value,
            "important" to locationImportand.value
        )
    }

    fun clearTempLocation() {
        tempLocation.value = emptyMap()
        locationCountry.value = ""
        locationCity.value = ""
        locationBanned.value = ""
        locationImportand.value = ""
    }

    var tempTimeBudget = mutableStateOf<Map<String, String>>(emptyMap())

    fun saveTempTimeBudget() {
        tempTimeBudget.value = mapOf(
            "days" to time_days_ads.value,
            "salary2" to salary2.value,
            "budget" to budget.value
        ) as Map<String, String>
    }

    fun clearTempTimeBudget() {
        tempTimeBudget.value = emptyMap()
        time_days_ads.value = ""
        salary2.value = ""
        budget.value = 0.0
    }

    var contentPost = mutableStateOf("")
    var imagePost = mutableStateOf("")
        private set

    fun updateContentPost(post: String) {
        contentPost.value = post
    }
    fun updateImageContentPost(imagePost1: String) {
        imagePost.value = imagePost1
    }

    var selectPlan = mutableStateOf(0)

    var planAds = mutableStateOf("")
        private set

    fun updatePlanAds(plan: String) {
        planAds.value = plan
    }

    var getCurrentDateTime = mutableStateOf("")

    // ================== Google Search ==================
    val googleSearchFinalUrl = mutableStateOf("")
    val googleSearchDisplayUrl1 = mutableStateOf("")
    val googleSearchDisplayUrl2 = mutableStateOf("")
    val googleSearchHeadlines = mutableStateListOf("", "", "")
    val googleSearchDescriptions = mutableStateListOf("", "")
    val googleSearchCpc = mutableStateOf("")
    val googleSearchCpc2 = mutableStateOf("")

    // ================== Google Display ==================
    val googleDisplayFinalUrl = mutableStateOf("")
    val googleDisplayUrl1 = mutableStateOf("")
    val googleDisplayUrl2 = mutableStateOf("")
    val googleDisplayHeadline = mutableStateOf("")
    val googleDisplayDescription = mutableStateOf("")
    val googleDisplayResponsiveHeadlines = mutableStateListOf("", "", "")
    val googleDisplayResponsiveDescriptions = mutableStateListOf("", "", "")
    val googleDisplayBusinessName = mutableStateOf("")
    val googleDisplayCpc = mutableStateOf("")
    val googleDisplayCpc2 = mutableStateOf("")

    // ================== Google Shopping ==================
    val googleShoppingCpc = mutableStateOf("")
    val googleShoppingCpc2 = mutableStateOf("")
    val googleShoppingClicks = mutableStateOf("")
    val googleShoppingStoreName = mutableStateOf("")
    val googleShoppingProductTitle = mutableStateOf("")
    val googleShoppingProductDescription = mutableStateOf("")
    val googleShoppingProductLink = mutableStateOf("")
    val googleShoppingProductId = mutableStateOf("")
    val googleShoppingProductImage = mutableStateOf("")

    // ================== Google App ==================
    var googleAppId = mutableStateOf("")
    var googleAppHeadline1 = mutableStateOf("")
    var googleAppHeadline2 = mutableStateOf("")
    var googleAppHeadline3 = mutableStateOf("")
    var googleAppDescription1 = mutableStateOf("")
    var googleAppDescription2 = mutableStateOf("")
    var googleAppUrl = mutableStateOf("")
    var googleAppImage1 = mutableStateOf("")
    var googleAppImage2 = mutableStateOf("")
    var googleAppVideo1 = mutableStateOf("")
    var googleAppVideo2 = mutableStateOf("")
    val googleAppHeadlines = mutableStateListOf("", "", "")
    val googleAppDescriptions = mutableStateListOf("", "")
    val googleAppImageUrls = mutableStateListOf("", "")
    val googleAppVideoUrls = mutableStateListOf("", "")


    // ================== Google Call Only ==================
    val googleCallOnlyCpc = mutableStateOf("")
    val googleCallOnlyCpc2 = mutableStateOf("")
    val googleCallOnlyPhoneNumber = mutableStateOf("")
    val googleCallOnlyHeadline1 = mutableStateOf("")
    val googleCallOnlyHeadline2 = mutableStateOf("")
    val googleCallOnlyDescription1 = mutableStateOf("")
    val googleCallOnlyDescription2 = mutableStateOf("")
    val googleCallOnlyBusinessName = mutableStateOf("")

    // ================== SnapChat Ad 1 ==================
    var snapChatAd1Description = mutableStateOf("")
    var snapChatAd1TextStory = mutableStateOf("")
    var snapChatAd1MainText = mutableStateOf("")
    var snapChatAd1Title = mutableStateOf("")
    var snapChatAd1CTA = mutableStateOf("")
    var snapChatAd1VideoSize = mutableStateOf("")
    var snapChatAd1VideoTime = mutableStateOf("")
    var snapChatAd1Note = mutableStateOf("")

    // ================== SnapChat Ad 2 ==================
    var snapChatAd2Description = mutableStateOf("")
    var snapChatAd2TextStory = mutableStateOf("")
    var snapChatAd2MainText = mutableStateOf("")
    var snapChatAd2Image = mutableStateOf("")
    var snapChatAd2Note = mutableStateOf("")

    // ================== SnapChat Ad 3 ==================
    var snapChatAd3Description = mutableStateOf("")
    var snapChatAd3TextStory = mutableStateOf("")
    var snapChatAd3MainText = mutableStateOf("")
    var snapChatAd3Image = mutableStateOf("")
    var snapChatAd3Note = mutableStateOf("")

    // ================== TikTok In Feed ==================
    var tiktokInFeedDescription = mutableStateOf("")
    var tiktokInFeedMainText = mutableStateOf("")
    var tiktokInFeedCTA = mutableStateOf("")
    var tiktokInFeedVideoSize = mutableStateOf("")
    var tiktokInFeedVideoCode = mutableStateOf("")
    var tiktokInFeedFileSize = mutableStateOf("")
    var tiktokInFeedNote = mutableStateOf("")

    // ================== TikTok Top View ==================
    var tiktokTopViewDescription = mutableStateOf("")
    var tiktokTopViewMainText = mutableStateOf("")
    var tiktokTopViewVideoSize = mutableStateOf("")
    var tiktokTopViewVideoCode = mutableStateOf("")
    var tiktokTopViewVideoTime = mutableStateOf("")
    var tiktokTopViewNote = mutableStateOf("")

    // ================== TikTok Branded Hashtag ==================
    var tiktokHashtagDescription = mutableStateOf("")
    var tiktokHashtagTag = mutableStateOf("")
    var tiktokHashtagText = mutableStateOf("")
    var tiktokHashtagVideoSize = mutableStateOf("")
    var tiktokHashtagVideoCode = mutableStateOf("")
    var tiktokHashtagVideoTime = mutableStateOf("")
    var tiktokHashtagNote = mutableStateOf("")

    // ================== TikTok Spark Ads ==================
    var tiktokSparkDescription = mutableStateOf("")
    var tiktokSparkMainText = mutableStateOf("")
    var tiktokSparkVideoSize = mutableStateOf("")
    var tiktokSparkVideoCode = mutableStateOf("")
    var tiktokSparkVideoTime = mutableStateOf("")
    var tiktokSparkNote = mutableStateOf("")

    // ================== TikTok App Install ==================
    var tiktokAppSalary = mutableStateOf("")
    var tiktokAppStrategy = mutableStateOf("")
    var tiktokAppMainText = mutableStateOf("")
    var tiktokAppDisplayName = mutableStateOf("")
    var tiktokAppCTA = mutableStateOf("")
    var tiktokAppLink = mutableStateOf("")
    var tiktokAppID = mutableStateOf("")
    var tiktokAppIcon = mutableStateOf("")
    var tiktokAppVideo = mutableStateOf("")
    var tiktokAppVideoSize = mutableStateOf("")
    var tiktokAppVideoCode = mutableStateOf("")
    var tiktokAppVideoTime = mutableStateOf("")
    var tiktokAppPhoto = mutableStateOf("")
    var tiktokAppPhotoSize = mutableStateOf("")
    var tiktokAppFileSize = mutableStateOf("")
    var tiktokAppFormat = mutableStateOf("")

    // ================== YouTube InStream ==================
    var youtubeInStreamDescription = mutableStateOf("")
    var youtubeInStreamTextStory = mutableStateOf("")
    var youtubeInStreamMainText = mutableStateOf("")
    var youtubeInStreamTitle = mutableStateOf("")
    var youtubeInStreamVideo = mutableStateOf("")
    var youtubeInStreamVideoTime = mutableStateOf("")
    var youtubeInStreamNote = mutableStateOf("")
    var youtubeInStreamStory = mutableStateOf("")

    // ================== YouTube Discovery ==================
    var youtubeDiscoveryDescription = mutableStateOf("")
    var youtubeDiscoveryTextStory = mutableStateOf("")
    var youtubeDiscoveryMainText = mutableStateOf("")
    var youtubeDiscoveryTitle = mutableStateOf("")
    var youtubeDiscoveryVideo = mutableStateOf("")
    var youtubeDiscoveryNote = mutableStateOf("")
    var youtubeDiscoveryStory = mutableStateOf("")

    // ================== YouTube Bumper ==================
    var youtubeBumperDescription = mutableStateOf("")
    var youtubeBumperTextStory = mutableStateOf("")
    var youtubeBumperMainText = mutableStateOf("")
    var youtubeBumperVideo = mutableStateOf("")
    var youtubeBumperVideoTime = mutableStateOf("")
    var youtubeBumperNote = mutableStateOf("")
    var youtubeBumperStory = mutableStateOf("")

    // ================== YouTube In Feed ==================
    var youtubeInFeedDescription = mutableStateOf("")
    var youtubeInFeedTextStory = mutableStateOf("")
    var youtubeInFeedMainText = mutableStateOf("")
    var youtubeInFeedVideo = mutableStateOf("")
    var youtubeInFeedStory = mutableStateOf("")
    var youtubeInFeedNote = mutableStateOf("")

    // ================== YouTube Shorts ==================
    var youtubeShortsDescription = mutableStateOf("")
    var youtubeShortsTextStory = mutableStateOf("")
    var youtubeShortsMainText = mutableStateOf("")
    var youtubeShortsStory = mutableStateOf("")
    var youtubeShortsVideo = mutableStateOf("")
    var youtubeShortsVideoTime = mutableStateOf("")

    // ================== Google Extensions Form ==================
    val whatsApp = mutableStateOf("")
    val callPhone = mutableStateOf("")
    val socialNedia = mutableStateOf("")

    val postLink1 = mutableStateOf("")
    val ctaPostLink1 = mutableStateOf("")
    val postLink2 = mutableStateOf("")
    val ctaPostLink2 = mutableStateOf("")
    val postLink3 = mutableStateOf("")
    val ctaPostLink3 = mutableStateOf("")
    val postLink4 = mutableStateOf("")
    val textPostLink4 = mutableStateOf("")
    val ctaPostLink4 = mutableStateOf("")
    val postLink5 = mutableStateOf("")
    val AppStorePostLink5 = mutableStateOf("")
    val ctaPostLink5 = mutableStateOf("")

    val keywords = mutableStateOf("")

    val nameScreen = mutableStateOf("")
    val actionScreen = mutableStateOf("")

    fun getCompletedCards(): List<String> {
        val completedCards = mutableListOf<String>()

        // ================== Google Search ==================
            if (googleSearchDisplayUrl1.value.isNotBlank() &&
                googleSearchFinalUrl.value.isNotBlank() &&
                googleSearchCpc.value.isNotBlank() &&
                googleSearchCpc2.value.isNotBlank() &&
                googleSearchDisplayUrl2.value.isNotBlank() &&
                googleSearchHeadlines.all { it.isNotBlank() } &&
                googleSearchDescriptions.all { it.isNotBlank() }
            ) {
                completedCards.add("اعلانات البحث")
            }

        // ================== Google Display ==================
            if (googleDisplayHeadline.value.isNotBlank() &&
                googleDisplayDescription.value.isNotBlank() &&
                googleDisplayFinalUrl.value.isNotBlank() &&
                googleDisplayCpc.value.isNotBlank() &&
                googleDisplayCpc2.value.isNotBlank() &&
                googleDisplayResponsiveHeadlines.all { it.isNotBlank() } &&
                googleDisplayResponsiveDescriptions.all { it.isNotBlank() } &&
                googleDisplayBusinessName.value.isNotBlank()
            ) {
                completedCards.add("اعلانات الشبكة الاعلانية")
            }

        // ================== Google Shopping ==================
        if (googleShoppingStoreName.value.isNotBlank() &&
            googleShoppingProductTitle.value.isNotBlank() &&
            googleShoppingCpc.value.isNotBlank() &&
            googleShoppingCpc2.value.isNotBlank() &&
            googleShoppingProductDescription.value.isNotBlank() &&
            googleShoppingProductLink.value.isNotBlank() &&
            googleShoppingProductImage.value.isNotBlank()
        ) {
            completedCards.add("اعلانات التسوق")
        }

        // ================== Google App ==================
        if (googleAppId.value.isNotBlank() &&
            googleAppHeadlines.all { it.isNotBlank() } &&
            googleAppDescriptions.all { it.isNotBlank() } &&
            googleAppUrl.value.isNotBlank() &&
            googleAppImageUrls.all { it.isNotBlank() } &&
            googleAppVideoUrls.all { it.isNotBlank() }
        ) {
            completedCards.add("اعلانات التطبيقات")
        }

        // ================== Google Call Only ==================
        if (googleCallOnlyPhoneNumber.value.isNotBlank() &&
            googleCallOnlyHeadline1.value.isNotBlank() &&
            googleCallOnlyHeadline2.value.isNotBlank() &&
            googleCallOnlyCpc.value.isNotBlank() &&
            googleCallOnlyCpc2.value.isNotBlank() &&
            googleCallOnlyDescription1.value.isNotBlank() &&
            googleCallOnlyDescription2.value.isNotBlank() &&
            googleCallOnlyBusinessName.value.isNotBlank()
        ) {
            completedCards.add("اعلانات الاتصال فقط")
        }

        // ================== SnapChat Ad 1 ==================
        if (snapChatAd1Description.value.isNotBlank() &&
            snapChatAd1TextStory.value.isNotBlank() &&
            snapChatAd1MainText.value.isNotBlank() &&
            snapChatAd1Title.value.isNotBlank() &&
            snapChatAd1CTA.value.isNotBlank() &&
            snapChatAd1VideoSize.value.isNotBlank() &&
            snapChatAd1VideoTime.value.isNotBlank()
        ) {
            completedCards.add("أعلانات SnapChat Ads")
        }

        // ================== SnapChat Ad 2 ==================
        if (snapChatAd2Description.value.isNotBlank() &&
            snapChatAd2TextStory.value.isNotBlank() &&
            snapChatAd2MainText.value.isNotBlank() &&
            snapChatAd2Image.value.isNotBlank()
        ) {
            completedCards.add("اعلانات المجموعة Collection Ads")
        }

        // ================== SnapChat Ad 3 ==================
        if (snapChatAd3Description.value.isNotBlank() &&
            snapChatAd3TextStory.value.isNotBlank() &&
            snapChatAd3MainText.value.isNotBlank() &&
            snapChatAd3Image.value.isNotBlank()
        ) {
            completedCards.add("اعلانات القصص Story Ads")
        }

        // ================== TikTok In Feed ==================
        if (tiktokInFeedDescription.value.isNotBlank() &&
            tiktokInFeedMainText.value.isNotBlank() &&
            tiktokInFeedCTA.value.isNotBlank() &&
            tiktokInFeedVideoCode.value.isNotBlank() &&
            tiktokInFeedVideoSize.value.isNotBlank() &&
            tiktokInFeedFileSize.value.isNotBlank()
        ) {
            completedCards.add("أعلانات In-Feed")
        }

        // ================== TikTok Top View ==================
        if (tiktokTopViewDescription.value.isNotBlank() &&
            tiktokTopViewMainText.value.isNotBlank() &&
            tiktokTopViewVideoSize.value.isNotBlank() &&
            tiktokTopViewVideoCode.value.isNotBlank() &&
            tiktokTopViewVideoTime.value.isNotBlank()
        ) {
            completedCards.add("أعلانات TopView")
        }

        // ================== TikTok Branded Hashtag ==================
        if (tiktokHashtagDescription.value.isNotBlank() &&
            tiktokHashtagTag.value.isNotBlank() &&
            tiktokHashtagText.value.isNotBlank() &&
            tiktokHashtagVideoSize.value.isNotBlank() &&
            tiktokHashtagVideoCode.value.isNotBlank() &&
            tiktokHashtagVideoTime.value.isNotBlank()
        ) {
            completedCards.add("أعلانات Branded #Challenge")
        }

        // ================== TikTok Spark Ads ==================
        if (tiktokSparkDescription.value.isNotBlank() &&
            tiktokSparkMainText.value.isNotBlank() &&
            tiktokSparkVideoSize.value.isNotBlank() &&
            tiktokSparkVideoCode.value.isNotBlank() &&
            tiktokSparkVideoTime.value.isNotBlank()
        ) {
            completedCards.add("أعلانات Spark Ads")
        }

        // ================== TikTok App Install ==================
        if (tiktokAppSalary.value.isNotBlank() &&
            tiktokAppStrategy.value.isNotBlank() &&
            tiktokAppMainText.value.isNotBlank() &&
            tiktokAppDisplayName.value.isNotBlank() &&
            tiktokAppCTA.value.isNotBlank() &&
            tiktokAppLink.value.isNotBlank() &&
            tiktokAppID.value.isNotBlank() &&
            tiktokAppIcon.value.isNotBlank() &&
            tiktokAppVideo.value.isNotBlank() &&
            tiktokAppVideoSize.value.isNotBlank() &&
            tiktokAppVideoCode.value.isNotBlank() &&
            tiktokAppVideoTime.value.isNotBlank() &&
            tiktokAppPhoto.value.isNotBlank() &&
            tiktokAppPhotoSize.value.isNotBlank() &&
            tiktokAppFileSize.value.isNotBlank()
        ) {
            completedCards.add("أعلانات App Install Ads")
        }

        // ================== YouTube InStream ==================
        if (youtubeInStreamDescription.value.isNotBlank() &&
            youtubeInStreamTextStory.value.isNotBlank() &&
            youtubeInStreamMainText.value.isNotBlank() &&
            youtubeInStreamTitle.value.isNotBlank() &&
            youtubeInStreamVideo.value.isNotBlank() &&
            youtubeInStreamVideoTime.value.isNotBlank()
        ) {
            completedCards.add("اعلانات TrueView In-Stream")
        }

        // ================== YouTube Discovery ==================
        if (youtubeDiscoveryDescription.value.isNotBlank() &&
            youtubeDiscoveryTextStory.value.isNotBlank() &&
            youtubeDiscoveryMainText.value.isNotBlank() &&
            youtubeDiscoveryTitle.value.isNotBlank() &&
            youtubeDiscoveryVideo.value.isNotBlank()
        ) {
            completedCards.add("اعلانات TrueView Discovery")
        }

        // ================== YouTube Bumper ==================
        if (youtubeBumperDescription.value.isNotBlank() &&
            youtubeBumperTextStory.value.isNotBlank() &&
            youtubeBumperMainText.value.isNotBlank() &&
            youtubeBumperVideo.value.isNotBlank() &&
            youtubeBumperVideoTime.value.isNotBlank()
        ) {
            completedCards.add("اعلانات Bumper")
        }

        // ================== YouTube In Feed ==================
        if (youtubeInFeedDescription.value.isNotBlank() &&
            youtubeInFeedTextStory.value.isNotBlank() &&
            youtubeInFeedMainText.value.isNotBlank() &&
            youtubeInFeedVideo.value.isNotBlank()
        ) {
            completedCards.add("اعلانات In-Feed")
        }

        // ================== YouTube Shorts ==================
        if (youtubeShortsDescription.value.isNotBlank() &&
            youtubeShortsTextStory.value.isNotBlank() &&
            youtubeShortsMainText.value.isNotBlank() &&
            youtubeShortsVideo.value.isNotBlank() &&
            youtubeShortsVideoTime.value.isNotBlank()
        ) {
            completedCards.add("اعلانات Shorts")
        }

        // ================== Facebook And Instagram ==================
        if (postLink1.value.isNotBlank() && ctaPostLink1.value.isNotBlank()) {
            completedCards.add("الوعي (Awareness)")
        }
        if (postLink2.value.isNotBlank() && ctaPostLink2.value.isNotBlank()) {
            completedCards.add("الحركة (Traffic)")
        }
        if (postLink3.value.isNotBlank() && ctaPostLink3.value.isNotBlank()) {
            completedCards.add("التفاعل (Engagement)")
        }
        if (postLink4.value.isNotBlank() && ctaPostLink4.value.isNotBlank()) {
            completedCards.add("المبيعات (Sales)")
        }
        if (postLink5.value.isNotBlank() && ctaPostLink5.value.isNotBlank()) {
            completedCards.add("الترويج للتطبيق (App Promotion)")
        }

        return completedCards
    }

}