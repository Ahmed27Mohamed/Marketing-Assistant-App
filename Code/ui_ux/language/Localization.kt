

object Strings {
    private val sources = listOf(
        StringsExtra.strings,
        StringsFAQ.strings,
        StringsServices.strings,
        StringsAuthProfile.strings,
        StringsWalletCampaign.strings,
        StringsGenderAndLocation.strings,
        StringsExt.data,
        StringsWalletCampaign.strings,
        StringsServicesManagement.strings,
        StringsSocialServices.strings,
        StringsServicesExtra.strings,
        StringsWebServices.strings,
        StringsAdPlans.strings,
        StringsCategories.strings,
    )

    fun get(key: String, lang: AppLanguage): String {
        val language = when (lang) {
            AppLanguage.AR -> "ar"
            AppLanguage.EN -> "en"
        }
        for (source in sources) {
            val value = source[key]?.get(language)
            if (value != null) return value
        }
        for (source in sources) {
            val fallback = source[key]?.get("en")
            if (fallback != null) return fallback
        }
        return key
    }
}


object StringsExtra {
    val strings = mapOf(
        "change_language" to mapOf(
            "ar" to "تغيير اللغة",
            "en" to "Change Language"
        ),
        "gestBoost" to mapOf(
            "ar" to "نشر مقالات (Guest Post)",
            "en" to "Gest Boost"
        ),
        "Final Url" to mapOf(
            "ar" to "الرابط النهائي",
            "en" to "Final Url"
        ),
        "kindUrl" to mapOf(
            "ar" to "نوع الرابط",
            "en" to "Link type"
        ),
        "languageTarget" to mapOf(
            "ar" to "للغة المطلوبة",
            "en" to "Required language"
        ),
        "countryTarget" to mapOf(
            "ar" to "الدولة المستهدفة",
            "en" to "Target country"
        ),
        "secondUrl" to mapOf(
            "ar" to "رابط اخر (URL) اختياري",
            "en" to "Another link (URL) is optional"
        ),
        "siteDomain" to mapOf(
            "ar" to "مجال الموقع (نشاط تجاري / تقني / تعليمي / طبي / …)",
            "en" to "Site field (commercial activity / technical / educational / medical / …)"
        ),
        "urlWebsite" to mapOf(
            "ar" to "رابط الموقع الأساسي او رابط فرعي (URL)",
            "en" to "Main website link or sub-link (URL)"
        ),
        "nameWebsite" to mapOf(
            "ar" to "اسم المشروع أو الموقع",
            "en" to "Name of the project or site"
        ),
        "plan_basic" to mapOf(
            "ar" to "الخطة الأساسية — خطة البداية الذكية",
            "en" to "Standard Plan - Start Plan Smart"
        ),
        "plan_advanced" to mapOf(
            "ar" to "الخطة المتقدمة — خطة التفاعل السريع",
            "en" to "Advanced Plan - Plan Rich Speed"
        ),
        "VideoCode" to mapOf(
            "ar" to "ازاي تجيب كود الفيديو",
            "en" to "How To Get Video Code"
        ),
        "VideoCode1" to mapOf(
            "ar" to "اضغط هنا لعرض الفيديو",
            "en" to "Click Here To Show Video"
        ),
        "dateSalary" to mapOf(
            "ar" to "ادارة المصروفات",
            "en" to "Expense management"
        ),
        "budget_for_day" to mapOf(
            "ar" to "ميزانية اليوم",
            "en" to "Budget for the day"
        ),
        "no_budget" to mapOf(
            "ar" to "لا توجد ميزانية لهذا اليوم",
            "en" to "No budget for this day"
        ),
        "transfer_to_payment" to mapOf(
            "ar" to "التحويل الي صفحة الدفع",
            "en" to "Transfer to the payment page"
        ),
        "highAds" to mapOf(
            "ar" to "يرجى اختيار الخطة الاعلانية الاعلي وهي 20%",
            "en" to "Please choose the highest advertising plan, which is 20%"
        ),
        "succesSave" to mapOf(
            "ar" to "تم الحفظ بنجاح",
            "en" to "Saved successfully"
        ),
        "Awareness" to mapOf(
            "ar" to "الوعي",
            "en" to "Awareness"
        ),
        "Traffic" to mapOf(
            "ar" to "الحركة",
            "en" to "Traffic"
        ),
        "Engagement" to mapOf(
            "ar" to "التفاعل",
            "en" to "Engagement"
        ),
        "Sales" to mapOf(
            "ar" to "المبيعات",
            "en" to "Sales"
        ),
        "App Promotion" to mapOf(
            "ar" to "الترويج للتطبيق",
            "en" to "App Promotion"
        ),
        "Attract people" to mapOf(
            "ar" to "جذب الأشخاص إلى موقعك الإلكتروني أو حدث معيَّن أو مكان فعلي",
            "en" to "Attract people to your website, event, or physical location"
        ),
        "linkPromotion" to mapOf(
            "ar" to "رابط (موقع، واتساب، متجر...) فى حالة الترويج لرابط خارجي على صفحة النشاط",
            "en" to "Link (website, WhatsApp, store...) in case of promoting an external link on the activity page"
        ),
        "if_no_have_link" to mapOf(
            "ar" to "هل ليس لديك رابط (اضغط نعم واجعل التطبيق يصنع لك رابط ولكن يجب ان تحول خطتك الي خطة الاعلانات 20%)",
            "en" to "Do you not have a link? (Click Yes and let the app create a link for you, but you must convert your plan to the 20% advertising plan.)"
        ),
        "ifEmpty" to mapOf(
            "ar" to "يرجى ملء بيانات إعلان واحد على الأقل",
            "en" to "Please fill out at least one advertisement"
        ),
        "allowEdit" to mapOf(
            "ar" to "يرجى تحديد خيار السماح بالتعديل",
            "en" to "Please select the option to allow modification"
        ),
        "Pause" to mapOf(
            "ar" to "تم أيقاف هذه الخدمة بشكل مؤقت ونعمل علي ارجاعها",
            "en" to "This service has been temporarily suspended and we are working to restore it."
        ),
        "input_area_name" to mapOf(
            "ar" to "ادخل المنطقة",
            "en" to "Input Area"
        ),
        "button_add_area" to mapOf(
            "ar" to "أضافة منطقة غير مدرجة في القايمة",
            "en" to "Add Location Not Listed"
        ),
        "dropdown_select_city" to mapOf(
            "ar" to "أختار محافظة",
            "en" to "Select City"
        ),
        "dropdown_select_country" to mapOf(
            "ar" to "أختار بلد",
            "en" to "Select Country"
        ),
        "donwload_file" to mapOf(
            "ar" to "تحميل ملف بيانات الموقع",
            "en" to "Download the site data file"
        ),
        "total_price" to mapOf(
            "ar" to "المبلغ: ",
            "en" to "Total Price: "
        ),
        "ad_content1" to mapOf(
            "ar" to "1- جميع الخدمات بجودة حقيقية مع الضمان علي عدم النقصان \n" +
                    "2- في حالة وجودة مشكله بعد انتهاء الخدمة برجاء التواصل مع الدعم ورفع صورة للمشكله\n" +
                    "3- اقل عدد للخدمات ١٠٠٠ ",
            "en" to "1. All services are of genuine quality and guaranteed to be uninterrupted.\n" +
                    "2. If you encounter a problem after the service has been completed, please contact support and upload a photo of the problem.\n" +
                    "3. The minimum number of services is 1000."
        ),
        "USDT" to mapOf(
            "ar" to "العملات الرقمية",
            "en" to "USDT"
        ),
        "service" to mapOf(
            "ar" to "ادارة الخدمات",
            "en" to "service"
        ),
        "visa" to mapOf(
            "ar" to "الدفع بالبطاقة البنكية",
            "en" to "Payment by bank card"
        ),
        "select_language" to mapOf(
            "ar" to "من فضلك اختر اللغة",
            "en" to "Please select a language"
        ),
        "arabic" to mapOf(
            "ar" to "العربية",
            "en" to "Arabic"
        ),
        "english" to mapOf(
            "ar" to "الإنجليزية",
            "en" to "English"
        ),
        "Request" to mapOf(
            "ar" to "قيد المراجعة",
            "en" to "Pending Review"
        ),
        "Active" to mapOf(
            "ar" to "مفعلة",
            "en" to "Active"
        ),
        "Pause" to mapOf(
            "ar" to "إيقاف مؤقت",
            "en" to "Paused"
        ),
        "CPC" to mapOf(
            "ar" to "النقرات غير الصالحة",
            "en" to "Invalid Clicks"
        ),
        "Salary" to mapOf(
            "ar" to "الميزانية",
            "en" to "Budget"
        ),
        "Cost" to mapOf(
            "ar" to "التكلفة",
            "en" to "Cost"
        ),
        "Views" to mapOf(
            "ar" to "المشاهدات",
            "en" to "Views"
        ),
        "Convertor" to mapOf(
            "ar" to "التحويلات",
            "en" to "Conversions"
        ),
        "Salary_Click" to mapOf(
            "ar" to "سعر النقرة",
            "en" to "CPC"
        ),
        "save" to mapOf(
            "ar" to "حفظ",
            "en" to "Save"
        ),
        "current" to mapOf(
            "ar" to "ج.م",
            "en" to "EGP"
        ),
        "wallet_balance" to mapOf(
            "ar" to "رصيد المحفظة",
            "en" to "Wallet Balance"
        ),
        "depost" to mapOf(
            "ar" to "إضافة رصيد",
            "en" to "Add Funds"
        ),
        "coupon" to mapOf(
            "ar" to "إضافة كود",
            "en" to "Add Coupon"
        ),
        "refund" to mapOf(
            "ar" to "طلب مرتجع",
            "en" to "Refund"
        ),
        "balance_account" to mapOf(
            "ar" to "كشف حساب مفصل",
            "en" to "Account Statement"
        ),
        "add_sub_email" to mapOf(
            "ar" to "إضافة مشرف للحساب",
            "en" to "Add Account Admin"
        ),
        "home" to mapOf(
            "ar" to "الرئيسية",
            "en" to "Home"
        ),
        "campaign" to mapOf(
            "ar" to "الإعلانات",
            "en" to "Campaigns"
        ),
        "platformAds" to mapOf(
            "ar" to "خدمات الأعلانات",
            "en" to "Ads services"
        ),
        "socialAds" to mapOf(
            "ar" to "خدمات السوشيال",
            "en" to "Social services"
        ),
        "storeAds" to mapOf(
            "ar" to "خدمات المتاجر",
            "en" to "Store services"
        ),
        "Store Name" to mapOf(
            "ar" to "اسم المتجر",
            "en" to "Store Name"
        ),
        "Product Title" to mapOf(
            "ar" to "اسم المنتج",
            "en" to "Product Title"
        ),
        "Product Link" to mapOf(
            "ar" to "رابط المنتج",
            "en" to "Product Link"
        ),
        "Product ID (optional)" to mapOf(
            "ar" to "رقم معرف المنتج (أختياري)",
            "en" to "Product ID (optional)"
        ),
        "Product Image URL" to mapOf(
            "ar" to "رابط صورة المنتج",
            "en" to "Product Image URL"
        ),
        "add" to mapOf(
            "ar" to "إضافة",
            "en" to "Add"
        ),
        "wallet" to mapOf(
            "ar" to "المحفظة",
            "en" to "Wallet"
        ),
        "setting" to mapOf(
            "ar" to "الإعدادات",
            "en" to "Settings"
        ),
        "platform_Ads" to mapOf(
            "ar" to "المنصات الإعلانية",
            "en" to "Ad Platforms"
        ),
        "select_paltform" to mapOf(
            "ar" to "اختر منصة إعلانك",
            "en" to "Select Your Ad Platform"
        ),
        "instagram" to mapOf("ar" to "إنستجرام", "en" to "Instagram"),
        "facebook" to mapOf("ar" to "فيسبوك", "en" to "Facebook"),
        "facebook & instagram" to mapOf(
            "ar" to "فيس&إنستا",
            "en" to "Face&Insta"
        ),
        "tiktik" to mapOf("ar" to "تيك توك", "en" to "TikTok"),
        "youtube" to mapOf("ar" to "يوتيوب", "en" to "YouTube"),
        "google" to mapOf("ar" to "جوجل", "en" to "Google"),
        "snapchat" to mapOf("ar" to "سناب شات", "en" to "Snapchat"),
        "x" to mapOf("ar" to "تويتر", "en" to "Twitter (X)"),
        "amazon" to mapOf("ar" to "أمازون", "en" to "Amazon"),
        "google_Ads" to mapOf("ar" to "إعلان جوجل", "en" to "Google Ads"),
        "facebook_Ads" to mapOf("ar" to "إعلان فيسبوك", "en" to "Facebook Ads"),
        "instagram_Ads" to mapOf("ar" to "إعلان إنستجرام", "en" to "Instagram Ads"),
        "facebook & instagram_Ads" to mapOf(
            "ar" to "إعلان فيسبوك وإنستجرام",
            "en" to "Facebook & Instagram Ads"
        ),
        "youtube_Ads" to mapOf("ar" to "إعلان يوتيوب", "en" to "YouTube Ads"),
        "tiktik_Ads" to mapOf("ar" to "إعلان تيك توك", "en" to "TikTok Ads"),
        "snapchat_Ads" to mapOf("ar" to "إعلان سناب شات", "en" to "Snapchat Ads"),
        "x_Ads" to mapOf("ar" to "إعلان تويتر (X)", "en" to "Twitter (X) Ads"),
        "amazon_Ads" to mapOf("ar" to "إعلان أمازون", "en" to "Amazon Ads"),
        "social_media_service" to mapOf(
            "ar" to "خدمات التواصل الاجتماعي",
            "en" to "Social Media Services"
        ),
        "boost_raction" to mapOf(
            "ar" to "زيادة التفاعل",
            "en" to "Boost Engagement"
        ),
        "linked_in" to mapOf("ar" to "لينكد إن", "en" to "LinkedIn"),
        "telegram" to mapOf("ar" to "تيليجرام", "en" to "Telegram"),
        "twitch" to mapOf("ar" to "تويتش", "en" to "Twitch"),
        "discord" to mapOf("ar" to "ديسكورد", "en" to "Discord"),
        "kick" to mapOf("ar" to "كيك", "en" to "Kick"),
        "google_map" to mapOf("ar" to "جوجل ماب", "en" to "Google Maps"),
        "store_service" to mapOf(
            "ar" to "خدمات المتاجر والمواقع الإلكترونية",
            "en" to "E-commerce & Website Services"
        ),
        "details" to mapOf(
            "ar" to "تفاصيل",
            "en" to "Details"
        )
    )
}

object StringsServices {
    val strings = mapOf(
        "create_wordpress" to mapOf(
            "ar" to "إنشاء موقع ووردبريس",
            "en" to "Create WordPress Website"
        ),
        "create_web" to mapOf(
            "ar" to "إنشاء موقع برمجة خاصة",
            "en" to "Create Custom Website"
        ),
        "create_app" to mapOf(
            "ar" to "إنشاء تطبيق",
            "en" to "Create Application"
        ),
        "seo" to mapOf(
            "ar" to "محتوي متوافق مع SEO",
            "en" to "SEO-friendly content"
        ),
        "back_link" to mapOf(
            "ar" to "باك لينك عالي الجودة",
            "en" to "High-Quality Backlink"
        ),
        "visit_web" to mapOf(
            "ar" to "زيارات فعالة وحقيقية للمواقع",
            "en" to "Effective & Real Website Visits"
        ),
        "edit_profile" to mapOf(
            "ar" to "تعديل الملف الشخصي",
            "en" to "Edit Profile"
        ),
        "help" to mapOf(
            "ar" to "الأسئلة المتداولة",
            "en" to "FAQ"
        ),
        "support" to mapOf(
            "ar" to "الدعم",
            "en" to "Support"
        ),
        "call_phone" to mapOf(
            "ar" to "التواصل عبر الهاتف",
            "en" to "Call by Phone"
        ),
        "whats_app_call" to mapOf(
            "ar" to "التواصل عبر الواتس اب",
            "en" to "Contact via WhatsApp"
        ),
        "messanger_call" to mapOf(
            "ar" to "التواصل عبر الماسنجر",
            "en" to "Contact via Messenger"
        ),
        "email_call" to mapOf(
            "ar" to "التواصل عبر الايميل",
            "en" to "Contact via Email"
        ),
        "shakawy_call" to mapOf(
            "ar" to "الشكاوي والمقترحات",
            "en" to "Complaints & Suggestions"
        ),
        "create_btn" to mapOf(
            "ar" to "تشغيل الاعلان",
            "en" to "Run Ad"
        ),
        "create_ad_by_experts" to mapOf(
            "ar" to "أنشاء اعلان بواسطة الخبراء",
            "en" to "Create Ad by Experts"
        ),
        "ad_content" to mapOf(
            "ar" to "محتوي الاعلان",
            "en" to "Ad Content"
        ),
        "select_platform" to mapOf(
            "ar" to "اختر المنصة",
            "en" to "Select Platform"
        ),
        "select_platform_ads" to mapOf(
            "ar" to "اختر منصة اعلانك",
            "en" to "Select Your Ad Platform"
        ),
        "ad_goal" to mapOf(
            "ar" to "الاهداف والاعلانات",
            "en" to "Ad Goals"
        ),
        "target_categories" to mapOf(
            "ar" to "الاهتمامات",
            "en" to "Interests"
        ),
        "gender_and_age" to mapOf(
            "ar" to "النوع والعمر",
            "en" to "Gender & Age"
        ),
        "select_location" to mapOf(
            "ar" to "الموقع المستهدف",
            "en" to "Target Location"
        ),
        "duration_and_budget" to mapOf(
            "ar" to "المدة والميزانية",
            "en" to "Duration & Budget"
        ),
        "post_content" to mapOf(
            "ar" to "محتوي المنشور",
            "en" to "Post Content"
        ),
        "ad_plan" to mapOf(
            "ar" to "خطة الاعلان",
            "en" to "Ad Plan"
        ),
        "choose_ad_plan" to mapOf(
            "ar" to "اختر خطة الاعلان",
            "en" to "Choose Ad Plan"
        ),
        "choose_or_add" to mapOf(
            "ar" to "اختر او اضف",
            "en" to "Choose or Add"
        ),
        "default_duration_budget" to mapOf(
            "ar" to "المدة 0 ,الميزانية 0 ج.م",
            "en" to "Duration 0, Budget 0 EGP"
        ),
        "empty_page" to mapOf(
            "ar" to "صفحة فارغة حاليا",
            "en" to "Page is empty"
        ),
        "choose_ad_goal" to mapOf(
            "ar" to "اختر هدف الاعلان",
            "en" to "Choose Ad Goal"
        ),
        "gender_age_again" to mapOf(
            "ar" to "النوع والعمر",
            "en" to "Gender & Age"
        ),
        "privacy" to mapOf(
            "ar" to "سياسة الخصوصية",
            "en" to "Privacy Policy"
        ),
        "logout" to mapOf(
            "ar" to "تسجيل الخروج",
            "en" to "Logout"
        )
    )
}

object StringsFAQ {
    val strings = mapOf(
        "help_FAQ" to mapOf(
            "ar" to "(FAQ) الأسئلة الشائعة",
            "en" to "(FAQ)"
        ),

        "faq_1_q" to mapOf(
            "ar" to "ما الهدف من المنصة؟",
            "en" to "What is the purpose of the platform?"
        ),
        "faq_1_a" to mapOf(
            "ar" to "المنصة تهدف إلى تسهيل إدارة الإعلانات والتسويق الإلكتروني من مكان واحد، حيث يمكنك إنشاء حملات على جميع المنصات الكبرى، طلب خدمات التفاعل، وتصميم المواقع الإلكترونية بسهولة واحترافية.",
            "en" to "The platform aims to simplify ad management and digital marketing in one place, allowing you to create campaigns across major platforms, request engagement services, and design websites easily and professionally."
        ),

        "faq_2_q" to mapOf(
            "ar" to "هل المنصة تعمل على الجوال والكمبيوتر؟",
            "en" to "Does the platform work on mobile and desktop?"
        ),
        "faq_2_a" to mapOf(
            "ar" to "نعم، المنصة مصممة لتعمل بكفاءة على الهاتف والكمبيوتر عبر تطبيق أو المتصفح.",
            "en" to "Yes, the platform is designed to work efficiently on both mobile and desktop via an app or browser."
        ),

        "faq_3_q" to mapOf(
            "ar" to "كيف يمكنني شحن المحفظة؟",
            "en" to "How can I top up my wallet?"
        ),
        "faq_3_a" to mapOf(
            "ar" to "يمكنك شحن المحفظة باستخدام بطاقة بنكية، تحويل بنكي، أو طرق دفع إلكترونية حسب البلد. يتم استخدام رصيد المحفظة تلقائيًا عند تنفيذ أي طلب.",
            "en" to "You can top up your wallet using a bank card, bank transfer, or electronic payment methods depending on your country. The wallet balance is automatically used when making any request."
        ),

        "faq_4_q" to mapOf(
            "ar" to "هل يمكن الدفع بالعملة المحلية؟",
            "en" to "Can I pay in local currency?"
        ),
        "faq_4_a" to mapOf(
            "ar" to "نعم، المنصة تدعم الدفع بجميع العملات المحلية. يتم تحويل المبلغ إلى العملة الأساسية داخل النظام تلقائيًا.",
            "en" to "Yes, the platform supports payments in all local currencies. The amount is automatically converted to the system's base currency."
        ),

        "faq_5_q" to mapOf(
            "ar" to "هل توجد ضرائب أو رسوم خفية؟",
            "en" to "Are there any hidden taxes or fees?"
        ),
        "faq_5_a" to mapOf(
            "ar" to "لا، جميع الحسابات معفية من الضرائب ولا توجد أي رسوم خفية على الإطلاق.",
            "en" to "No, all accounts are tax-free and there are absolutely no hidden fees."
        ),

        "faq_6_q" to mapOf(
            "ar" to "ما هو الحد الأدنى للإيداع؟",
            "en" to "What is the minimum deposit?"
        ),
        "faq_6_a" to mapOf(
            "ar" to "الحد الأدنى للإيداع يختلف حسب العملة، ولكن بشكل عام يمكنك البدء بإيداع بسيط لتجربة الخدمة.",
            "en" to "The minimum deposit varies depending on the currency, but generally, you can start with a small deposit to try the service."
        ),

        "faq_7_q" to mapOf(
            "ar" to "هل توجد تحليلات للإعلانات؟",
            "en" to "Are there analytics for ads?"
        ),
        "faq_7_a" to mapOf(
            "ar" to "داخل لوحة التحكم، ستجد قسم “تحليلات” يقدم لك تفاصيل دقيقة لكل إعلان، بما في ذلك عدد النقرات، مرات الظهور، التكلفة، ونسبة التحسين.",
            "en" to "Inside the dashboard, you will find an 'Analytics' section that provides detailed information for each ad, including clicks, impressions, cost, and optimization rate."
        ),

        "faq_8_q" to mapOf(
            "ar" to "هل يمكنني تعديل الإعلان بعد تنفيذه؟",
            "en" to "Can I edit the ad after execution?"
        ),
        "faq_8_a" to mapOf(
            "ar" to "في بعض المنصات مثل Google أو Meta، يمكن تعديل الإعلان في حالات معينة، ولكن بعض المنصات لا تسمح إلا بالإلغاء وإعادة إنشاء الإعلان.",
            "en" to "On some platforms like Google or Meta, ads can be edited in certain cases, but others only allow cancellation and re-creation."
        ),

        "faq_9_q" to mapOf("ar" to "كيف أتواصل مع الدعم؟", "en" to "How can I contact support?"),
        "faq_9_a" to mapOf(
            "ar" to "نعم، يمكنك التواصل مع مشرف المنصة المختص من خلال الشات الداخلي لحل أي مشكلة أو استفسار.",
            "en" to "Yes, you can contact the assigned platform supervisor via internal chat to resolve any issue or inquiry."
        ),

        "faq_10_q" to mapOf("ar" to "من ينفذ الخدمات؟", "en" to "Who executes the services?"),
        "faq_10_a" to mapOf(
            "ar" to "جميع الخدمات يتم تنفيذها من خلال فريق مختص أو شركاء موثوقين ومعتمدين لضمان أعلى جودة في التنفيذ.",
            "en" to "All services are carried out by a specialized team or trusted and certified partners to ensure the highest quality of execution."
        ),

        "faq_11_q" to mapOf(
            "ar" to "هل يتم تحويل الطلب بين أكثر من شخص؟",
            "en" to "Is the request transferred between multiple people?"
        ),
        "faq_11_a" to mapOf(
            "ar" to "لا، كل طلب يتم تعيينه لمشرف واحد لضمان سرعة الإنجاز والمتابعة الدقيقة.",
            "en" to "No, each request is assigned to a single supervisor to ensure quick execution and accurate follow-up."
        ),

        "faq_12_q" to mapOf("ar" to "كيف يتم تعيين الطلبات؟", "en" to "How are requests assigned?"),
        "faq_12_a" to mapOf(
            "ar" to "يتم التوجيه التلقائي بناءً على نوع المنصة أو الخدمة المختارة من قبل العميل لضمان التخصص في التعامل.",
            "en" to "Requests are automatically directed based on the platform or service type chosen by the client to ensure specialized handling."
        ),

        "faq_13_q" to mapOf("ar" to "هل يمكن حذف الحساب؟", "en" to "Can the account be deleted?"),
        "faq_13_a" to mapOf(
            "ar" to "نعم، يمكنك طلب حذف الحساب بشكل دائم من خلال إعدادات الحساب، وسيتم حذف جميع بياناتك خلال 7 أيام.",
            "en" to "Yes, you can request permanent account deletion through the account settings, and all your data will be deleted within 7 days."
        ),

        "faq_14_q" to mapOf(
            "ar" to "هل يمكن تشغيل أكثر من حملة؟",
            "en" to "Can I run more than one campaign?"
        ),
        "faq_14_a" to mapOf(
            "ar" to "نعم، يمكنك تشغيل عدة حملات إعلانية على منصات مختلفة بنفس الوقت ومتابعتها جميعًا من لوحة التحكم.",
            "en" to "Yes, you can run multiple ad campaigns on different platforms simultaneously and track them all from the dashboard."
        ),

        "faq_15_q" to mapOf(
            "ar" to "ما الفرق بين الحملات والتفاعلات؟",
            "en" to "What is the difference between campaigns and interactions?"
        ),
        "faq_15_a" to mapOf(
            "ar" to "الحملات الإعلانية تظهر مباشرة على المنصات، أما التفاعلات فهي خدمات سريعة لزيادة لايكات ومشاهدات وتعليقات على منشوراتك بدون الحاجة لحملة رسمية.",
            "en" to "Ad campaigns appear directly on platforms, while interactions are quick services to increase likes, views, and comments on your posts without requiring an official campaign."
        ),

        "faq_16_q" to mapOf(
            "ar" to "كيف أختار نوع الحملة؟",
            "en" to "How do I choose the campaign type?"
        ),
        "faq_16_a" to mapOf(
            "ar" to "بعد اختيار هدف الحملة، سيظهر لك أنواع الحملات المناسبة لكل منصة مع شرح مختصر لكل نوع لمساعدتك في اتخاذ القرار.",
            "en" to "After choosing the campaign goal, the suitable campaign types for each platform will appear with a brief description to help you decide."
        ),

        "faq_17_q" to mapOf(
            "ar" to "لا أملك رابط، ماذا أفعل؟",
            "en" to "I don’t have a link, what should I do?"
        ),
        "faq_17_a" to mapOf(
            "ar" to "نعم، يمكنك تفعيل خيار \"لا أملك رابطًا\" وسيقوم خبير من فريقنا بإنشاء صفحة أو فيديو أو رابط مناسب لحملتك مقابل رسوم إضافية.",
            "en" to "Yes, you can enable the 'I don’t have a link' option, and one of our experts will create a suitable page, video, or link for your campaign for an additional fee."
        ),

        "faq_18_q" to mapOf(
            "ar" to "ما حدود النصوص في الإعلانات؟",
            "en" to "What are the text limits in ads?"
        ),
        "faq_18_a" to mapOf(
            "ar" to "يختلف حسب المنصة، وستظهر لك الحدود (مثلاً: 30 حرف للعنوان في Google – 90 في Facebook...) أثناء إنشاء الإعلان.",
            "en" to "It varies by platform, and the limits will appear (e.g., 30 characters for title in Google – 90 in Facebook...) while creating the ad."
        ),

        "faq_19_q" to mapOf(
            "ar" to "هل سأحصل على تقارير تحليلية؟",
            "en" to "Will I receive analytical reports?"
        ),
        "faq_19_a" to mapOf(
            "ar" to "نعم، ستحصل على لوحة تحليلية تعرض عدد النقرات، مرات الظهور، الكلفة، نسبة التحسين (CTR) وغيرها من البيانات المهمة.",
            "en" to "Yes, you will receive an analytical dashboard showing clicks, impressions, cost, CTR, and other important data."
        ),

        "faq_20_q" to mapOf("ar" to "هل يمكنني إلغاء الإعلان؟", "en" to "Can I cancel the ad?"),
        "faq_20_a" to mapOf(
            "ar" to "إذا لم يتم تنفيذ الإعلان بعد، يمكنك إلغاؤه واسترداد المبلغ في المحفظة. بعد التنفيذ، لا يمكن الإلغاء.",
            "en" to "If the ad has not been executed yet, you can cancel it and get a refund in your wallet. After execution, cancellation is not possible."
        ),

        "faq_21_q" to mapOf(
            "ar" to "هل يتم خصم نسبة من الإيداع؟",
            "en" to "Is a percentage deducted from the deposit?"
        ),
        "faq_21_a" to mapOf(
            "ar" to "عند كل عملية إيداع، يتم خصم النسبة تلقائيًا حسب الخطة (Basic – Pro – Premium) ويتم عرض المبلغ النهائي قبل التأكيد.",
            "en" to "For each deposit, the percentage is automatically deducted based on the plan (Basic – Pro – Premium), and the final amount is shown before confirmation."
        ),

        "faq_22_q" to mapOf(
            "ar" to "ما مدة تنفيذ التفاعل؟",
            "en" to "What is the execution time for interactions?"
        ),
        "faq_22_a" to mapOf(
            "ar" to "تختلف مدة تنفيذ طلب التفاعل حسب المنصة والكمية، لكنها غالبًا ما تتم خلال دقائق إلى ساعات، ويمكنك تتبع الحالة من لوحة الطلبات.",
            "en" to "The execution time for interaction requests varies by platform and quantity, but usually completes within minutes to hours, and you can track the status from the orders dashboard."
        ),

        "faq_23_q" to mapOf(
            "ar" to "كيف أعرف حالة الطلب؟",
            "en" to "How do I know the status of my request?"
        ),
        "faq_23_a" to mapOf(
            "ar" to "ستتلقى إشعارًا داخل المنصة بالإضافة إلى تحديث حالة الطلب في لوحة التحكم (بانتظار – جاري التنفيذ – تم).",
            "en" to "You will receive a notification inside the platform along with status updates in the dashboard (Pending – In Progress – Completed)."
        ),

        "faq_24_q" to mapOf(
            "ar" to "هل تشمل خدمات المواقع الاستضافة والدومين؟",
            "en" to "Do website services include hosting and domain?"
        ),
        "faq_24_a" to mapOf(
            "ar" to "نعم، يتم تضمين الاستضافة والدومين بشكل تلقائي في خدمات تصميم المواقع.",
            "en" to "Yes, hosting and domain are automatically included in website design services."
        ),

        "faq_25_q" to mapOf(
            "ar" to "ووردبريس أم موقع مبرمج؟",
            "en" to "WordPress or Custom Coded Website?"
        ),
        "faq_25_a" to mapOf(
            "ar" to "ووردبريس أسرع وأرخص، مناسب للشركات الصغيرة. الموقع المبرمج خصيصًا يمنحك حرية كاملة في الوظائف والتصميم ويُستخدم غالبًا للمشاريع الكبيرة.",
            "en" to "WordPress is faster and cheaper, suitable for small businesses. A custom-coded website offers full flexibility in functions and design, typically used for large projects."
        ),

        "faq_26_q" to mapOf("ar" to "هل يمكنني تغيير خطتي؟", "en" to "Can I change my plan?"),
        "faq_26_a" to mapOf(
            "ar" to "نعم، يمكنك الترقية أو تغيير الخطة من لوحة التحكم في أي وقت، وسيتم تطبيق الخصومات الجديدة فورًا على الإيداعات المستقبلية.",
            "en" to "Yes, you can upgrade or change your plan from the dashboard at any time, and the new discounts will be applied immediately on future deposits."
        ),

        "faq_27_q" to mapOf("ar" to "هل المنصة آمنة؟", "en" to "Is the platform secure?"),
        "faq_27_a" to mapOf(
            "ar" to "نعم، نحن نستخدم تقنيات تشفير عالية ونوفر بيئة محمية لحماية بيانات العملاء والإعلانات.",
            "en" to "Yes, we use advanced encryption technologies and provide a secure environment to protect customer data and ads."
        ),

        "pause" to mapOf("ar" to "إيقاف", "en" to "Pause"),
        "remove" to mapOf("ar" to "حذف", "en" to "Remove"),
        "edit" to mapOf("ar" to "تعديل", "en" to "Edit"),
        "yes" to mapOf("ar" to "نعم", "en" to "Yes"),
        "no" to mapOf("ar" to "لا", "en" to "No")
    )
}

object StringsAuthProfile {
    val strings = mapOf(
        "edit_your_profile" to mapOf(
            "ar" to "تعديل الملف الشخصي",
            "en" to "Edit Your Profile"
        ),
        "plan_Ads" to mapOf(
            "ar" to "خطة الاعلانات",
            "en" to "Ads Plan"
        ),
        "no_internet" to mapOf(
            "ar" to "لا يوجد اتصال بالإنترنت",
            "en" to "No Internet Connection"
        ),
        "re_connecion" to mapOf(
            "ar" to "إعادة المحاولة",
            "en" to "Retry"
        ),

        // Sign Up
        "SIGN_UP_TITLE" to mapOf(
            "ar" to "إنشاء حساب جديد",
            "en" to "Create New Account"
        ),
        "FIRST_NAME" to mapOf("ar" to "الاسم الأول", "en" to "First Name"),
        "FIRST_NAME_ERROR" to mapOf(
            "ar" to "يرجى كتابة الاسم الأول",
            "en" to "Please enter your first name"
        ),
        "LAST_NAME" to mapOf("ar" to "اسم العائلة", "en" to "Last Name"),
        "LAST_NAME_ERROR" to mapOf(
            "ar" to "يرجى كتابة اسم العائلة",
            "en" to "Please enter your last name"
        ),
        "PHONE_NUMBER" to mapOf("ar" to "رقم الهاتف", "en" to "Phone Number"),
        "PHONE_NUMBER_ERROR" to mapOf(
            "ar" to "يرجى كتابة رقم الهاتف",
            "en" to "Please enter your phone number"
        ),
        "EMAIL" to mapOf("ar" to "البريد الإلكتروني", "en" to "Email"),
        "EMAIL_ERROR" to mapOf(
            "ar" to "يرجى كتابة البريد الإلكتروني",
            "en" to "Please enter your email"
        ),
        "PASSWORD" to mapOf("ar" to "كلمة المرور", "en" to "Password"),
        "PASSWORD_ERROR" to mapOf(
            "ar" to "يرجى كتابة كلمة المرور",
            "en" to "Please enter your password"
        ),
        "CONFIRM_PASSWORD" to mapOf("ar" to "تأكيد كلمة المرور", "en" to "Confirm Password"),
        "CONFIRM_PASSWORD_ERROR" to mapOf(
            "ar" to "كلمة المرور غير متطابقة",
            "en" to "Passwords do not match"
        ),
        "SIGN_UP_BTN" to mapOf("ar" to "إنشاء حساب جديد", "en" to "Sign Up"),

        // Notifications
        "NOTIFICATIONS_TITLE" to mapOf("ar" to "الإشعارات", "en" to "Notifications"),
        "NOTIFICATIONS_TITLE_LABEL" to mapOf("ar" to "العنوان: ", "en" to "Title: "),
        "NOTIFICATIONS_MESSAGE_LABEL" to mapOf("ar" to "الرسالة: ", "en" to "Message: "),
        "NOTIFICATIONS_TIME_LABEL" to mapOf("ar" to "وقت الإشعار: ", "en" to "Notification Time: "),

        // Forget Password
        "FORGET_TITLE" to mapOf("ar" to "نسيت كلمة المرور", "en" to "Forgot Password"),
        "FORGET_DESCRIPTION" to mapOf(
            "ar" to "من فضلك أدخل بريدك الإلكتروني لتلقي رابط إعادة تعيين كلمة المرور",
            "en" to "Please enter your email to receive a password reset link"
        ),
        "FORGET_BTN" to mapOf("ar" to "إعادة تعيين كلمة المرور", "en" to "Reset Password"),

        // Login
        "TITLE" to mapOf("ar" to "تسجيل الدخول", "en" to "Login"),
        "loginTxT" to mapOf("ar" to "تسجيل الدخول", "en" to "Login"),
        "SUBTITLE" to mapOf(
            "ar" to "الرجاء إدخال البريد الإلكتروني وكلمة المرور للاستمتاع بخدماتنا",
            "en" to "Please enter your email and password to enjoy our services"
        ),
        "REMEMBER_ME" to mapOf("ar" to "تذكرني", "en" to "Remember Me"),
        "FORGET_PASSWORD" to mapOf("ar" to "هل نسيت كلمة المرور؟", "en" to "Forgot Password?"),
        "LOGIN_SUCCESS" to mapOf("ar" to "تم تسجيل الدخول بنجاح", "en" to "Login successful"),
        "LOGIN_FAILED" to mapOf("ar" to "الإيميل غير مسجل", "en" to "Email not registered"),
        "SIGNUP" to mapOf("ar" to "إنشاء حساب جديد", "en" to "Sign Up"),

        // Sub Email
        "TITLE_Sub_Email" to mapOf(
            "ar" to "اضف ايميل اخر للتحكم في الحساب",
            "en" to "Add another email to manage the account"
        ),
        "SAVE_SUCCESS" to mapOf(
            "ar" to "تم حفظ التغييرات بنجاح",
            "en" to "Changes saved successfully"
        ),
        "SAVE_ERROR" to mapOf("ar" to "فشل في حفظ التغييرات", "en" to "Failed to save changes"),
        "SAVE_BTN" to mapOf("ar" to "حفظ التغييرات", "en" to "Save Changes"),
        "DELETE_SUCCESS" to mapOf("ar" to "تم الحذف بنجاح", "en" to "Deleted successfully"),
        "DELETE_ERROR" to mapOf("ar" to "فشل في الحذف", "en" to "Failed to delete"),
        "DELETE_BTN" to mapOf("ar" to "حذف هذا الايميل", "en" to "Delete this email"),
        "INVALID_EMAIL" to mapOf(
            "ar" to "يرجي كتابة بريد الكتروني صحيح",
            "en" to "Please enter a valid email"
        ),

        // Profile Edit
        "profile_edit_title" to mapOf("ar" to "تعديل الملف الشخصي", "en" to "Edit Profile"),
        "first_name" to mapOf("ar" to "الاسم الأول", "en" to "First Name"),
        "last_name" to mapOf("ar" to "اسم العائلة", "en" to "Last Name"),
        "email" to mapOf("ar" to "البريد الإلكتروني", "en" to "Email"),
        "phone_number" to mapOf("ar" to "رقم الهاتف", "en" to "Phone Number"),
        "phone_error" to mapOf(
            "ar" to "يرجي كتابة رقم الهاتف مع كود الدولة",
            "en" to "Please enter your phone number with country code"
        ),
        "password" to mapOf("ar" to "كلمة المرور", "en" to "Password"),
        "password_error" to mapOf(
            "ar" to "يرجي كتابة كلمة المرور",
            "en" to "Please enter your password"
        ),
        "save_changes" to mapOf("ar" to "حفظ التغييرات", "en" to "Save Changes"),
        "save_success" to mapOf(
            "ar" to "تم حفظ التغييرات بنجاح",
            "en" to "Changes saved successfully"
        ),
        "save_failed" to mapOf("ar" to "فشل في حفظ التغييرات", "en" to "Failed to save changes"),

        // Delete Account
        "delete_account" to mapOf("ar" to "حذف الحساب", "en" to "Delete Account"),
        "delete_account_confirm_title" to mapOf(
            "ar" to "تأكيد حذف الحساب",
            "en" to "Confirm Account Deletion"
        ),
        "delete_account_confirm_message" to mapOf(
            "ar" to "هل أنت متأكد أنك تريد حذف الحساب؟ لا يمكن التراجع عن هذا الإجراء.",
            "en" to "Are you sure you want to delete the account? This action cannot be undone."
        ),
        "delete_account_success" to mapOf(
            "ar" to "تم حذف المستخدم بنجاح",
            "en" to "User deleted successfully"
        ),
        "delete_account_failed" to mapOf(
            "ar" to "فشل حذف الحساب",
            "en" to "Failed to delete account"
        ),
        "confirm" to mapOf("ar" to "تأكيد", "en" to "Confirm"),
        "cancel" to mapOf("ar" to "إلغاء", "en" to "Cancel")
    )
}

object StringsWalletCampaign {
    val strings = mapOf(
        // Campaign actions
        "remove_campaign_title" to mapOf(
            "ar" to "حذف الحملة الإعلانية؟",
            "en" to "Delete Campaign?"
        ),
        "remove_campaign_message" to mapOf(
            "ar" to "هل أنت متأكد أنك تريد حذف هذه الحملة؟",
            "en" to "Are you sure you want to delete this campaign?"
        ),
        "pause_campaign_title" to mapOf(
            "ar" to "إيقاف الحملة الإعلانية؟",
            "en" to "Pause Campaign?"
        ),
        "pause_campaign_message" to mapOf(
            "ar" to "هل أنت متأكد أنك تريد إيقاف هذه الحملة؟",
            "en" to "Are you sure you want to pause this campaign?"
        ),
        "active_campaign_title" to mapOf(
            "ar" to "تشغيل الحملة الإعلانية؟",
            "en" to "Activate Campaign?"
        ),
        "active_campaign_message" to mapOf(
            "ar" to "هل أنت متأكد أنك تريد تشغيل هذه الحملة؟",
            "en" to "Are you sure you want to activate this campaign?"
        ),

        // Wallet
        "wallet_title" to mapOf("ar" to "كشف حساب مفصل", "en" to "Detailed Account Statement"),
        "total" to mapOf("ar" to "الإجمالي", "en" to "Total"),
        "time" to mapOf("ar" to "وقت العملية", "en" to "Time"),
        "amount" to mapOf("ar" to "المبلغ", "en" to "Amount"),
        "status" to mapOf("ar" to "الحالة", "en" to "Status"),
        "currency" to mapOf("ar" to "ج.م", "en" to "EGP"),

        // Calculator
        "calculate" to mapOf("ar" to "أحسب", "en" to "Calculate"),
        "title_calculate" to mapOf("ar" to "حاسبة سعر العملات", "en" to "Currency Rate Calculator"),
        "calculator" to mapOf("ar" to "حاسبة العملات", "en" to "Calculator"),

        // Deposit
        "deposit" to mapOf("ar" to "إضافة رصيد", "en" to "Deposit"),
        "account_statement" to mapOf("ar" to "كشف حساب مفصل", "en" to "Account Statement"),
        "wallet_support" to mapOf(
            "ar" to "للتواصل مع الدعم الخاص بمحفظتك",
            "en" to "Contact Wallet Support"
        ),

        // Complaints
        "complaints_title" to mapOf(
            "ar" to "الشكاوي والاقتراحات",
            "en" to "Complaints & Suggestions"
        ),
        "subject" to mapOf("ar" to "الموضوع", "en" to "Subject"),
        "message" to mapOf("ar" to "الرسالة", "en" to "Message"),
        "send" to mapOf("ar" to "إرسال", "en" to "Send"),
        "error_msg" to mapOf(
            "ar" to "يرجى كتابة موضوع ورسالة",
            "en" to "Please enter a subject and message"
        ),

        // Payment & Refund
        "Payment_Details" to mapOf("ar" to "تفاصيل الدفع", "en" to "Payment Details"),
        "Charge_Amount" to mapOf("ar" to "مبلغ الشحن", "en" to "Charge Amount"),
        "VAT" to mapOf("ar" to "ضريبة القيمة المضافة 0%", "en" to "VAT 0%"),
        "Note_Label" to mapOf("ar" to "ملاحظة", "en" to "Note"),
        "Refund_Policy" to mapOf(
            "ar" to "تقدر تسترد فلوسك كاملة في أي وقت طبقًا للشروط والأحكام",
            "en" to "You can get a full refund anytime according to terms & conditions"
        ),
        "refund_request" to mapOf("ar" to "طلب مرتجع", "en" to "Refund Request"),
        "available_refund_amount" to mapOf(
            "ar" to "المبلغ المتاح للإرجاع",
            "en" to "Available Refund Amount"
        ),
        "refund_note" to mapOf(
            "ar" to "يمكنك استرجاع الأموال التي تم شحنها فقط بدون كوبونات",
            "en" to "You can only refund deposited funds, not coupons"
        ),
        "admin_fee" to mapOf("ar" to "رسوم الإدارة (0%)", "en" to "Admin Fee (0%)"),
        "refund_amount_placeholder" to mapOf(
            "ar" to "المبلغ المطلوب استرداده",
            "en" to "Refund Amount"
        ),
        "refund_method" to mapOf("ar" to "طريقة الاسترداد", "en" to "Refund Method"),
        "wallet_cash" to mapOf("ar" to "محفظة الكاش", "en" to "Wallet Cash"),
        "instapay" to mapOf("ar" to "انستا باي", "en" to "Instapay"),
        "bank_transfer" to mapOf("ar" to "تحويل بنكي", "en" to "Bank Transfer"),
        "account_number" to mapOf("ar" to "رقم الحساب", "en" to "Account Number"),
        "refund_reason" to mapOf("ar" to "سبب الاسترداد", "en" to "Refund Reason"),
        "reason_service" to mapOf("ar" to "لم تعجبني الخدمة", "en" to "I didn’t like the service"),
        "reason_result" to mapOf("ar" to "النتائج لم تعجبني", "en" to "I didn’t like the results"),
        "reason_not_suitable" to mapOf(
            "ar" to "غير مناسب لعملي",
            "en" to "Not suitable for my business"
        ),
        "reason_stop" to mapOf("ar" to "أود التوقف لفترة", "en" to "I want to stop for a while"),
        "reason_mistake" to mapOf("ar" to "شحن عن طريق الخطأ", "en" to "Charged by mistake"),
        "reason_other" to mapOf("ar" to "أخرى", "en" to "Other"),
        "fill_all_fields" to mapOf(
            "ar" to "يرجى ملء جميع الحقول",
            "en" to "Please fill all fields"
        ),
        "amount_exceeds_balance" to mapOf(
            "ar" to "المبلغ المطلوب أكبر من المتاح في المحفظة بعد خصم الرسوم",
            "en" to "The requested amount exceeds available balance after fees"
        ),
        "refund_sent_success" to mapOf(
            "ar" to "تم إرسال طلب الاسترداد بنجاح",
            "en" to "Refund request sent successfully"
        ),
        "refund_error" to mapOf("ar" to "خطأ في إرسال الطلب", "en" to "Error sending request"),
        "send_request" to mapOf("ar" to "إرسال الطلب", "en" to "Send Request"),
        "Add_Balance" to mapOf("ar" to "إضافة رصيد", "en" to "Add Balance")
    )
}

object StringsServicesManagement {
    val strings = mapOf(
        // Deposit & Requests
        "No_Image_Selected" to mapOf("ar" to "لم يتم اختيار صورة", "en" to "No image selected"),
        "Min_Amount_200" to mapOf(
            "ar" to "الحد الأدنى للإيداع هو 200 ج.م",
            "en" to "Minimum deposit amount is 200 EGP"
        ),
        "Image_Required" to mapOf("ar" to "مطلوب صورة التحويل", "en" to "Transfer image required"),
        "Request_Sent_Success" to mapOf(
            "ar" to "تم إرسال طلبك بنجاح",
            "en" to "Your request has been sent successfully"
        ),
        "Request_Failed" to mapOf("ar" to "فشل في إرسال الطلب", "en" to "Failed to send request"),
        "Balance_Amount" to mapOf("ar" to "قيمة الرصيد", "en" to "Balance Amount"),
        "Enter_Amount" to mapOf("ar" to "ادخل المبلغ", "en" to "Enter amount"),
        "Charge_Value" to mapOf("ar" to "قيمة الشحن", "en" to "Charge Value"),
        "Note" to mapOf("ar" to "ملاحظة", "en" to "Note"),
        "Min_Balance_Note" to mapOf(
            "ar" to "الحد الأدنى للإيداع 200 ج.م",
            "en" to "Minimum deposit is 200 EGP"
        ),
        "Add_Transfer_Image" to mapOf("ar" to "إضافة صورة التحويل", "en" to "Add transfer image"),
        "Continue" to mapOf("ar" to "متابعة", "en" to "Continue"),
        "Deposit_methods" to mapOf("ar" to "طرق الايداع", "en" to "Deposit Methods"),

        // Services Management
        "manageServices" to mapOf(
            "ar" to "ادارة خدمات المتاجر والمواقع",
            "en" to "Manage Store & Website Services"
        ),
        "manageServicesSocial" to mapOf(
            "ar" to "ادارة خدمات السوشيال ميديا",
            "en" to "Manage Social Media Services"
        ),
        "noData" to mapOf("ar" to "لا توجد بيانات حالياً", "en" to "No data available"),
        "loading" to mapOf("ar" to "جاري التحميل...", "en" to "Loading..."),
        "status1" to mapOf("ar" to "الحالة: ", "en" to "Status: "),
        "statusPending" to mapOf(
            "ar" to "يرجي الانتظار سيتم معالجة طلبك في خلال 72 ساعة",
            "en" to "Please wait, your request will be processed within 72 hours"
        ),
        "service_done" to mapOf("ar" to "تم تنفيذ الخدمة", "en" to "Service completed"),
        "time1" to mapOf("ar" to "وقت العملية: ", "en" to "Time: "),
        "serviceType" to mapOf("ar" to "نوع الخدمة: ", "en" to "Service Type: "),

        // Website & App Forms
        "siteName" to mapOf("ar" to "اسم الموقع: ", "en" to "Website Name: "),
        "appName" to mapOf("ar" to "اسم التطبيق: ", "en" to "App Name: "),
        "price" to mapOf("ar" to "التكلفة: ", "en" to "Price: "),
        "location" to mapOf("ar" to "المدينة: ", "en" to "Location: "),
        "language" to mapOf("ar" to "اللغة: ", "en" to "Language: "),
        "businessField" to mapOf("ar" to "النشاط أو مجال الموقع: ", "en" to "Business Field: "),
        "description" to mapOf("ar" to "الوصف: ", "en" to "Description: "),
        "Responsive Headline" to mapOf("ar" to "عنوان متجاوب", "en" to "Responsive Headline"),
        "Responsive Description" to mapOf("ar" to "وصف متجاوب", "en" to "Responsive Description"),
        "Business Name" to mapOf("ar" to "اسم العمل", "en" to "Business Name"),
        "Display URL" to mapOf("ar" to "عنوان الرابط المعروض", "en" to "Display URL"),
        "Headline" to mapOf("ar" to "العناوين", "en" to "Headline"),
        "pageCount" to mapOf("ar" to "عدد الصفحات: ", "en" to "Number of Pages: "),
        "pageTitles" to mapOf("ar" to "عناوين الصفحات: ", "en" to "Page Titles: "),
        "socialLinks" to mapOf("ar" to "روابط السوشيال ميديا: ", "en" to "Social Media Links: "),
        "notes" to mapOf("ar" to "ملاحظات إضافية: ", "en" to "Additional Notes: "),
        "imageUrl" to mapOf("ar" to "رابط صورة توضيحية: ", "en" to "Image URL: "),
        "App URL" to mapOf("ar" to "رابط التطبيق", "en" to "App URL"),
        "Video URL" to mapOf("ar" to "رابط الفيديو", "en" to "Video URL"),
        "App ID" to mapOf("ar" to "معرف التطبيق", "en" to "App ID"),
        "referenceSite" to mapOf("ar" to "رابط موقع مشابه: ", "en" to "Reference Site: "),
        "hasDashboard" to mapOf("ar" to "هل يحتوي على لوحة تحكم؟: ", "en" to "Has Dashboard?: "),
        "devType" to mapOf("ar" to "نوع البرمجة: ", "en" to "Development Type: "),
        "appType" to mapOf("ar" to "نوع التطبيق: ", "en" to "App Type: "),
        "appDescription" to mapOf("ar" to "الوصف: ", "en" to "App Description: "),
        "platforms" to mapOf("ar" to "المنصة: ", "en" to "Platforms: "),
        "similarApps" to mapOf("ar" to "تطبيق مشابه: ", "en" to "Similar App: "),
        "whatsapp" to mapOf("ar" to "واتساب: ", "en" to "WhatsApp: "),
        "email1" to mapOf("ar" to "البريد الإلكتروني: ", "en" to "Email: "),
        "category" to mapOf("ar" to "المجال المستهدف: ", "en" to "Target Category: "),
        "deliverySpeed" to mapOf("ar" to "سرعة التسليم: ", "en" to "Delivery Speed: "),
        "url" to mapOf("ar" to "رابط الموقع: ", "en" to "Website URL: "),
        "siteUrl" to mapOf("ar" to "رابط الموقع: ", "en" to "Site URL: "),
        "contentType" to mapOf("ar" to "نوع المحتوي: ", "en" to "Content Type: "),
        "wordCount" to mapOf("ar" to "عدد الكلمات: ", "en" to "Word Count: "),
        "keywords" to mapOf("ar" to "الكلمات المفتاحية: ", "en" to "Keywords: "),
        "targetAudience" to mapOf("ar" to "الجمهور المستهدف: ", "en" to "Target Audience: "),
        "backLinkSalary" to mapOf("ar" to "التكلفة: ", "en" to "Backlink Price: "),
        "serviceLink" to mapOf("ar" to "رابط الخدمة: ", "en" to "Service Link: "),
        "totalSalary" to mapOf("ar" to "التكلفة الإجمالية: ", "en" to "Total Cost: "),
        "selectedBackLink" to mapOf("ar" to "نوع الباك لينك: ", "en" to "Selected Backlink: "),
        "cat_cleaning" to mapOf("en" to "Cleaning", "ar" to "تنظيف"),
        "cat_construction" to mapOf("en" to "Construction", "ar" to "إنشاءات"),
        "cat_pests" to mapOf("en" to "Pest Control", "ar" to "مكافحة الحشرات"),
        "cat_moving" to mapOf("en" to "Moving Services", "ar" to "خدمات نقل"),
        "cat_home_inspection" to mapOf("en" to "Home Inspection", "ar" to "فحص المنازل"),
        "cat_water_leak" to mapOf("en" to "Water Leak Detection", "ar" to "كشف تسربات المياه"),
        "cat_insulation" to mapOf("en" to "Insulation", "ar" to "عزل"),
        "cat_plumbing_electricity" to mapOf("en" to "Plumbing & Electricity", "ar" to "سباكة وكهرباء"),
        "cat_drain_cleaning" to mapOf("en" to "Drain Cleaning", "ar" to "تسليك مجاري"),
        "cat_clothes_belt" to mapOf("en" to "Clothes Belt", "ar" to "أحزمة ملابس"),
        "cat_swimwear" to mapOf("en" to "Swimwear", "ar" to "ملابس سباحة"),
        "cat_retro_clothes" to mapOf("en" to "Retro Clothes", "ar" to "ملابس ريترو"),
        "cat_organic_clothes" to mapOf("en" to "Organic Clothes", "ar" to "ملابس عضوية"),
        "cat_work_clothes" to mapOf("en" to "Work Clothes", "ar" to "ملابس عمل"),
        "cat_castro" to mapOf("en" to "Castro", "ar" to "كاسترو"),
        "cat_photo_clothes" to mapOf("en" to "Photo Clothes", "ar" to "ملابس تصوير"),
        "cat_pinup" to mapOf("en" to "Pinup Style", "ar" to "ستايل بين أب"),
        "cat_charlotte_russe" to mapOf("en" to "Charlotte Russe", "ar" to "شارلوت روس"),
        "cat_underwear" to mapOf("en" to "Underwear", "ar" to "ملابس داخلية"),
        "cat_hot_clothes" to mapOf("en" to "Hot Clothes", "ar" to "ملابس مثيرة"),
        "cat_exclusive_clothes" to mapOf("en" to "Exclusive Clothes", "ar" to "ملابس حصرية"),
        "cat_strategy_games" to mapOf("en" to "Strategy Games", "ar" to "ألعاب استراتيجية"),
        "cat_real_estate" to mapOf("en" to "Real Estate", "ar" to "عقارات"),
        "cat_hotels" to mapOf("en" to "Hotels", "ar" to "فنادق"),
        "cat_ads" to mapOf("en" to "Advertisements", "ar" to "إعلانات"),
        "cat_typing" to mapOf("en" to "Typing", "ar" to "كتابة"),
        "cat_loud_music" to mapOf("en" to "Loud Music", "ar" to "موسيقى صاخبة"),
        "cat_anime_movies" to mapOf("en" to "Anime Movies", "ar" to "أفلام أنمي"),
        "cat_heavy_metal" to mapOf("en" to "Heavy Metal", "ar" to "موسيقى ميتال"),
        "cat_coffee" to mapOf("en" to "Coffee", "ar" to "قهوة"),
        "cat_garret_retail" to mapOf("en" to "Garret Retail", "ar" to "جارّيت ريتيل"),
        "cat_sportswear_company" to mapOf("en" to "Sportswear Company", "ar" to "شركة ملابس رياضية"),
        "cat_hard_drives" to mapOf("en" to "Hard Drives", "ar" to "أقراص صلبة"),
        "cat_card_games" to mapOf("en" to "Card Games", "ar" to "ألعاب ورق"),
        "cat_puzzle_games" to mapOf("en" to "Puzzle Games", "ar" to "ألعاب ألغاز"),
        "cat_marriage" to mapOf("en" to "Marriage", "ar" to "زواج"),
        "cat_scooter" to mapOf("en" to "Scooters", "ar" to "سكوترات"),
        "cat_perfume" to mapOf("en" to "Perfume", "ar" to "عطور"),
        "cat_vegan" to mapOf("en" to "Vegan", "ar" to "نباتي"),
        "cat_bodybuilding" to mapOf("en" to "Bodybuilding", "ar" to "كمال أجسام"),
        "cat_electronics" to mapOf("en" to "Electronics", "ar" to "إلكترونيات"),
        "cat_juice" to mapOf("en" to "Juice", "ar" to "عصائر"),
        "cat_politics" to mapOf("en" to "Politics", "ar" to "سياسة"),
        "cat_economics" to mapOf("en" to "Economics", "ar" to "اقتصاد"),
        "cat_cooking" to mapOf("en" to "Cooking", "ar" to "طبخ"),
        "cat_design" to mapOf("en" to "Design", "ar" to "تصميم"),
        "cat_horror_movies" to mapOf("en" to "Horror Movies", "ar" to "أفلام رعب"),
        "cat_network_storage" to mapOf("en" to "Network Storage", "ar" to "تخزين شبكي"),
        "cat_law" to mapOf("en" to "Law", "ar" to "قانون"),
        "cat_sculpture" to mapOf("en" to "Sculpture", "ar" to "نحت"),
        "cat_pizza" to mapOf("en" to "Pizza", "ar" to "بيتزا"),
        "cat_dance" to mapOf("en" to "Dance", "ar" to "رقص"),
        "cat_free_software" to mapOf("en" to "Free Software", "ar" to "برامج مجانية"),
        "cat_beaches" to mapOf("en" to "Beaches", "ar" to "شواطئ"),
        "cat_marathon" to mapOf("en" to "Marathon", "ar" to "ماراثون"),
        "cat_tourism" to mapOf("en" to "Tourism", "ar" to "سياحة"),
        "cat_lakes" to mapOf("en" to "Lakes", "ar" to "بحيرات"),
        "cat_hair_products" to mapOf("en" to "Hair Products", "ar" to "منتجات شعر"),
        "cat_books" to mapOf("en" to "Books", "ar" to "كتب"),
        "cat_pet_food" to mapOf("en" to "Pet Food", "ar" to "طعام الحيوانات"),
        "cat_weight_training" to mapOf("en" to "Weight Training", "ar" to "تدريب بالأوزان"),
        "cat_online_banking" to mapOf("en" to "Online Banking", "ar" to "خدمات مصرفية إلكترونية"),
        "cat_browser_games" to mapOf("en" to "Browser Games", "ar" to "ألعاب متصفح"),
        "cat_bbq" to mapOf("en" to "Barbecue", "ar" to "شواء"),
        "cat_tea" to mapOf("en" to "Tea", "ar" to "شاي"),
        "cat_diy" to mapOf("en" to "DIY", "ar" to "افعلها بنفسك"),
        "cat_family" to mapOf("en" to "Family", "ar" to "عائلة"),
        "cat_indian_food" to mapOf("en" to "Indian Food", "ar" to "مأكولات هندية"),
        "cat_entrepreneurship" to mapOf("en" to "Entrepreneurship", "ar" to "ريادة أعمال"),
        "cat_skiing" to mapOf("en" to "Skiing", "ar" to "تزلج"),
        "cat_national_music" to mapOf("en" to "National Music", "ar" to "موسيقى وطنية"),
        "cat_golf" to mapOf("en" to "Golf", "ar" to "جولف"),
        "cat_sports" to mapOf("en" to "Sports", "ar" to "رياضة"),
        "site_desc" to mapOf("en" to "Site Description", "ar" to "وصف الموقع"),
        "page_note" to mapOf("en" to "Note: Please enter all required pages", "ar" to "ملاحظة: الرجاء إدخال جميع الصفحات المطلوبة"),
        "wordpress_page_count" to mapOf("en" to "Number of Pages", "ar" to "عدد الصفحات"),
        "wordpress_page_titles" to mapOf("en" to "Page Titles", "ar" to "عناوين الصفحات"),
        "languages" to mapOf("en" to "Languages Used", "ar" to "اللغات المستخدمة"),
        "location" to mapOf("en" to "Location", "ar" to "الموقع الجغرافي"),
        "has_dashboard" to mapOf("en" to "Has Dashboard?", "ar" to "هل يوجد لوحة تحكم؟"),
        "social_links_optional" to mapOf("en" to "Social Links (Optional)", "ar" to "روابط التواصل الاجتماعي (اختياري)"),
        "extra_notes" to mapOf("en" to "Extra Notes", "ar" to "ملاحظات إضافية"),
        "image_url_optional" to mapOf("en" to "Image URL (Optional)", "ar" to "رابط صورة (اختياري)"),
        "reference_site_optional" to mapOf("en" to "Reference Site (Optional)", "ar" to "موقع مرجعي (اختياري)"),
        "categories_search_title" to mapOf("en" to "Search Categories", "ar" to "أبحث عن الاهتمامات"),
        "categories_placeholder" to mapOf("en" to "Search in Categories...", "ar" to "أبحث في الاهتمامات...")
    )
}

object StringsSocialServices {
    val strings = mapOf(
        // Social Media Services
        "actionCount" to mapOf("ar" to "عدد التفاعل: ", "en" to "Action Count: "),
        "linkWebOrPost" to mapOf(
            "ar" to "لينك الموقع او البوست: ",
            "en" to "Website or Post Link: "
        ),
        "social_services_title" to mapOf(
            "ar" to "خدمات السوشيال ميديا",
            "en" to "Social Media Services"
        ),
        "increase_followers" to mapOf("ar" to "زيادة متابعين", "en" to "Increase Followers"),
        "increase_views" to mapOf("ar" to "زيادة مشاهدات", "en" to "Increase Views"),
        "increase_likes" to mapOf("ar" to "زيادة لايكات", "en" to "Increase Likes"),
        "increase_shares" to mapOf(
            "ar" to "زيادة شير / إعادة نشر",
            "en" to "Increase Shares / Reposts"
        ),
        "increase_subscribers" to mapOf(
            "ar" to "زيادة مشتركين يوتيوب",
            "en" to "Increase YouTube Subscribers"
        ),
        "increase_story_views" to mapOf(
            "ar" to "زيادة مشاهدات ستوري",
            "en" to "Increase Story Views"
        ),
        "increase_comments" to mapOf("ar" to "زيادة تعليقات", "en" to "Increase Comments"),
        "increase_google_reviews" to mapOf(
            "ar" to "زيادة تقييمات جوجل ماب",
            "en" to "Increase Google Map Reviews"
        ),
        "google_map_reviews" to mapOf("ar" to "تقييمات خرائط جوجل", "en" to "Google Map Reviews"),

        // Service Creation
        "create_ad_service" to mapOf(
            "ar" to "إنشاء إعلان لخدمات السوشيال ميديا لمنصة",
            "en" to "Create Ad for Social Media Service"
        ),
        "service_type" to mapOf("ar" to "نوع الخدمة المطلوبة", "en" to "Service Type"),
        "service_link" to mapOf("ar" to "لينك الخدمة", "en" to "Service Link"),
        "interaction_count" to mapOf("ar" to "عدد التفاعل", "en" to "Count"),
        "service_price" to mapOf("ar" to "سعر الخدمة", "en" to "Price"),
        "request_service" to mapOf("ar" to "طلب الخدمة", "en" to "Request Service"),
        "manage_services" to mapOf(
            "ar" to "إدارة خدمات السوشيال ميديا",
            "en" to "Manage Social Media Services"
        ),

        // Errors
        "error_select_service" to mapOf(
            "ar" to "يرجى اختيار نوع الخدمة",
            "en" to "Please select a service type"
        ),
        "error_enter_link" to mapOf(
            "ar" to "يرجى كتابة لينك الخدمة",
            "en" to "Please enter service link"
        ),
        "error_wallet_balance" to mapOf(
            "ar" to "سعر الإعلان أكبر من رصيد المحفظة",
            "en" to "Ad price exceeds wallet balance"
        ),
        "error_min_price" to mapOf("ar" to "أقل سعر هو 100", "en" to "Minimum price is 100"),
        "success_create" to mapOf(
            "ar" to "تم إنشاء الإعلان بنجاح بانتظار المراجعة",
            "en" to "Ad created successfully, pending review"
        ),
        "fail_create" to mapOf("ar" to "فشل إنشاء الإعلان: ", "en" to "Failed to create ad: "),

        // Content Writing
        "service_price1" to mapOf("ar" to "سعر الخدمة", "en" to "Service Price"),
        "content_type" to mapOf("ar" to "نوع المحتوى المطلوب", "en" to "Content Type"),
        "word_count" to mapOf("ar" to "عدد الكلمات المطلوبة", "en" to "Word Count"),
        "keywords1" to mapOf("ar" to "الكلمات المفتاحية الأساسية", "en" to "Main Keywords"),
        "content_language" to mapOf("ar" to "اللغة المطلوبة للمحتوى", "en" to "Content Language"),
        "target_audience" to mapOf("ar" to "الدولة أو الجمهور المستهدف", "en" to "Target Audience"),
        "site_url" to mapOf(
            "ar" to "رابط الموقع الحالي (اختياري)",
            "en" to "Current Site URL (Optional)"
        ),
        "notes1" to mapOf("ar" to "ملاحظات إضافية", "en" to "Additional Notes"),

        // Content Types
        "content_articles" to mapOf("ar" to "مقالات", "en" to "Articles"),
        "content_products" to mapOf("ar" to "وصف منتجات", "en" to "Product Descriptions"),
        "content_homepages" to mapOf("ar" to "صفحات رئيسية", "en" to "Homepages"),
        "content_blogs" to mapOf("ar" to "مدونات", "en" to "Blogs"),
        "content_other" to mapOf("ar" to "أخرى", "en" to "Other"),

        // Errors - Content
        "error_fill_required" to mapOf(
            "ar" to "يرجى تعبئة جميع الحقول المطلوبة",
            "en" to "Please fill all required fields"
        ),
        "error_min_words" to mapOf(
            "ar" to "اقل عدد كلمات هو 1000 كلمة",
            "en" to "Minimum word count is 1000 words"
        ),
        "error_no_balance" to mapOf(
            "ar" to "لا يوجد رصيد كافي في محفظتك يرجي الشحن",
            "en" to "Not enough balance, please recharge"
        ),
        "success_create1" to mapOf(
            "ar" to "تم انشاء الاعلان بنجاح بأنتظار المراجعة",
            "en" to "Ad created successfully, pending review"
        ),
        "visit_web_price_desc" to mapOf(
            "ar" to "السعر 1000جنية لكل 5000 زيارة بحد ادني 15000 زيارة وحد اقصي 400 الف زيارة لكل طلب",
            "en" to "Price 1000 EGP for every 5000 visits, minimum 15000 visits, maximum 400k per request"
        ),
        "gets_web_price_desc" to mapOf(
            "ar" to "نشر مقالات حصرية على مواقع خارجية لزيادة الزيارات، تحسين السيو، وبناء الروابط الخلفية.\n" +
                    "لتحسين ترتيب الموقع – زيادة الثقة – جذب عملاء جدد",
            "en" to "Publishing exclusive articles on external websites to increase traffic, improve SEO, and build backlinks.\n" +
                    "\n" +
                    "To improve website ranking – increase trust – attract new customers"
        ),
        "target_field" to mapOf(
            "ar" to "المجال المستهدف (ملابس - عقارات - تسويق - مجوهرات...)",
            "en" to "Target Field (Clothes - Real Estate - Marketing - Jewelry...)"
        ),
        "delivery_speed" to mapOf("ar" to "سرعة التسليم", "en" to "Delivery Speed"),
        "website_url" to mapOf(
            "ar" to "رابط الموقع أو الصفحة المستهدفة",
            "en" to "Website or Page URL"
        ),
        "extra_notes" to mapOf(
            "ar" to "ملاحظات إضافية (اختياري)",
            "en" to "Extra Notes (Optional)"
        ),

        // Errors - Visits
        "error_interaction_limit" to mapOf(
            "ar" to "الحد الادني من التفاعل هو 15000 زيارة والحد الاقصي 400 الف زيارة",
            "en" to "Minimum visits 15,000 and maximum 400,000"
        ),
        "error_not_enough_balance" to mapOf(
            "ar" to "لا يوجد رصيد كافي في محفظتك يرجي الشحن",
            "en" to "Not enough balance, please recharge"
        ),
        "success_ad_created" to mapOf(
            "ar" to "تم انشاء الاعلان بنجاح بأنتظار المراجعة",
            "en" to "Ad created successfully, pending review"
        ),

        // Delivery Speeds
        "speed_14_days" to mapOf("ar" to "14 يوم", "en" to "14 Days"),
        "speed_20_days" to mapOf("ar" to "20 يوم", "en" to "20 Days"),
        "speed_25_days" to mapOf("ar" to "25 يوم", "en" to "25 Days"),
        "speed_30_days" to mapOf("ar" to "30 يوم", "en" to "30 Days")
    )
}

object StringsServicesExtra {
    val strings = mapOf(
        // 🔹 Backlink Services
        "backlink_service_price" to mapOf("ar" to "سعر الخدمة", "en" to "Service Price"),
        "backlink_select_type" to mapOf(
            "ar" to "اختر نوع الباك لينك",
            "en" to "Select Backlink Type"
        ),
        "backlink_types_1" to mapOf(
            "ar" to "باك لينك متنوع WIKI - EDU - WEB2",
            "en" to "Mixed Backlink WIKI - EDU - WEB2"
        ),
        "backlink_types_2" to mapOf("ar" to "باك لينك دوفولو", "en" to "Dofollow Backlink"),
        "backlink_types_3" to mapOf(
            "ar" to "نشر موقعك في 800 منتدى + 500 رابط ويكي",
            "en" to "Submit your site to 800 forums + 500 wiki links"
        ),
        "backlink_types_4" to mapOf(
            "ar" to "روابط خلفية هرمية لتحسين موقعك",
            "en" to "Hierarchical backlinks to improve your site"
        ),
        "backlink_types_5" to mapOf(
            "ar" to "باك لينك دوفولو ذات جودة عالية",
            "en" to "High-quality Dofollow Backlink"
        ),
        "backlink_types_6" to mapOf(
            "ar" to "باك لينك من مواقع ويكي دوفولو",
            "en" to "Dofollow Wiki Backlink"
        ),
        "backlink_types_7" to mapOf(
            "ar" to "باك لينك دوفولو 900 + 100 تعليمي",
            "en" to "Dofollow Backlink 900 + 100 EDU"
        ),

        // Backlink Prices
        "backlink_price_1" to mapOf(
            "ar" to "الكمية 260 = السعر 1600 جنيه",
            "en" to "Quantity 260 = Price 1600 EGP"
        ),
        "backlink_price_2" to mapOf(
            "ar" to "الكمية 800 = السعر 2000 جنيه",
            "en" to "Quantity 800 = Price 2000 EGP"
        ),
        "backlink_price_3" to mapOf(
            "ar" to "الكمية 1300 = السعر 4600 جنيه",
            "en" to "Quantity 1300 = Price 4600 EGP"
        ),
        "backlink_price_4" to mapOf(
            "ar" to "الكمية 2050 = السعر 7500 جنيه",
            "en" to "Quantity 2050 = Price 7500 EGP"
        ),
        "backlink_price_5" to mapOf(
            "ar" to "الكمية 1000 = السعر 4700 جنيه",
            "en" to "Quantity 1000 = Price 4700 EGP"
        ),
        "backlink_price_6" to mapOf(
            "ar" to "الكمية 3000 = السعر 5450 جنيه",
            "en" to "Quantity 3000 = Price 5450 EGP"
        ),
        "backlink_price_7" to mapOf(
            "ar" to "الكمية 1000 = السعر 5500 جنيه",
            "en" to "Quantity 1000 = Price 5500 EGP"
        ),

        "backlink_website_link" to mapOf("ar" to "رابط الموقع", "en" to "Website Link"),
        "backlink_keywords" to mapOf(
            "ar" to "الكلمات المفتاحية المستهدفة",
            "en" to "Target Keywords"
        ),
        "backlink_extra_notes" to mapOf("ar" to "ملاحظات إضافية", "en" to "Additional Notes"),
        "backlink_error_fill_fields" to mapOf(
            "ar" to "يرجى تعبئة جميع الحقول المطلوبة",
            "en" to "Please fill all required fields"
        ),
        "backlink_error_not_enough_balance" to mapOf(
            "ar" to "لا يوجد رصيد كافي في محفظتك يرجي الشحن",
            "en" to "Not enough balance, please recharge"
        ),
        "backlink_success_created" to mapOf(
            "ar" to "تم انشاء الاعلان بنجاح بأنتظار المراجعة",
            "en" to "Ad created successfully, pending review"
        ),
        "backlink_request_service" to mapOf("ar" to "طلب الخدمة", "en" to "Request Service"),

        // 🔹 Mobile App Services
        "app_name" to mapOf("ar" to "اسم التطبيق", "en" to "App Name"),
        "app_type" to mapOf("ar" to "نوع التطبيق", "en" to "App Type"),
        "app_type_service" to mapOf("ar" to "خدمات", "en" to "Services"),
        "app_type_store" to mapOf("ar" to "متجر", "en" to "Store"),
        "app_type_social" to mapOf("ar" to "تواصل اجتماعي", "en" to "Social Media"),
        "app_type_innovative" to mapOf("ar" to "فكرة مبتكرة", "en" to "Innovative Idea"),
        "app_type_other" to mapOf("ar" to "أخرى", "en" to "Other"),

        "detailed_description" to mapOf(
            "ar" to "الوصف التفصيلي للتطبيق",
            "en" to "Detailed App Description"
        ),
        "target_platforms" to mapOf("ar" to "المنصات المستهدفة", "en" to "Target Platforms"),
        "platform_android" to mapOf("ar" to "أندرويد", "en" to "Android"),
        "platform_ios" to mapOf("ar" to "آيفون (iOS)", "en" to "iOS"),
        "platform_both" to mapOf("ar" to "الاثنين", "en" to "Both"),

        "need_dashboard" to mapOf(
            "ar" to "هل تحتاج لوحة تحكم للإدارة؟",
            "en" to "Need Admin Dashboard?"
        ),
        "target_city" to mapOf(
            "ar" to "المدينة أو الدولة المستهدفة",
            "en" to "Target City or Country"
        ),
        "reference_apps" to mapOf(
            "ar" to "روابط تطبيقات مشابهة (اختياري)",
            "en" to "Reference Apps (Optional)"
        ),
        "additional_notes" to mapOf("ar" to "ملاحظات إضافية", "en" to "Additional Notes"),

        "contact_message" to mapOf(
            "ar" to "اترك رقم تواصل واتساب او الايميل الخاص بك لارسال عرض السعر وفترة العمل التى يتم فيها انهاء التطبيق",
            "en" to "Leave your WhatsApp number or email to receive the price offer and timeline for app completion"
        ),
        "whatsapp_number" to mapOf("ar" to "رقم واتساب للتواصل", "en" to "WhatsApp Number"),
        "email_address" to mapOf("ar" to "البريد الإلكتروني للتواصل", "en" to "Contact Email"),

        "error_required_fields" to mapOf(
            "ar" to "يرجى تعبئة جميع الحقول المطلوبة",
            "en" to "Please fill all required fields"
        ),
        "order_service" to mapOf("ar" to "طلب الخدمة", "en" to "Order Service"),
        "status_pending" to mapOf("ar" to "قيد المراجعة", "en" to "Pending Review"),

        "service_type_mobile_app" to mapOf(
            "ar" to "تصميم تطبيقات",
            "en" to "Mobile App Development"
        ),
        "programming_type" to mapOf("ar" to "نوع البرمجة المطلوبة", "en" to "Programming Type"),
        "programming_php" to mapOf("ar" to "PHP", "en" to "PHP"),
        "programming_laravel" to mapOf("ar" to "Laravel", "en" to "Laravel"),
        "has_admin_panel" to mapOf(
            "ar" to "هل يحتوي الموقع على لوحة تحكم؟",
            "en" to "Has Admin Panel?"
        )
    )
}

object StringsWebServices {
    val strings = mapOf(
        // 🟢 Custom Web Development
        "site_name" to mapOf("ar" to "اسم الموقع", "en" to "Site Name"),
        "business_field" to mapOf("ar" to "النشاط أو مجال الموقع", "en" to "Business Field"),
        "site_description" to mapOf("ar" to "وصف مختصر للموقع", "en" to "Short Site Description"),
        "pages_note" to mapOf(
            "ar" to "(بحد أقصى 12 صفحة أو منتج وسعر أي صفحة إضافية 150 جنيه والمنتج الإضافي 50 جنيه)",
            "en" to "(Up to 12 pages or products, extra page = 150 EGP, extra product = 50 EGP)"
        ),
        "page_count" to mapOf("ar" to "عدد الصفحات", "en" to "Page Count"),
        "page_titles" to mapOf(
            "ar" to "عناوين الصفحات (اختياري)",
            "en" to "Page Titles (Optional)"
        ),
        "languages" to mapOf("ar" to "اللغات المطلوبة", "en" to "Required Languages"),
        "social_links" to mapOf(
            "ar" to "روابط السوشيال ميديا (اختياري)",
            "en" to "Social Media Links (Optional)"
        ),
        "image_url" to mapOf(
            "ar" to "رابط صورة توضيحية (اختياري)",
            "en" to "Illustration Image URL (Optional)"
        ),
        "reference_site" to mapOf(
            "ar" to "رابط موقع مشابه (اختياري)",
            "en" to "Reference Website (Optional)"
        ),

        "service_type_custom_web" to mapOf(
            "ar" to "تصميم مواقع برمجة خاصة",
            "en" to "Custom Web Development"
        ),
        "dialog_title" to mapOf(
            "ar" to "هل تريد تصميم مواقع برمجة خاصة",
            "en" to "Do you want Custom Web Development?"
        ),
        "dialog_message" to mapOf(
            "ar" to "✅ يشمل حتى 12 صفحة\n✅ برمجة مخصصة بالكامل حسب النشاط\n✅ تصميم فريد ومتجاوب\n✅ لوحة تحكم كاملة لإدارة المحتوى\n✅ دومين + استضافة مجانية للسنة الأولى\n✅ تحسين SEO تقني داخلي احترافي\n✅ نسخ احتياطي تلقائي منتظم\n✅ تسليم خلال 15–40 يوم عمل\n✅ الدعم الفني مجاني لمدة 30 يومًا بعد التسليم، ويُتاح تمديده بخطة صيانة شهرية\n✅ الأسعار شاملة كل شيء حتى التسليم النهائي، بدون أي رسوم خفية.\n🔹 الصفحات الإضافية: 400 جنيه لكل صفحة إضافية\n🔹 إضافات مثل تسجيل دخول، بوابات دفع، تعدد لغات، نظام عضويات: يتم تسعيرها حسب المتطلبات",
            "en" to "✅ Up to 12 pages\n✅ Fully custom coding based on your business\n✅ Unique & responsive design\n✅ Full admin panel for content management\n✅ Free domain + hosting for 1 year\n✅ Professional on-page SEO\n✅ Regular automated backups\n✅ Delivery within 15–40 working days\n✅ Free 30-day support after delivery, extendable with monthly maintenance plan\n✅ All-inclusive prices with no hidden fees.\n🔹 Extra pages: 400 EGP each\n🔹 Features like login, payment gateways, multi-language, memberships are priced separately"
        ),

        // 🟢 WordPress Websites
        "pages_note_wordpress" to mapOf(
            "ar" to "(بحد أقصى 12 صفحة أو منتج وسعر أي صفحة إضافية 150 جنيه والمنتج الإضافي 50 جنيه)",
            "en" to "(Up to 12 pages/products, extra page = 150 EGP, extra product = 50 EGP)"
        ),
        "service_type_wordpress" to mapOf(
            "ar" to "تصميم مواقع ووردبريس",
            "en" to "WordPress Websites"
        ),
        "dialog_title_wordpress" to mapOf(
            "ar" to "هل تريد تصميم مواقع ووردبريس",
            "en" to "Do you want WordPress Website?"
        ),
        "dialog_message_wordpress" to mapOf(
            "ar" to "✅ يشمل حتى 12 صفحة\n✅ تصميم متجاوب مع جميع الأجهزة\n✅ دومين + استضافة مجانية للسنة الأولى\n✅ ربط الموقع بوسائل التواصل الاجتماعي حسب الطلب\n✅ نموذج تواصل واتساب وهاتف وبريد إلكتروني\n✅ تحسين SEO تقني داخلي\n✅ نسخ احتياطي أسبوعي تلقائي\n✅ تسليم خلال 7–10 أيام عمل\n✅ الدعم الفني مجاني لمدة 30 يومًا بعد التسليم، ويُتاح تمديده بخطة صيانة شهرية\n✅ الأسعار شاملة كل شيء حتى التسليم النهائي، بدون أي رسوم خفية.\n🔹 الصفحات الإضافية: 250 جنيه لكل صفحة إضافية\n🔹 إضافة متجر إلكتروني أو نظام حجوزات: يبدأ من 4000 جنيه",
            "en" to "✅ Up to 12 pages\n✅ Responsive design for all devices\n✅ Free domain + hosting for 1 year\n✅ Social media integration as requested\n✅ Contact form (WhatsApp, phone, email)\n✅ On-page SEO optimization\n✅ Weekly automated backups\n✅ Delivery within 7–10 working days\n✅ Free 30-day support after delivery, extendable with monthly maintenance plan\n✅ All-inclusive prices with no hidden fees.\n🔹 Extra pages: 250 EGP each\n🔹 Adding e-commerce or booking system starts from 4000 EGP"
        ),
        "wordpress_dialog_title" to mapOf(
            "ar" to "هل تريد تصميم مواقع ووردبريس",
            "en" to "Do you want WordPress Website?"
        ),
        "wordpress_dialog_message" to mapOf(
            "ar" to "✅ يشمل حتى 12 صفحة\n✅ تصميم متجاوب مع جميع الأجهزة\n✅ دومين + استضافة مجانية للسنة الأولى\n✅ ربط الموقع بوسائل التواصل الاجتماعي حسب الطلب\n✅ نموذج تواصل واتساب وهاتف وبريد إلكتروني\n✅ تحسين SEO تقني داخلي\n✅ نسخ احتياطي أسبوعي تلقائي\n✅ تسليم خلال 7–10 أيام عمل\n✅ الدعم الفني مجاني لمدة 30 يومًا بعد التسليم، ويُتاح تمديده بخطة صيانة شهرية\n✅ الأسعار شاملة كل شيء حتى التسليم النهائي، بدون أي رسوم خفية.\n🔹 الصفحات الإضافية: 250 جنيه لكل صفحة إضافية\n🔹 إضافة متجر إلكتروني أو نظام حجوزات: يبدأ من 4000 جنيه",
            "en" to "✅ Up to 12 pages\n✅ Responsive design for all devices\n✅ Free domain + hosting for 1 year\n✅ Social media integration as requested\n✅ Contact form (WhatsApp, phone, email)\n✅ On-page SEO optimization\n✅ Weekly automated backups\n✅ Delivery within 7–10 working days\n✅ Free 30-day support after delivery, extendable with monthly maintenance plan\n✅ All-inclusive prices with no hidden fees.\n🔹 Extra pages: 250 EGP each\n🔹 Adding e-commerce or booking system starts from 4000 EGP"
        ),
        "wordpress_service_name" to mapOf(
            "ar" to "تصميم مواقع ووردبريس",
            "en" to "WordPress Design"
        ),
        "wordpress_site_name" to mapOf("ar" to "اسم الموقع", "en" to "Website Name"),
        "wordpress_business_field" to mapOf(
            "ar" to "النشاط أو مجال الموقع",
            "en" to "Business Field"
        ),
        "wordpress_description" to mapOf("ar" to "وصف مختصر للموقع", "en" to "Short Description"),
        "wordpress_pages_note" to mapOf(
            "ar" to "(بحد أقصى 12 صفحة أو منتج – الصفحة الإضافية 150 جنيه، المنتج الإضافي 50 جنيه)",
            "en" to "(Up to 12 pages/products – extra page 150 EGP, extra product 50 EGP)"
        ),
        "wordpress_page_count" to mapOf(
            "ar" to "عدد الصفحات أو المنتجات",
            "en" to "Number of Pages or Products"
        ),
        "wordpress_page_titles" to mapOf(
            "ar" to "عناوين الصفحات (اختياري)",
            "en" to "Page Titles (Optional)"
        ),
        "wordpress_languages" to mapOf(
            "ar" to "اللغات المطلوبة للموقع",
            "en" to "Required Languages"
        ),
        "wordpress_location" to mapOf(
            "ar" to "المدينة أو الدولة المستهدفة",
            "en" to "Target City or Country"
        ),
        "wordpress_social_links" to mapOf(
            "ar" to "روابط السوشيال ميديا (اختياري)",
            "en" to "Social Media Links (Optional)"
        ),
        "wordpress_image_url" to mapOf(
            "ar" to "رابط صورة توضيحية (اختياري)",
            "en" to "Image URL (Optional)"
        ),
        "wordpress_reference_site" to mapOf(
            "ar" to "رابط موقع مشابه (اختياري)",
            "en" to "Reference Site (Optional)"
        ),

        // 🟢 Ad Budget
        "ad_budget_title" to mapOf("ar" to "الميزانية الإعلانية", "en" to "Ad Budget"),
        "ad_budget_subtitle" to mapOf(
            "ar" to "حدد مدة الحملة والميزانية",
            "en" to "Set Campaign Duration and Budget"
        ),
        "ad_budget_tips" to mapOf(
            "ar" to "ملاحظة: الحد الأدنى للميزانية اليومية هو 200 جنيه",
            "en" to "Note: Minimum daily budget is 200 EGP"
        ),
        "ad_duration_label" to mapOf(
            "ar" to "مدة الحملة (بالأيام)",
            "en" to "Campaign Duration (Days)"
        ),
        "ad_budget_label" to mapOf("ar" to "إجمالي الميزانية", "en" to "Total Budget"),
        "ad_error_duration" to mapOf(
            "ar" to "يجب إدخال مدة صالحة للحملة",
            "en" to "Please enter a valid campaign duration"
        ),
        "ad_error_min_budget" to mapOf(
            "ar" to "الميزانية يجب ألا تقل عن المبلغ والمدة: ",
            "en" to "Budget must not be less than: "
        ),
        "ad_error_wallet" to mapOf(
            "ar" to "رصيدك غير كافي في المحفظة",
            "en" to "Insufficient wallet balance"
        ),

        // 🟢 Plans
        "plan_ads_title" to mapOf("ar" to "اختر خطة الإعلان", "en" to "Choose Ad Plan"),
        "plan_ads_subtitle" to mapOf("ar" to "اختر خطة الإعلان", "en" to "Choose Ad Plan"),
        "plan_save" to mapOf("ar" to "حفظ", "en" to "Save")
    )
}

object StringsAdPlans {
    val strings = mapOf(
        // 🟢 Plans - Basic
        "plan_basic_name" to mapOf(
            "ar" to "الخطة الأساسية — خطة البداية الذكية",
            "en" to "Basic Plan — Smart Start"
        ),
        "plan_basic_commission" to mapOf("ar" to "15%", "en" to "15%"),
        "plan_basic_response" to mapOf("ar" to "من ساعتين إلى 12 ساعة", "en" to "2 to 12 hours"),
        "plan_basic_webinar" to mapOf("ar" to "مرة كل 3 أشهر", "en" to "Once every 3 months"),
        "plan_basic_feature1" to mapOf(
            "ar" to "إدارة الحملات على جميع المنصات الإعلانية",
            "en" to "Manage campaigns on all ad platforms"
        ),
        "plan_basic_feature2" to mapOf(
            "ar" to "تحسين الأداء الأساسي للحملات",
            "en" to "Basic campaign performance optimization"
        ),
        "plan_basic_feature3" to mapOf(
            "ar" to "تقارير شهرية لكل منصة",
            "en" to "Monthly reports for each platform"
        ),
        "plan_basic_feature4" to mapOf(
            "ar" to "دعم فني عبر التذاكر والبريد الإلكتروني",
            "en" to "Support via tickets & email"
        ),
        "plan_basic_feature5" to mapOf(
            "ar" to "دعوة لحضور ندوة إلكترونية عامة (كل 3 أشهر)",
            "en" to "Invitation to public webinar (every 3 months)"
        ),
        "plan_basic_feature6" to mapOf(
            "ar" to "صفحات هبوط أو تصميمات إضافية",
            "en" to "Landing pages or extra designs"
        ),
        "plan_basic_feature7" to mapOf("ar" to "فيديوهات إعلانية", "en" to "Ad videos"),

        // 🟢 Plans - Advanced
        "plan_advanced_name" to mapOf(
            "ar" to "الخطة المتقدمة — خطة التفاعل السريع",
            "en" to "Advanced Plan — Fast Engagement"
        ),
        "plan_advanced_commission" to mapOf("ar" to "20%", "en" to "20%"),
        "plan_advanced_response" to mapOf("ar" to "من ساعة إلى 3 ساعات", "en" to "1 to 3 hours"),
        "plan_advanced_webinar" to mapOf("ar" to "مرة كل شهر", "en" to "Once every month"),
        "plan_advanced_feature1" to mapOf(
            "ar" to "إدارة الحملات على جميع المنصات الإعلانية",
            "en" to "Manage campaigns on all ad platforms"
        ),
        "plan_advanced_feature2" to mapOf(
            "ar" to "تحسينات متقدمة وتحليل شامل للأداء",
            "en" to "Advanced optimizations & detailed performance analysis"
        ),
        "plan_advanced_feature3" to mapOf(
            "ar" to "تصميم صفحة هبوط واحدة عند الحاجة",
            "en" to "One landing page design when needed"
        ),
        "plan_advanced_feature4" to mapOf(
            "ar" to "فيديو دعائي بسيط أو مونتاج حسب الطلب",
            "en" to "Simple promo video or editing"
        ),
        "plan_advanced_feature5" to mapOf(
            "ar" to "تقارير أسبوعية مفصلة",
            "en" to "Weekly detailed reports"
        ),
        "plan_advanced_feature6" to mapOf(
            "ar" to "دعم فني سريع عبر الشات والمكالمات",
            "en" to "Fast support via chat & calls"
        ),
        "plan_advanced_feature7" to mapOf(
            "ar" to "دعوة لحضور ندوات إلكترونية حصرية (كل شهر)",
            "en" to "Invitation to exclusive webinars (monthly)"
        ),

        // 🟢 Plan General
        "plan_commission" to mapOf("ar" to "💰 العمولة: ", "en" to "💰 Commission: "),
        "plan_response_time" to mapOf("ar" to "⏰ زمن الاستجابة: ", "en" to "⏰ Response Time: "),

        // 🟢 Ad Targeting
        "ad_targeting_title" to mapOf("ar" to "الاهتمامات", "en" to "Interests"),
        "ad_targeting_subtitle" to mapOf(
            "ar" to "اتركه فارغاً وسيتم اضافة الفئات المستهدفة من خبراء الشركة",
            "en" to "Leave it empty and targeting will be handled by experts"
        ),
        "ad_targeting_notes_title" to mapOf("ar" to "ملاحظات:", "en" to "Notes:"),
        "ad_targeting_note1" to mapOf(
            "ar" to "1- يفضل ان يكون الاهتمامات والسلوك والحالة الديموجرافية من 5 الى 7 اختيارات كحد اقصى لهم",
            "en" to "1- Recommended 5–7 choices max for interests, behavior, demographics"
        ),
        "ad_targeting_note2" to mapOf(
            "ar" to "2- اذا لم تعرف ماذا تختار اتركه فارغاً وسيتم الاضافة من الخبراء بالادارة",
            "en" to "2- If unsure, leave it empty and experts will add it"
        ),

        "searchInterestsTitle" to mapOf("ar" to "ابحث عن الاهتمامات", "en" to "Search Interests"),
        "searchInterestsPlaceholder" to mapOf(
            "ar" to "ادخل اهتماماتك هنا...",
            "en" to "Enter your interests here..."
        ),

        // 🟢 Categories (Example few, rest can be added similarly)
        "categoryCleaning" to mapOf("ar" to "خدمات تنظيف", "en" to "Cleaning Services"),
        "categoryConstruction" to mapOf(
            "ar" to "خدمات مقاولات وترميم",
            "en" to "Construction & Renovation"
        ),
        "categoryPestControl" to mapOf("ar" to "خدمات حشرات", "en" to "Pest Control"),
        "categoryFurnitureMoving" to mapOf("ar" to "خدمات نقل اثاث", "en" to "Furniture Moving"),
        "categoryHomeInspection" to mapOf("ar" to "خدمات فحص المنازل", "en" to "Home Inspection"),
        "categoryWaterLeak" to mapOf(
            "ar" to "خدمات كشف تسربات المياه",
            "en" to "Water Leak Detection"
        ),
        "categoryInsulation" to mapOf("ar" to "خدمات العزل", "en" to "Insulation Services"),
        "categoryPlumbingElectric" to mapOf(
            "ar" to "خدمات السباكة - خدمات الكهرباء",
            "en" to "Plumbing & Electrical"
        ),
        "categoryDrainage" to mapOf("ar" to "خدمات تسليك الصرف الصحي", "en" to "Drainage Services")
        // 🔵 باقي التصنيفات (Clothes, Games, Music, Food, etc.) ممكن نضيفها بنفس الشكل
    )
}

object StringsCategories {
    val strings = mapOf(
        // 🟢 Clothes
        "categoryClothesBelt" to mapOf("ar" to "حزام (ملابس)", "en" to "Clothes Belt"),
        "categorySwimwear" to mapOf("ar" to "ملابس سباحة رياضية", "en" to "Swimwear"),
        "categoryRemixClothes" to mapOf("ar" to "ملابس ريمكس", "en" to "Remix Clothes"),
        "categoryOrganicClothes" to mapOf("ar" to "ملابس عضوية", "en" to "Organic Clothes"),
        "categoryWorkClothes" to mapOf("ar" to "ملابس العمل", "en" to "Work Clothes"),
        "categoryCastro" to mapOf("ar" to "كاسترو (ملابس)", "en" to "Castro Clothes"),
        "categoryPhotoClothes" to mapOf("ar" to "ملابس الصور", "en" to "Photo Clothes"),
        "categoryPinup" to mapOf("ar" to "ملابس Pinup", "en" to "Pinup Clothes"),
        "categoryCharlotte" to mapOf("ar" to "شارلوت روس (تجزئة ملابس)", "en" to "Charlotte Russe"),
        "categoryUnderwear" to mapOf("ar" to "ملابس داخلية", "en" to "Underwear"),
        "categoryHotClothes" to mapOf("ar" to "ملابس ساخنة", "en" to "Hot Clothes"),
        "categoryExclusiveClothes" to mapOf("ar" to "ملابس حصرية", "en" to "Exclusive Clothes"),

        // 🟢 Games
        "categoryStrategyGames" to mapOf("ar" to "العاب استراتيجية", "en" to "Strategy Games"),
        "categoryCardGames" to mapOf("ar" to "ألعاب ورق", "en" to "Card Games"),
        "categoryPuzzleGames" to mapOf("ar" to "ألعاب ألغاز", "en" to "Puzzle Games"),
        "categoryRPG" to mapOf("ar" to "ألعاب RPG", "en" to "RPG Games"),
        "categoryRacingGames" to mapOf("ar" to "ألعاب سباق", "en" to "Racing Games"),
        "categorySimulationGames" to mapOf("ar" to "ألعاب محاكاة", "en" to "Simulation Games"),
        "categoryCasinoGames" to mapOf("ar" to "ألعاب كازينو", "en" to "Casino Games"),

        // 🟢 Movies & Theatre
        "categoryAnimeMovies" to mapOf("ar" to "افلام انمي", "en" to "Anime Movies"),
        "categoryHorrorMovies" to mapOf("ar" to "أفلام رعب", "en" to "Horror Movies"),
        "categoryDramaMovies" to mapOf("ar" to "أفلام دراما", "en" to "Drama Movies"),
        "categoryDocumentaries" to mapOf("ar" to "أفلام وثائقية", "en" to "Documentaries"),
        "categoryFrenchCuisine" to mapOf("ar" to "مطبخ فرنسي", "en" to "French Cuisine"),
        "categoryPlays" to mapOf("ar" to "مسرحيات", "en" to "Plays"),
        "categoryMusicalTheatre" to mapOf("ar" to "مسرح موسيقي", "en" to "Musical Theatre"),

        // 🟢 Music
        "categoryLoudMusic" to mapOf("ar" to "موسيقى صاخبة", "en" to "Loud Music"),
        "categoryHeavyMetal" to mapOf("ar" to "موسيقى هيڤي ميتال", "en" to "Heavy Metal"),
        "categoryNationalMusic" to mapOf("ar" to "موسيقى وطنية", "en" to "National Music"),
        "categoryDrums" to mapOf("ar" to "طبول", "en" to "Drums"),

        // 🟢 Business & Services
        "categoryRealEstate" to mapOf("ar" to "عقارات", "en" to "Real Estate"),
        "categoryHotels" to mapOf("ar" to "فنادق", "en" to "Hotels"),
        "categoryAdvertising" to mapOf("ar" to "اعلانات", "en" to "Advertising"),
        "categoryTyping" to mapOf("ar" to "كتابة", "en" to "Typing"),
        "categorySEO" to mapOf("ar" to "تحسين محركات البحث", "en" to "SEO"),
        "categoryOnlineAds" to mapOf("ar" to "اعلانات اونلاين", "en" to "Online Ads"),
        "categorySocialMediaMarketing" to mapOf(
            "ar" to "تسويق سوشيال ميديا",
            "en" to "Social Media Marketing"
        ),
        "categoryManagement" to mapOf("ar" to "إدارة", "en" to "Management"),
        "categoryBusiness" to mapOf("ar" to "أعمال", "en" to "Business"),
        "categoryInvestment" to mapOf("ar" to "استثمار", "en" to "Investment"),
        "categoryEntrepreneurship" to mapOf("ar" to "ريادة أعمال", "en" to "Entrepreneurship"),
        "categoryHosting" to mapOf("ar" to "استضافة مواقع", "en" to "Hosting"),

        // 🟢 Food & Drinks
        "categoryCoffee" to mapOf("ar" to "قهوة", "en" to "Coffee"),
        "categoryJuice" to mapOf("ar" to "عصير", "en" to "Juice"),
        "categoryPizza" to mapOf("ar" to "بيتزا", "en" to "Pizza"),
        "categoryBBQ" to mapOf("ar" to "شواء", "en" to "BBQ"),
        "categoryTea" to mapOf("ar" to "شاي", "en" to "Tea"),
        "categoryRecipes" to mapOf("ar" to "وصفات", "en" to "Recipes"),
        "categoryFastFood" to mapOf("ar" to "وجبات سريعة", "en" to "Fast Food"),
        "categoryVietnameseCuisine" to mapOf("ar" to "مطبخ فيتنامي", "en" to "Vietnamese Cuisine"),
        "categoryIndianCuisine" to mapOf("ar" to "مطبخ هندي", "en" to "Indian Cuisine"),

        // 🟢 Sports
        "categorySports" to mapOf("ar" to "رياضة", "en" to "Sports"),
        "categoryGolf" to mapOf("ar" to "جولف", "en" to "Golf"),
        "categoryBasketball" to mapOf("ar" to "كرة سلة", "en" to "Basketball"),
        "categoryAmericanFootball" to mapOf("ar" to "كرة قدم أمريكية", "en" to "American Football"),
        "categoryFitness" to mapOf("ar" to "لياقة", "en" to "Fitness"),
        "categoryBodybuilding" to mapOf("ar" to "كمال اجسام", "en" to "Bodybuilding"),
        "categoryWeightTraining" to mapOf("ar" to "تدريب بالأوزان", "en" to "Weight Training"),
        "categoryTennis" to mapOf("ar" to "تنس", "en" to "Tennis"),
        "categoryTriathlon" to mapOf("ar" to "ترياتلون", "en" to "Triathlon"),
        "categoryMarathon" to mapOf("ar" to "ماراثون", "en" to "Marathon"),

        // 🟢 Miscellaneous
        "categoryPerfume" to mapOf("ar" to "عطور", "en" to "Perfume"),
        "categoryMarriage" to mapOf("ar" to "زواج", "en" to "Marriage"),
        "categoryPolitics" to mapOf("ar" to "سياسة", "en" to "Politics"),
        "categoryEconomics" to mapOf("ar" to "اقتصاد", "en" to "Economics"),
        "categoryCooking" to mapOf("ar" to "طبخ", "en" to "Cooking"),
        "categoryDesign" to mapOf("ar" to "تصميم", "en" to "Design"),
        "categoryLaw" to mapOf("ar" to "قانون", "en" to "Law"),
        "categorySculpture" to mapOf("ar" to "نحت", "en" to "Sculpture"),
        "categoryBeaches" to mapOf("ar" to "شواطئ", "en" to "Beaches"),
        "categoryTourism" to mapOf("ar" to "سياحة", "en" to "Tourism"),
        "categoryLakes" to mapOf("ar" to "بحيرات", "en" to "Lakes"),
        "categoryNature" to mapOf("ar" to "طبيعة", "en" to "Nature"),
        "categoryFamily" to mapOf("ar" to "عائلة", "en" to "Family"),
        "categoryDIY" to mapOf("ar" to "اعمال يدوية", "en" to "DIY"),
        "categoryPetFood" to mapOf("ar" to "طعام حيوانات أليفة", "en" to "Pet Food"),
        "categoryHairProducts" to mapOf("ar" to "منتجات شعر", "en" to "Hair Products"),
        "categoryBooks" to mapOf("ar" to "كتب", "en" to "Books"),
        "categoryAppliances" to mapOf("ar" to "أجهزة منزلية", "en" to "Appliances"),
        "categoryShoes" to mapOf("ar" to "أحذية", "en" to "Shoes"),
        "categoryFashionAccessories" to mapOf("ar" to "اكسسوارات", "en" to "Fashion Accessories"),
        // 🟢 More Categories
        "categoryCharity" to mapOf("ar" to "أعمال خيرية", "en" to "Charity"),
        "categoryNonFiction" to mapOf("ar" to "كتب غير خيالية", "en" to "Non-Fiction Books"),
        "categoryActionGames" to mapOf("ar" to "ألعاب أكشن", "en" to "Action Games"),
        "categorySeafood" to mapOf("ar" to "مأكولات بحرية", "en" to "Seafood"),
        "categoryDiners" to mapOf("ar" to "مطاعم صغيرة", "en" to "Diners"),
        "categorySunglasses" to mapOf("ar" to "نظارات شمسية", "en" to "Sunglasses"),
        "categoryDancehall" to mapOf("ar" to "دانس هول", "en" to "Dancehall"),
        "categoryHealthProducts" to mapOf("ar" to "منتجات صحية", "en" to "Health Products"),
        "categoryShopping" to mapOf("ar" to "تسوق", "en" to "Shopping"),
        "categoryFashionDesign" to mapOf("ar" to "تصميم أزياء", "en" to "Fashion Design"),
        "categoryJewelry" to mapOf("ar" to "مجوهرات", "en" to "Jewelry"),
        "categorySportsGeneral" to mapOf("ar" to "رياضة عامة", "en" to "General Sports"),
        "categoryBlues" to mapOf("ar" to "موسيقى بلوز", "en" to "Blues"),
        "categoryHigherEducation" to mapOf("ar" to "تعليم عالي", "en" to "Higher Education"),
        "categoryRealityTV" to mapOf("ar" to "تلفزيون الواقع", "en" to "Reality TV"),
        "categoryFictionBooks" to mapOf("ar" to "كتب خيالية", "en" to "Fiction Books"),
        "categoryGPS" to mapOf("ar" to "أجهزة GPS", "en" to "GPS Devices"),
        "categoryMMORPG" to mapOf("ar" to "MMORPG", "en" to "MMORPG"),
        "categoryMiddleEasternCuisine" to mapOf(
            "ar" to "مطبخ شرق أوسطي",
            "en" to "Middle Eastern Cuisine"
        ),
        "categorySciFiMovies" to mapOf("ar" to "أفلام خيال علمي", "en" to "Sci-Fi Movies"),
        "categoryHandbags" to mapOf("ar" to "حقائب يد", "en" to "Handbags"),
        "categoryMagazines" to mapOf("ar" to "مجلات", "en" to "Magazines"),
        "categoryRomanceNovels" to mapOf("ar" to "روايات رومانسية", "en" to "Romance Novels"),
        "categoryInsurance" to mapOf("ar" to "تأمين", "en" to "Insurance"),
        "categoryVans" to mapOf("ar" to "فانات", "en" to "Vans"),
        "categoryDiscountStores" to mapOf("ar" to "متاجر خصم", "en" to "Discount Stores"),
        "categoryAirTravel" to mapOf("ar" to "سفر جوي", "en" to "Air Travel"),
        "categoryTelevisions" to mapOf("ar" to "تلفزيونات", "en" to "Televisions"),
        "categoryThrillerMovies" to mapOf("ar" to "أفلام إثارة", "en" to "Thriller Movies"),
        "categoryCruises" to mapOf("ar" to "رحلات بحرية", "en" to "Cruises"),
        "categoryHipHop" to mapOf("ar" to "هيب هوب", "en" to "Hip Hop"),
        "categoryMountainBiking" to mapOf("ar" to "دراجات جبلية", "en" to "Mountain Biking"),
        "categoryParenting" to mapOf("ar" to "أبوة وأمومة", "en" to "Parenting"),
        "categoryCarRental" to mapOf("ar" to "تأجير سيارات", "en" to "Car Rental"),
        "categoryTrucks" to mapOf("ar" to "شاحنات", "en" to "Trucks"),
        "categoryFishing" to mapOf("ar" to "صيد", "en" to "Fishing"),
        "categoryCrafts" to mapOf("ar" to "أشغال يدوية", "en" to "Crafts"),
        "categoryFootball" to mapOf("ar" to "كرة قدم", "en" to "Football"),
        "categorySoulMusic" to mapOf("ar" to "موسيقى سول", "en" to "Soul Music"),
        "categoryMusicFestivals" to mapOf("ar" to "مهرجانات موسيقية", "en" to "Music Festivals"),
        "categorySpanishCuisine" to mapOf("ar" to "مطبخ إسباني", "en" to "Spanish Cuisine"),
        "categoryComputerScreens" to mapOf("ar" to "شاشات كمبيوتر", "en" to "Computer Screens"),
        "categoryLatinCuisine" to mapOf("ar" to "مطبخ لاتيني", "en" to "Latin Cuisine"),
        "categoryGraphicDesign" to mapOf("ar" to "تصميم جرافيك", "en" to "Graphic Design"),
        "categoryItalianCuisine" to mapOf("ar" to "مطبخ إيطالي", "en" to "Italian Cuisine"),
        "categoryDesktops" to mapOf("ar" to "كمبيوتر مكتبي", "en" to "Desktops"),
        "categoryBoutiques" to mapOf("ar" to "بوتيكات", "en" to "Boutiques"),
        "categoryCafes" to mapOf("ar" to "مقاهي", "en" to "Cafes"),
        "categoryElectricCars" to mapOf("ar" to "سيارات كهربائية", "en" to "Electric Cars"),
        "categoryBoats" to mapOf("ar" to "قوارب", "en" to "Boats"),
        "categoryCandy" to mapOf("ar" to "حلويات", "en" to "Candy"),
        "categoryScience" to mapOf("ar" to "علوم", "en" to "Science"),
        "categoryBeauty" to mapOf("ar" to "جمال", "en" to "Beauty"),
        "categoryOrganicFood" to mapOf("ar" to "طعام عضوي", "en" to "Organic Food"),
        "categoryCosmetics" to mapOf("ar" to "مستحضرات تجميل", "en" to "Cosmetics"),
        "categoryAdventureTravel" to mapOf("ar" to "رحلات مغامرة", "en" to "Adventure Travel"),
        "categoryInteriorDesign" to mapOf("ar" to "تصميم داخلي", "en" to "Interior Design"),
        "categoryHolidays" to mapOf("ar" to "عطلات", "en" to "Holidays"),
        "categorySmallBusiness" to mapOf("ar" to "مشاريع صغيرة", "en" to "Small Business"),
        "categoryVolleyball" to mapOf("ar" to "كرة طائرة", "en" to "Volleyball"),
        "categoryClassicalMusic" to mapOf("ar" to "موسيقى كلاسيكية", "en" to "Classical Music"),
        "categoryTheatre" to mapOf("ar" to "مسرح", "en" to "Theatre"),
        "categoryMexicanCuisine" to mapOf("ar" to "مطبخ مكسيكي", "en" to "Mexican Cuisine"),
        "categoryParties" to mapOf("ar" to "حفلات", "en" to "Parties"),
        "categoryAviation" to mapOf("ar" to "طيران", "en" to "Aviation"),
        "categoryMobilePhones" to mapOf("ar" to "هواتف محمولة", "en" to "Mobile Phones"),
        "categorySurfing" to mapOf("ar" to "تصفح", "en" to "Surfing"),
        "categoryOutdoorRecreation" to mapOf("ar" to "أنشطة خارجية", "en" to "Outdoor Recreation"),
        "categoryFantasy" to mapOf("ar" to "خيال", "en" to "Fantasy"),
        "categoryMotherhood" to mapOf("ar" to "أمومة", "en" to "Motherhood"),
        "categorySinging" to mapOf("ar" to "غناء", "en" to "Singing"),
        "categoryReading" to mapOf("ar" to "قراءة", "en" to "Reading"),
        "categoryCamcorders" to mapOf("ar" to "كاميرات فيديو", "en" to "Camcorders"),
        "categoryMusic" to mapOf("ar" to "موسيقى", "en" to "Music"),
        "categoryGambling" to mapOf("ar" to "مقامرة", "en" to "Gambling"),
        "categoryOnlinePoker" to mapOf("ar" to "بوكر اونلاين", "en" to "Online Poker"),
        "categoryJapaneseCuisine" to mapOf("ar" to "مطبخ ياباني", "en" to "Japanese Cuisine"),
        "categoryTattoos" to mapOf("ar" to "وشوم", "en" to "Tattoos"),
        "categoryArtsMusic" to mapOf("ar" to "فن وموسيقى", "en" to "Arts & Music"),
        "categoryCoupons" to mapOf("ar" to "كوبونات", "en" to "Coupons"),
        "categoryGardens" to mapOf("ar" to "حدائق", "en" to "Gardens"),
        "categoryCommunityIssues" to mapOf("ar" to "قضايا مجتمعية", "en" to "Community Issues"),
        "categoryManga" to mapOf("ar" to "مانجا", "en" to "Manga"),
        "categoryCurrentEvents" to mapOf("ar" to "أحداث جارية", "en" to "Current Events"),
        "categoryEcoTourism" to mapOf("ar" to "سياحة بيئية", "en" to "Eco Tourism"),
        "categoryPersonalBanking" to mapOf(
            "ar" to "خدمات مصرفية شخصية",
            "en" to "Personal Banking"
        ),
        "categoryFPS" to mapOf("ar" to "ألعاب تصويب", "en" to "FPS Games"),
        "categoryInvestmentBanking" to mapOf(
            "ar" to "بنوك استثمارية",
            "en" to "Investment Banking"
        ),
        "categoryEBooks" to mapOf("ar" to "كتب الكترونية", "en" to "E-Books"),
        "categoryEmailMarketing" to mapOf("ar" to "تسويق عبر البريد", "en" to "Email Marketing"),
        "categoryBeautySalons" to mapOf("ar" to "صالونات تجميل", "en" to "Beauty Salons"),
        "categoryThaiCuisine" to mapOf("ar" to "مطبخ تايلاندي", "en" to "Thai Cuisine"),
        "categoryBaseball" to mapOf("ar" to "بيسبول", "en" to "Baseball"),
        "categorySmartphones" to mapOf("ar" to "هواتف ذكية", "en" to "Smartphones"),
        "categoryMountains" to mapOf("ar" to "جبال", "en" to "Mountains"),
        "categoryProjectors" to mapOf("ar" to "بروجكتور", "en" to "Projectors"),
        "categoryKidsGames" to mapOf("ar" to "ألعاب أطفال", "en" to "Kids Games"),
        "categorySales" to mapOf("ar" to "مبيعات", "en" to "Sales"),
        "categoryWebDevelopment" to mapOf("ar" to "تطوير ويب", "en" to "Web Development"),
        "categoryDrinks" to mapOf("ar" to "مشروبات", "en" to "Drinks"),
        "categoryGreekCuisine" to mapOf("ar" to "مطبخ يوناني", "en" to "Greek Cuisine"),
        "categoryYoga" to mapOf("ar" to "يوغا", "en" to "Yoga"),
        "categoryCameras" to mapOf("ar" to "كاميرات", "en" to "Cameras"),
        "categorySkiing" to mapOf("ar" to "تزلج", "en" to "Skiing"),
        "categoryDogs" to mapOf("ar" to "كلاب", "en" to "Dogs"),
        "categoryMusicVideos" to mapOf("ar" to "فيديوهات موسيقية", "en" to "Music Videos"),
        "categoryPopMusic" to mapOf("ar" to "بوب", "en" to "Pop Music"),
        "categoryKoreanCuisine" to mapOf("ar" to "مطبخ كوري", "en" to "Korean Cuisine"),
        "categoryDigitalMarketing" to mapOf("ar" to "تسويق رقمي", "en" to "Digital Marketing"),
        "categoryFurniture" to mapOf("ar" to "أثاث", "en" to "Furniture"),
        "categoryGameShows" to mapOf("ar" to "برامج مسابقات", "en" to "Game Shows"),
        "categoryAnimatedMovies" to mapOf("ar" to "أفلام انيميشن", "en" to "Animated Movies"),
        "categoryVehicles" to mapOf("ar" to "مركبات", "en" to "Vehicles"),
        "categoryVolunteering" to mapOf("ar" to "تطوع", "en" to "Volunteering"),
        "categoryMortgageLoans" to mapOf("ar" to "قروض عقارية", "en" to "Mortgage Loans"),
        "categoryPersonalFinance" to mapOf("ar" to "تمويل شخصي", "en" to "Personal Finance"),
        "categoryComputerProcessors" to mapOf(
            "ar" to "معالجات كمبيوتر",
            "en" to "Computer Processors"
        ),
        "categoryCarRacing" to mapOf("ar" to "سباق سيارات", "en" to "Car Racing"),
        "categoryJazz" to mapOf("ar" to "موسيقى جاز", "en" to "Jazz"),
        "categoryBars" to mapOf("ar" to "بارات", "en" to "Bars"),
        "categoryFish" to mapOf("ar" to "سمك", "en" to "Fish"),
        "categoryRnB" to mapOf("ar" to "آر اند بي", "en" to "RnB"),
        "categoryDishes" to mapOf("ar" to "أطباق", "en" to "Dishes"),
        "categoryDresses" to mapOf("ar" to "فساتين", "en" to "Dresses"),
        "categoryDanceMusic" to mapOf("ar" to "موسيقى رقص", "en" to "Dance Music"),
        "categoryFineArt" to mapOf("ar" to "فن تشكيلي", "en" to "Fine Art"),
        "categoryCars" to mapOf("ar" to "سيارات", "en" to "Cars"),
        "categoryTalkShows" to mapOf("ar" to "برامج حوارية", "en" to "Talk Shows"),
        "categoryTVShow" to mapOf("ar" to "برنامج تلفزيوني", "en" to "TV Show"),
        "categoryCollegeFootball" to mapOf("ar" to "كرة قدم جامعية", "en" to "College Football"),
        "categoryComedyMovies" to mapOf("ar" to "أفلام كوميدية", "en" to "Comedy Movies"),
        "categoryCats" to mapOf("ar" to "قطط", "en" to "Cats"),
        "categoryBollywoodMovies" to mapOf("ar" to "أفلام بوليوود", "en" to "Bollywood Movies"),
        "categoryActing" to mapOf("ar" to "تمثيل", "en" to "Acting"),
        "categoryNesd" to mapOf("ar" to "نسد", "en" to "Nesd")
    )
}

object StringsGenderAndLocation {
    val strings = mapOf(
        "title_gender_and_age" to mapOf("ar" to "النوع والعمر", "en" to "Gender & Age"),
        "choose_gender" to mapOf("ar" to "اختر النوع", "en" to "Choose Gender"),
        "choose_age" to mapOf("ar" to "اختر العمر", "en" to "Choose Age"),
        "age_from" to mapOf("ar" to "من", "en" to "From"),
        "age_to" to mapOf("ar" to "إلى", "en" to "To"),
        "error_gender_age" to mapOf(
            "ar" to "يرجى اختيار النوع وتحديد العمر بشكل صحيح",
            "en" to "Please select gender and set age correctly"
        ),
        "gender_men" to mapOf("ar" to "رجال", "en" to "Men"),
        "gender_women" to mapOf("ar" to "سيدات", "en" to "Women"),
        "gender_both" to mapOf("ar" to "رجال وسيدات", "en" to "Both"),
        "title_select_location" to mapOf(
            "ar" to "اختر مواقع استهداف اعلانك",
            "en" to "Select Your Ad Target Locations"
        ),
        "label_select_targeted_locations" to mapOf(
            "ar" to "اختر المواقع المستهدفة",
            "en" to "Select Targeted Locations"
        ),
        "button_clear_all" to mapOf("ar" to "مسح الكل", "en" to "Clear All"),
        "label_selected_countries_cities" to mapOf(
            "ar" to "الدول والمحافظات المختارة",
            "en" to "Selected Countries & Cities"
        ),
        "label_specific_areas" to mapOf("ar" to "المناطق المحددة", "en" to "Specific Areas"),
        "label_excluded_areas" to mapOf("ar" to "المناطق المستبعدة", "en" to "Excluded Areas"),
        "button_exclude_areas" to mapOf("ar" to "استبعاد مناطق", "en" to "Exclude Areas"),
        "error_select_country" to mapOf(
            "ar" to "من فضلك اختر الدولة",
            "en" to "Please select a country"
        ),
        "error_select_city" to mapOf(
            "ar" to "من فضلك اختر مدينة واحدة على الأقل",
            "en" to "Please select at least one city"
        ),
        "button_save" to mapOf("ar" to "حفظ", "en" to "Save"),
        "Egypt" to mapOf("ar" to "مصر", "en" to "Egypt"),
        "Cairo" to mapOf("ar" to "القاهرة", "en" to "Cairo"),
        "Giza" to mapOf("ar" to "الجيزة", "en" to "Giza"),
        "Alexandria" to mapOf("ar" to "الإسكندرية", "en" to "Alexandria"),
        "Port Said" to mapOf("ar" to "بورسعيد", "en" to "Port Said"),
        "Suez" to mapOf("ar" to "السويس", "en" to "Suez"),
        "Ismailia" to mapOf("ar" to "الإسماعيلية", "en" to "Ismailia"),
        "Damietta" to mapOf("ar" to "دمياط", "en" to "Damietta"),
        "Dakahlia" to mapOf("ar" to "الدقهلية", "en" to "Dakahlia"),
        "Sharqia" to mapOf("ar" to "الشرقية", "en" to "Sharqia"),
        "Gharbia" to mapOf("ar" to "الغربية", "en" to "Gharbia"),
        "Kafr El Sheikh" to mapOf("ar" to "كفر الشيخ", "en" to "Kafr El Sheikh"),
        "Menoufia" to mapOf("ar" to "المنوفية", "en" to "Menoufia"),
        "Beheira" to mapOf("ar" to "البحيرة", "en" to "Beheira"),
        "Fayoum" to mapOf("ar" to "الفيوم", "en" to "Fayoum"),
        "Beni Suef" to mapOf("ar" to "بني سويف", "en" to "Beni Suef"),
        "Minya" to mapOf("ar" to "المنيا", "en" to "Minya"),
        "Assiut" to mapOf("ar" to "أسيوط", "en" to "Assiut"),
        "Sohag" to mapOf("ar" to "سوهاج", "en" to "Sohag"),
        "Qena" to mapOf("ar" to "قنا", "en" to "Qena"),
        "Luxor" to mapOf("ar" to "الأقصر", "en" to "Luxor"),
        "Aswan" to mapOf("ar" to "أسوان", "en" to "Aswan"),
        "Yemen" to mapOf("ar" to "اليمن", "en" to "Yemen"),
        "Red Sea" to mapOf("ar" to "البحر الأحمر", "en" to "Red Sea"),
        "New Valley" to mapOf("ar" to "الوادي الجديد", "en" to "New Valley"),
        "Matrouh" to mapOf("ar" to "مطروح", "en" to "Matrouh"),
        "North Sinai" to mapOf("ar" to "شمال سيناء", "en" to "North Sinai"),
        "South Sinai" to mapOf("ar" to "جنوب سيناء", "en" to "South Sinai"),
        "Saudi Arabia" to mapOf("ar" to "السعودية", "en" to "Saudi Arabia"),
        "chinna" to mapOf("ar" to "الصين", "en" to "Chinna"),
        "Riyadh" to mapOf("ar" to "الرياض", "en" to "Riyadh"),
        "Jeddah" to mapOf("ar" to "جدة", "en" to "Jeddah"),
        "Mecca" to mapOf("ar" to "مكة المكرمة", "en" to "Mecca"),
        "Medina" to mapOf("ar" to "المدينة المنورة", "en" to "Medina"),
        "Dammam" to mapOf("ar" to "الدمام", "en" to "Dammam"),
        "Al Khobar" to mapOf("ar" to "الخبر", "en" to "Al Khobar"),
        "Taif" to mapOf("ar" to "الطائف", "en" to "Taif"),
        "Abha" to mapOf("ar" to "أبها", "en" to "Abha"),
        "Buraidah" to mapOf("ar" to "بريدة", "en" to "Buraidah"),
        "Tabuk" to mapOf("ar" to "تبوك", "en" to "Tabuk"),
        "Hail" to mapOf("ar" to "حائل", "en" to "Hail"),
        "Jazan" to mapOf("ar" to "جازان", "en" to "Jazan"),
        "Najran" to mapOf("ar" to "نجران", "en" to "Najran"),
        "Al Bahah" to mapOf("ar" to "الباحة", "en" to "Al Bahah"),
        "Sakaka" to mapOf("ar" to "سكاكا", "en" to "Sakaka"),
        "Arar" to mapOf("ar" to "عرعر", "en" to "Arar"),
        "United Arab Emirates" to mapOf("ar" to "الإمارات", "en" to "United Arab Emirates"),
        "Dubai" to mapOf("ar" to "دبي", "en" to "Dubai"),
        "Abu Dhabi" to mapOf("ar" to "أبو ظبي", "en" to "Abu Dhabi"),
        "Sharjah" to mapOf("ar" to "الشارقة", "en" to "Sharjah"),
        "Ajman" to mapOf("ar" to "عجمان", "en" to "Ajman"),
        "Fujairah" to mapOf("ar" to "الفجيرة", "en" to "Fujairah"),
        "Ras Al Khaimah" to mapOf("ar" to "رأس الخيمة", "en" to "Ras Al Khaimah"),
        "Umm Al Quwain" to mapOf("ar" to "أم القيوين", "en" to "Umm Al Quwain"),
        "France" to mapOf("ar" to "فرنسا", "en" to "France"),
        "Paris" to mapOf("ar" to "باريس", "en" to "Paris"),
        "Marseille" to mapOf("ar" to "مارسيليا", "en" to "Marseille"),
        "Lyon" to mapOf("ar" to "ليون", "en" to "Lyon"),
        "Toulouse" to mapOf("ar" to "تولوز", "en" to "Toulouse"),
        "Nice" to mapOf("ar" to "نيس", "en" to "Nice"),
        "Nantes" to mapOf("ar" to "نانت", "en" to "Nantes"),
        "Montpellier" to mapOf("ar" to "مونبلييه", "en" to "Montpellier"),
        "Strasbourg" to mapOf("ar" to "ستراسبورغ", "en" to "Strasbourg"),
        "Bordeaux" to mapOf("ar" to "بوردو", "en" to "Bordeaux"),
        "Lille" to mapOf("ar" to "ليل", "en" to "Lille"),
        "Rennes" to mapOf("ar" to "رين", "en" to "Rennes"),
        "Reims" to mapOf("ar" to "ريمس", "en" to "Reims"),
        "Le Havre" to mapOf("ar" to "لوهافر", "en" to "Le Havre"),
        "Saint-Étienne" to mapOf("ar" to "سانت إتيان", "en" to "Saint-Étienne"),
        "Toulon" to mapOf("ar" to "تولون", "en" to "Toulon"),
        "Grenoble" to mapOf("ar" to "غرينوبل", "en" to "Grenoble"),
        "Dijon" to mapOf("ar" to "ديجون", "en" to "Dijon"),
        "Angers" to mapOf("ar" to "أنجيه", "en" to "Angers"),
        "Nîmes" to mapOf("ar" to "نيم", "en" to "Nîmes"),
        "Villeurbanne" to mapOf("ar" to "فيلوربان", "en" to "Villeurbanne"),
        "Clermont-Ferrand" to mapOf("ar" to "كليرمون فيران", "en" to "Clermont-Ferrand"),
        "Le Mans" to mapOf("ar" to "لو مان", "en" to "Le Mans"),
        "Aix-en-Provence" to mapOf("ar" to "إكس أون بروفانس", "en" to "Aix-en-Provence"),
        "Brest" to mapOf("ar" to "بريست", "en" to "Brest"),
        "Limoges" to mapOf("ar" to "ليموج", "en" to "Limoges"),
        "Tours" to mapOf("ar" to "تور", "en" to "Tours"),
        "Amiens" to mapOf("ar" to "آميان", "en" to "Amiens"),
        "Annecy" to mapOf("ar" to "أنسي", "en" to "Annecy"),
        "Boulogne-Billancourt" to mapOf("ar" to "بولون بييانكور", "en" to "Boulogne-Billancourt"),
        "Metz" to mapOf("ar" to "متز", "en" to "Metz"),
        "Perpignan" to mapOf("ar" to "بيربينيا", "en" to "Perpignan"),
        "Orléans" to mapOf("ar" to "أورليان", "en" to "Orléans"),
        "Mulhouse" to mapOf("ar" to "مولوز", "en" to "Mulhouse"),
        "Rouen" to mapOf("ar" to "روان", "en" to "Rouen"),
        "Cannes" to mapOf("ar" to "كان", "en" to "Cannes"),
        "Nancy" to mapOf("ar" to "نانسي", "en" to "Nancy"),
        "Argenteuil" to mapOf("ar" to "آرجونتوي", "en" to "Argenteuil"),
        "Montreuil" to mapOf("ar" to "مونتروي", "en" to "Montreuil"),
        "Saint-Denis" to mapOf("ar" to "سان دوني", "en" to "Saint-Denis"),
        "Saint-Paul" to mapOf("ar" to "سان بول", "en" to "Saint-Paul"),
        "Versailles" to mapOf("ar" to "فرساي", "en" to "Versailles"),
        "Vitry-sur-Seine" to mapOf("ar" to "فيتري سور سين", "en" to "Vitry-sur-Seine"),
        "Créteil" to mapOf("ar" to "كريتاي", "en" to "Créteil"),
        "Colombes" to mapOf("ar" to "كولومب", "en" to "Colombes"),
        "Asnières-sur-Seine" to mapOf("ar" to "آسنيير", "en" to "Asnières-sur-Seine"),
        "Aulnay-sous-Bois" to mapOf("ar" to "أولنيه سو بوا", "en" to "Aulnay-sous-Bois"),
        "Saint-Maur-des-Fossés" to mapOf(
            "ar" to "سان مور دي فوسيه",
            "en" to "Saint-Maur-des-Fossés"
        ),
        "Besançon" to mapOf("ar" to "بيزانسون", "en" to "Besançon"),
        "Bouafle" to mapOf("ar" to "بوفاي", "en" to "Bouafle"),
        "Belfort" to mapOf("ar" to "بلفور", "en" to "Belfort"),
        "Chalon-sur-Saône" to mapOf("ar" to "شالون سور سون", "en" to "Chalon-sur-Saône"),
        "Chartres" to mapOf("ar" to "شارتر", "en" to "Chartres"),
        "Chambéry" to mapOf("ar" to "شامبيري", "en" to "Chambéry"),
        "Chalon-en-Champagne" to mapOf("ar" to "شالون أن شامبان", "en" to "Chalon-en-Champagne"),
        "Bourg" to mapOf("ar" to "بورج", "en" to "Bourg"),
        "Laval" to mapOf("ar" to "لافال", "en" to "Laval"),
        "Lorient" to mapOf("ar" to "لوريان", "en" to "Lorient"),
        "Castres" to mapOf("ar" to "كاستر", "en" to "Castres"),
        "Albi" to mapOf("ar" to "ألبي", "en" to "Albi"),
        "Ajaccio" to mapOf("ar" to "آجاكسيو", "en" to "Ajaccio"),
        "Pau" to mapOf("ar" to "باو", "en" to "Pau"),
        "Bayonne" to mapOf("ar" to "بايون", "en" to "Bayonne"),
        "Avignon" to mapOf("ar" to "أفينيون", "en" to "Avignon"),
        "Sète" to mapOf("ar" to "سيت", "en" to "Sète"),
        "Arles" to mapOf("ar" to "آرل", "en" to "Arles"),
        "Carcassonne" to mapOf("ar" to "كاركاسون", "en" to "Carcassonne"),
        "Montauban" to mapOf("ar" to "مونتوبان", "en" to "Montauban"),
        "Épinal" to mapOf("ar" to "إيبينال", "en" to "Épinal"),
        "Sarreguemines" to mapOf("ar" to "ساربورغ", "en" to "Sarreguemines"),
        "Narbonne" to mapOf("ar" to "ناربون", "en" to "Narbonne"),
        "Bouffay" to mapOf("ar" to "بوفيه", "en" to "Bouffay"),
        "Saint-Malo" to mapOf("ar" to "سان مالو", "en" to "Saint-Malo"),
        "La Rochelle" to mapOf("ar" to "لا روشيل", "en" to "La Rochelle"),
        "Châteauroux" to mapOf("ar" to "شاتورو", "en" to "Châteauroux"),
        "Mâcon" to mapOf("ar" to "معلبون سور سون", "en" to "Mâcon"),
        "Vannes" to mapOf("ar" to "فان", "en" to "Vannes"),
        "Saint-Brieuc" to mapOf("ar" to "سان بريوك", "en" to "Saint-Brieuc"),
        "Quimper" to mapOf("ar" to "كيمبير", "en" to "Quimper"),
        "Lannion" to mapOf("ar" to "لانيون", "en" to "Lannion"),
        "Valenciennes" to mapOf("ar" to "فالانسيان", "en" to "Valenciennes"),
        "Dunkerque" to mapOf("ar" to "دنكيرك", "en" to "Dunkerque"),
        "Calais" to mapOf("ar" to "كالاي", "en" to "Calais"),
        "Arras" to mapOf("ar" to "أراس", "en" to "Arras"),
        "Saint-Quentin" to mapOf("ar" to "سانت كوينتين", "en" to "Saint-Quentin"),
        "Soissons" to mapOf("ar" to "سواسون", "en" to "Soissons"),
        "Laon" to mapOf("ar" to "لاون", "en" to "Laon"),
        "Izmir" to mapOf("ar" to "إزمير", "en" to "Izmir"),
        "Kars" to mapOf("ar" to "قارص", "en" to "Kars"),
        "Kastamonu" to mapOf("ar" to "كاستامونو", "en" to "Kastamonu"),
        "Kayseri" to mapOf("ar" to "قيصري", "en" to "Kayseri"),
        "Kırklareli" to mapOf("ar" to "كيركلاريلي", "en" to "Kırklareli"),
        "Kırşehir" to mapOf("ar" to "قيرشهر", "en" to "Kırşehir"),
        "Kocaeli" to mapOf("ar" to "كوجالي", "en" to "Kocaeli"),
        "Konya" to mapOf("ar" to "قونيا", "en" to "Konya"),
        "Kütahya" to mapOf("ar" to "كوتاهيا", "en" to "Kütahya"),
        "Malatya" to mapOf("ar" to "مالاطيا", "en" to "Malatya"),
        "Manisa" to mapOf("ar" to "مانيسا", "en" to "Manisa"),
        "Kahramanmaraş" to mapOf("ar" to "كهرمان مرعش", "en" to "Kahramanmaraş"),
        "Mardin" to mapOf("ar" to "ماردين", "en" to "Mardin"),
        "Muğla" to mapOf("ar" to "موغلا", "en" to "Muğla"),
        "Muş" to mapOf("ar" to "موش", "en" to "Muş"),
        "Nevşehir" to mapOf("ar" to "نيفشهير", "en" to "Nevşehir"),
        "Niğde" to mapOf("ar" to "نيغدة", "en" to "Niğde"),
        "Ordu" to mapOf("ar" to "أوردو", "en" to "Ordu"),
        "Rize" to mapOf("ar" to "ريزا", "en" to "Rize"),
        "Sakarya" to mapOf("ar" to "ساكاريا", "en" to "Sakarya"),
        "Samsun" to mapOf("ar" to "سامسون", "en" to "Samsun"),
        "Siirt" to mapOf("ar" to "سيرت", "en" to "Siirt"),
        "Sinop" to mapOf("ar" to "سينوب", "en" to "Sinop"),
        "Sivas" to mapOf("ar" to "سيواس", "en" to "Sivas"),
        "Tekirdağ" to mapOf("ar" to "تكيرداغ", "en" to "Tekirdağ"),
        "Tokat" to mapOf("ar" to "طوقات", "en" to "Tokat"),
        "Trabzon" to mapOf("ar" to "طرابزون", "en" to "Trabzon"),
        "Tunceli" to mapOf("ar" to "تونجلي", "en" to "Tunceli"),
        "Uşak" to mapOf("ar" to "وشاك", "en" to "Uşak"),
        "Van" to mapOf("ar" to "فان", "en" to "Van"),
        "Yozgat" to mapOf("ar" to "يوزغات", "en" to "Yozgat"),
        "Zonguldak" to mapOf("ar" to "زونغولداك", "en" to "Zonguldak"),
        "Aksaray" to mapOf("ar" to "أكساراي", "en" to "Aksaray"),
        "Bayburt" to mapOf("ar" to "بايبورت", "en" to "Bayburt"),
        "Karabük" to mapOf("ar" to "قرة بوك", "en" to "Karabük"),
        "Kilis" to mapOf("ar" to "كيليس", "en" to "Kilis"),
        "Osmaniye" to mapOf("ar" to "عثمانية", "en" to "Osmaniye"),
        "Düzce" to mapOf("ar" to "دوزجه", "en" to "Düzce"),
        "Batman" to mapOf("ar" to "بطمَن", "en" to "Batman"),
        "Şırnak" to mapOf("ar" to "شرناق", "en" to "Şırnak"),
        "Iğdır" to mapOf("ar" to "إغدير", "en" to "Iğdır"),
        "Yalova" to mapOf("ar" to "يلوفا", "en" to "Yalova"),
        "Karaman" to mapOf("ar" to "قرة مان", "en" to "Karaman"),
        "Bartın" to mapOf("ar" to "بارطين", "en" to "Bartın"),
        "Ardahan" to mapOf("ar" to "أردهان", "en" to "Ardahan"),
        "Hakkari" to mapOf("ar" to "هاكاري", "en" to "Hakkari"),
        "United States" to mapOf("ar" to "الولايات المتحدة", "en" to "United States"),
        "Alabama" to mapOf("ar" to "ألاباما", "en" to "Alabama"),
        "Alaska" to mapOf("ar" to "ألاسكا", "en" to "Alaska"),
        "Arizona" to mapOf("ar" to "أريزونا", "en" to "Arizona"),
        "Arkansas" to mapOf("ar" to "أركنساس", "en" to "Arkansas"),
        "California" to mapOf("ar" to "كاليفورنيا", "en" to "California"),
        "Colorado" to mapOf("ar" to "كولورادو", "en" to "Colorado"),
        "Connecticut" to mapOf("ar" to "كونيتيكت", "en" to "Connecticut"),
        "Delaware" to mapOf("ar" to "ديلاوير", "en" to "Delaware"),
        "Florida" to mapOf("ar" to "فلوريدا", "en" to "Florida"),
        "Georgia" to mapOf("ar" to "جورجيا", "en" to "Georgia"),
        "Hawaii" to mapOf("ar" to "هاواي", "en" to "Hawaii"),
        "Idaho" to mapOf("ar" to "أيداهو", "en" to "Idaho"),
        "Illinois" to mapOf("ar" to "إلينوي", "en" to "Illinois"),
        "Indiana" to mapOf("ar" to "إنديانا", "en" to "Indiana"),
        "Iowa" to mapOf("ar" to "آيوا", "en" to "Iowa"),
        "Kansas" to mapOf("ar" to "كانساس", "en" to "Kansas"),
        "Kentucky" to mapOf("ar" to "كنتاكي", "en" to "Kentucky"),
        "Louisiana" to mapOf("ar" to "لويزيانا", "en" to "Louisiana"),
        "Maine" to mapOf("ar" to "مين", "en" to "Maine"),
        "Maryland" to mapOf("ar" to "ماريلاند", "en" to "Maryland"),
        "Massachusetts" to mapOf("ar" to "ماساتشوستس", "en" to "Massachusetts"),
        "Michigan" to mapOf("ar" to "ميشيغان", "en" to "Michigan"),
        "Minnesota" to mapOf("ar" to "مينيسوتا", "en" to "Minnesota"),
        "Mississippi" to mapOf("ar" to "ميسيسيبي", "en" to "Mississippi"),
        "Missouri" to mapOf("ar" to "ميزوري", "en" to "Missouri"),
        "Montana" to mapOf("ar" to "مونتانا", "en" to "Montana"),
        "Nebraska" to mapOf("ar" to "نبراسكا", "en" to "Nebraska"),
        "Nevada" to mapOf("ar" to "نيفادا", "en" to "Nevada"),
        "New Hampshire" to mapOf("ar" to "نيوهامبشير", "en" to "New Hampshire"),
        "New Jersey" to mapOf("ar" to "نيوجيرسي", "en" to "New Jersey"),
        "New Mexico" to mapOf("ar" to "نيو مكسيكو", "en" to "New Mexico"),
        "New York" to mapOf("ar" to "نيويورك", "en" to "New York"),
        "North Carolina" to mapOf("ar" to "كارولاينا الشمالية", "en" to "North Carolina"),
        "North Dakota" to mapOf("ar" to "داكوتا الشمالية", "en" to "North Dakota"),
        "Ohio" to mapOf("ar" to "أوهايو", "en" to "Ohio"),
        "Oklahoma" to mapOf("ar" to "أوكلاهوما", "en" to "Oklahoma"),
        "Oregon" to mapOf("ar" to "أوريغون", "en" to "Oregon"),
        "Pennsylvania" to mapOf("ar" to "بنسلفانيا", "en" to "Pennsylvania"),
        "Rhode Island" to mapOf("ar" to "رود آيلاند", "en" to "Rhode Island"),
        "South Carolina" to mapOf("ar" to "كارولاينا الجنوبية", "en" to "South Carolina"),
        "South Dakota" to mapOf("ar" to "داكوتا الجنوبية", "en" to "South Dakota"),
        "Tennessee" to mapOf("ar" to "تينيسي", "en" to "Tennessee"),
        "Texas" to mapOf("ar" to "تكساس", "en" to "Texas"),
        "Utah" to mapOf("ar" to "يوتا", "en" to "Utah"),
        "Vermont" to mapOf("ar" to "فيرمونت", "en" to "Vermont"),
        "Virginia" to mapOf("ar" to "فرجينيا", "en" to "Virginia"),
        "Washington" to mapOf("ar" to "واشنطن", "en" to "Washington"),
        "West Virginia" to mapOf("ar" to "فيرجينيا الغربية", "en" to "West Virginia"),
        "Wisconsin" to mapOf("ar" to "ويسكونسن", "en" to "Wisconsin"),
        "Wyoming" to mapOf("ar" to "وايومنغ", "en" to "Wyoming"),
        "Al Musaymir" to mapOf("ar" to "المسيمير", "en" to "Al Musaymir"),
        "Habil Jabr" to mapOf("ar" to "حبيل جبر", "en" to "Habil Jabr"),
        "Yafe'" to mapOf("ar" to "يافع", "en" to "Yafe'"),
        "Dhale'" to mapOf("ar" to "الضالع", "en" to "Dhale'"),
        "Jahaf" to mapOf("ar" to "جحاف", "en" to "Jahaf"),
        "Ash Shu'ayb" to mapOf("ar" to "الشعيب", "en" to "Ash Shu'ayb"),
        "Al Azariq" to mapOf("ar" to "الأزارق", "en" to "Al Azariq"),
        "Sa'dah" to mapOf("ar" to "صعدة", "en" to "Sa'dah"),
        "Manbah" to mapOf("ar" to "منبه", "en" to "Manbah"),
        "Ghamr" to mapOf("ar" to "غمر", "en" to "Ghamr"),
        "Kitaf" to mapOf("ar" to "كتاف", "en" to "Kitaf"),
        "Razih" to mapOf("ar" to "رازح", "en" to "Razih"),
        "Sahar" to mapOf("ar" to "سحار", "en" to "Sahar"),
        "Majz" to mapOf("ar" to "مجز", "en" to "Majz"),
        "As Safra" to mapOf("ar" to "الصفراء", "en" to "As Safra"),
        "Shada" to mapOf("ar" to "شدا", "en" to "Shada"),
        "Haidan" to mapOf("ar" to "حيدان", "en" to "Haidan"),
        "Amran" to mapOf("ar" to "عمران", "en" to "Amran"),
        "Khamir" to mapOf("ar" to "خمر", "en" to "Khamir"),
        "Dhibin" to mapOf("ar" to "ذيبين", "en" to "Dhibin"),
        "Haraf Sufyan" to mapOf("ar" to "حرف سفيان", "en" to "Haraf Sufyan"),
        "Al 'Usha" to mapOf("ar" to "العشة", "en" to "Al 'Usha"),
        "Thula" to mapOf("ar" to "ثلا", "en" to "Thula"),
        "Masur" to mapOf("ar" to "مسور", "en" to "Masur"),
        "Al Mahwit" to mapOf("ar" to "المحويت", "en" to "Al Mahwit"),
        "Al Khabt" to mapOf("ar" to "الخبت", "en" to "Al Khabt"),
        "Shibam Kawkaban" to mapOf("ar" to "شبام كوكبان", "en" to "Shibam Kawkaban"),
        "Malhan" to mapOf("ar" to "ملحان", "en" to "Malhan"),
        "Hafash" to mapOf("ar" to "حفاش", "en" to "Hafash"),
        "Ar Rajm" to mapOf("ar" to "الرجم", "en" to "Ar Rajm"),
        "Hajjah" to mapOf("ar" to "حجة", "en" to "Hajjah"),
        "Abs" to mapOf("ar" to "عبس", "en" to "Abs"),
        "Kushar" to mapOf("ar" to "كشر", "en" to "Kushar"),
        "Washhah" to mapOf("ar" to "وشحة", "en" to "Washhah"),
        "Al Miftah" to mapOf("ar" to "المفتاح", "en" to "Al Miftah"),
        "Al Mahrah" to mapOf("ar" to "المهرة", "en" to "Al Mahrah"),
        "Al Ghaydah" to mapOf("ar" to "الغيضة", "en" to "Al Ghaydah"),
        "Hof" to mapOf("ar" to "حوف", "en" to "Hof"),
        "Shahan" to mapOf("ar" to "شحن", "en" to "Shahan"),
        "Sihut" to mapOf("ar" to "سيحوت", "en" to "Sihut"),
        "Hasawin" to mapOf("ar" to "حصوين", "en" to "Hasawin"),
        "Al Masila" to mapOf("ar" to "المسيلة", "en" to "Al Masila"),
        "Socotra Archipelago" to mapOf("ar" to "أرخبيل سقطرى", "en" to "Socotra Archipelago"),
        "Hadibu" to mapOf("ar" to "حديبو", "en" to "Hadibu"),
        "Qulansiyah" to mapOf("ar" to "قلنسية", "en" to "Qulansiyah"),

        // Qatar
        "Qatar" to mapOf("ar" to "قطر", "en" to "Qatar"),
        "Doha" to mapOf("ar" to "الدوحة", "en" to "Doha"),
        "Al Rayyan" to mapOf("ar" to "الريان", "en" to "Al Rayyan"),
        "Al Wakrah" to mapOf("ar" to "الوكرة", "en" to "Al Wakrah"),
        "Al Khor" to mapOf("ar" to "الخور", "en" to "Al Khor"),
        "Al Shamal" to mapOf("ar" to "الشمال", "en" to "Al Shamal"),
        "Umm Salal" to mapOf("ar" to "أم صلال", "en" to "Umm Salal"),
        "Al Sheehaniya" to mapOf("ar" to "الشيحانية", "en" to "Al Sheehaniya"),
        "Al Thakhira" to mapOf("ar" to "الذخيرة", "en" to "Al Thakhira"),
        "Lusail" to mapOf("ar" to "لوسيل", "en" to "Lusail"),
        "Msheireb" to mapOf("ar" to "مشيرب", "en" to "Msheireb"),
        "Al Gharrafa" to mapOf("ar" to "الغرافة", "en" to "Al Gharrafa"),
        "Ain Khaled" to mapOf("ar" to "عين خالد", "en" to "Ain Khaled"),
        "Al Maamoura" to mapOf("ar" to "المعمورة", "en" to "Al Maamoura"),
        "Al Hilal" to mapOf("ar" to "الهلال", "en" to "Al Hilal"),
        "Abu Hamour" to mapOf("ar" to "أبو حمر", "en" to "Abu Hamour"),
        "Ad Dafna" to mapOf("ar" to "الدفنة", "en" to "Ad Dafna"),
        "The Pearl" to mapOf("ar" to "اللؤلؤة", "en" to "The Pearl"),
        "Al Markhiya" to mapOf("ar" to "المرخية", "en" to "Al Markhiya"),
        "Madinat Khalifa" to mapOf("ar" to "مدينة خليفة", "en" to "Madinat Khalifa"),

        // Kuwait
        "Kuwait" to mapOf("ar" to "الكويت", "en" to "Kuwait"),
        "Kuwait City" to mapOf("ar" to "مدينة الكويت", "en" to "Kuwait City"),
        "Dasma" to mapOf("ar" to "الدسمة", "en" to "Dasma"),
        "Daiya" to mapOf("ar" to "الدعية", "en" to "Daiya"),
        "Sharq" to mapOf("ar" to "شرق", "en" to "Sharq"),
        "Qibla" to mapOf("ar" to "قبلة", "en" to "Qibla"),
        "Mirqab" to mapOf("ar" to "المرقاب", "en" to "Mirqab"),
        "Salhiya" to mapOf("ar" to "الصالحية", "en" to "Salhiya"),
        "Bneid Al Gar" to mapOf("ar" to "بنيد القار", "en" to "Bneid Al Gar"),
        "Shuwaikh" to mapOf("ar" to "الشويخ", "en" to "Shuwaikh"),

        // South Africa
        "South Africa" to mapOf("ar" to "جنوب أفريقيا", "en" to "South Africa"),
        "Pretoria" to mapOf("ar" to "بريتوريا", "en" to "Pretoria"),
        "Cape Town" to mapOf("ar" to "كيب تاون", "en" to "Cape Town"),
        "Bloemfontein" to mapOf("ar" to "بلومفونتين", "en" to "Bloemfontein"),
        "Johannesburg" to mapOf("ar" to "جوهانسبرغ", "en" to "Johannesburg"),
        "Soweto" to mapOf("ar" to "سويتو", "en" to "Soweto"),
        "Durban" to mapOf("ar" to "ديربان", "en" to "Durban"),
        "East London" to mapOf("ar" to "إيست لندن", "en" to "East London"),
        "Port Elizabeth (Gqeberha)" to mapOf(
            "ar" to "بورت إليزابيث (غكبيرها)",
            "en" to "Port Elizabeth (Gqeberha)"
        ),
        "Morroco" to mapOf("ar" to "المغرب", "en" to "Morroco"),
        "Rabat" to mapOf("ar" to "الرباط", "en" to "Rabat"),
        "Casablanca" to mapOf("ar" to "الدار البيضاء", "en" to "Casablanca"),
        "Fes" to mapOf("ar" to "فاس", "en" to "Fes"),
        "Marrakech" to mapOf("ar" to "مراكش", "en" to "Marrakech"),
        "Tangier" to mapOf("ar" to "طنجة", "en" to "Tangier"),
        "Agadir" to mapOf("ar" to "أكادير", "en" to "Agadir"),
        "Tetouan" to mapOf("ar" to "تطوان", "en" to "Tetouan"),
        "Al Hoceima" to mapOf("ar" to "الحسيمة", "en" to "Al Hoceima"),
        "Ouezzane" to mapOf("ar" to "وزان", "en" to "Ouezzane"),
        "Nador" to mapOf("ar" to "الناظور", "en" to "Nador"),
        "Berkane" to mapOf("ar" to "بركان", "en" to "Berkane"),
        "Oujda" to mapOf("ar" to "وجدة", "en" to "Oujda"),
        "Khenifra" to mapOf("ar" to "خنيفرة", "en" to "Khenifra"),
        "Ifrane" to mapOf("ar" to "إفران", "en" to "Ifrane"),
        "Midelt" to mapOf("ar" to "ميدلت", "en" to "Midelt"),
        "Azrou" to mapOf("ar" to "أزرو", "en" to "Azrou"),
        "El Hajeb" to mapOf("ar" to "الحاجب", "en" to "El Hajeb"),
        "Beni Mellal" to mapOf("ar" to "بني ملال", "en" to "Beni Mellal"),
        "Khouribga" to mapOf("ar" to "خريبكة", "en" to "Khouribga"),
        "El Fquih Ben Salah" to mapOf("ar" to "الفقيه بن صالح", "en" to "El Fquih Ben Salah"),
        "Youssoufia" to mapOf("ar" to "اليوسفية", "en" to "Youssoufia"),
        "Essaouira" to mapOf("ar" to "الصويرة", "en" to "Essaouira"),
        "Ouarzazate" to mapOf("ar" to "ورزازات", "en" to "Ouarzazate"),
        "Rashidiya" to mapOf("ar" to "الرشيدية", "en" to "Rashidiya"),
        "Zagora" to mapOf("ar" to "زاكورة", "en" to "Zagora"),
        "El Jadida" to mapOf("ar" to "الجديدة", "en" to "El Jadida"),
        "Safi" to mapOf("ar" to "الصويرة", "en" to "Safi"),
        "Sidi Bennour" to mapOf("ar" to "سيدي بنور", "en" to "Sidi Bennour"),
        "Kenitra" to mapOf("ar" to "القنيطرة", "en" to "Kenitra"),
        "Mohammedia" to mapOf("ar" to "المحمدية", "en" to "Mohammedia"),
        "Sale" to mapOf("ar" to "سلا", "en" to "Sale"),
        "Temara" to mapOf("ar" to "تمارة", "en" to "Temara"),
        "Larache" to mapOf("ar" to "العرائش", "en" to "Larache"),
        "Ksar El Kebir" to mapOf("ar" to "القصر الكبير", "en" to "Ksar El Kebir"),
        "Laayoune" to mapOf("ar" to "العيون", "en" to "Laayoune"),
        "Smara" to mapOf("ar" to "سمارة", "en" to "Smara"),
        "Dakhla" to mapOf("ar" to "الداخلة", "en" to "Dakhla"),
        "Tan-Tan" to mapOf("ar" to "طانطان", "en" to "Tan-Tan"),
        "Guelmim" to mapOf("ar" to "كلميم", "en" to "Guelmim"),

        // Oman
        "Oman" to mapOf("ar" to "عمان", "en" to "Oman"),
        "Muscat" to mapOf("ar" to "مسقط", "en" to "Muscat"),
        "Salalah" to mapOf("ar" to "صلالة", "en" to "Salalah"),
        "Nizwa" to mapOf("ar" to "نزوى", "en" to "Nizwa"),
        "Sohar" to mapOf("ar" to "صحار", "en" to "Sohar"),
        "Sur" to mapOf("ar" to "صور", "en" to "Sur"),
        "Al Buraimi" to mapOf("ar" to "البريمي", "en" to "Al Buraimi"),
        "Rustaq" to mapOf("ar" to "الرستاق", "en" to "Rustaq"),
        "Bahla" to mapOf("ar" to "بهلاء", "en" to "Bahla"),
        "Ibra" to mapOf("ar" to "إبراء", "en" to "Ibra"),
        "Al Seeb" to mapOf("ar" to "السيب", "en" to "Al Seeb"),
        "Shinas" to mapOf("ar" to "شناص", "en" to "Shinas"),
        "Khasab" to mapOf("ar" to "خصب", "en" to "Khasab"),
        "Jalan Bani Bu Hassan" to mapOf("ar" to "جعلان بني بو حسن", "en" to "Jalan Bani Bu Hassan"),
        "Jalan Bani Bu Ali" to mapOf("ar" to "جعلان بني بو علي", "en" to "Jalan Bani Bu Ali"),
        "Al Mudhaibi" to mapOf("ar" to "المضيبي", "en" to "Al Mudhaibi"),
        "Al Kamil wal Wafi" to mapOf("ar" to "الكامل والوافي", "en" to "Al Kamil wal Wafi"),
        "Al Musannah" to mapOf("ar" to "المصنعة", "en" to "Al Musannah"),
        "Dema & Al Ta'een" to mapOf("ar" to "دما والطائين", "en" to "Dema & Al Ta'een"),
        "Haima" to mapOf("ar" to "هيما", "en" to "Haima"),
        "Mahout" to mapOf("ar" to "محوت", "en" to "Mahout"),
        "Al Hamra" to mapOf("ar" to "الحمراء", "en" to "Al Hamra"),
        "Yanqul" to mapOf("ar" to "ينقل", "en" to "Yanqul"),
        "Bidiya" to mapOf("ar" to "بدية", "en" to "Bidiya"),
        "Bousher" to mapOf("ar" to "بوشر", "en" to "Bousher"),
        "Semail" to mapOf("ar" to "سمائل", "en" to "Semail"),
        "Quriyat" to mapOf("ar" to "قريات", "en" to "Quriyat"),
        "Al Khaboora" to mapOf("ar" to "الخابورة", "en" to "Al Khaboora"),
        "As Suwayq" to mapOf("ar" to "السويق", "en" to "As Suwayq"),

        // Japan
        "Japan" to mapOf("ar" to "اليابان", "en" to "Japan"),
        "Tokyo" to mapOf("ar" to "طوكيو", "en" to "Tokyo"),
        "Osaka" to mapOf("ar" to "أوساكا", "en" to "Osaka"),
        "Kyoto" to mapOf("ar" to "كيوتو", "en" to "Kyoto"),
        "Hokkaido" to mapOf("ar" to "هوكايدو", "en" to "Hokkaido"),
        "Aomori" to mapOf("ar" to "أوموري", "en" to "Aomori"),
        "Iwate" to mapOf("ar" to "إيواتيه", "en" to "Iwate"),
        "Miyagi" to mapOf("ar" to "مياغي", "en" to "Miyagi"),
        "Akita" to mapOf("ar" to "أكيتا", "en" to "Akita"),
        "Yamagata" to mapOf("ar" to "ياماغاتا", "en" to "Yamagata"),
        "Fukushima" to mapOf("ar" to "فوكوشيما", "en" to "Fukushima"),

        // Russia
        "Russia" to mapOf("ar" to "روسيا", "en" to "Russia"),
        "Moscow" to mapOf("ar" to "موسكو", "en" to "Moscow"),
        "Saint Petersburg" to mapOf("ar" to "سانت بطرسبرغ", "en" to "Saint Petersburg"),
        "Chechnya" to mapOf("ar" to "شيشان", "en" to "Chechnya"),
        "Dagestan" to mapOf("ar" to "داغستان", "en" to "Dagestan"),
        "Tatarstan" to mapOf("ar" to "تتارستان", "en" to "Tatarstan"),

        // Australia
        "Australia" to mapOf("ar" to "أستراليا", "en" to "Australia"),
        "Canberra" to mapOf("ar" to "كانبيرا", "en" to "Canberra"),
        "Sydney" to mapOf("ar" to "سيدني", "en" to "Sydney"),
        "Melbourne" to mapOf("ar" to "ملبورن", "en" to "Melbourne"),
        "Brisbane" to mapOf("ar" to "بريسبان", "en" to "Brisbane"),
        "Perth" to mapOf("ar" to "بيرث", "en" to "Perth"),
        "Adelaide" to mapOf("ar" to "أديلايد", "en" to "Adelaide"),
        "Gold Coast" to mapOf("ar" to "جولد كوست", "en" to "Gold Coast"),
        "Townsville" to mapOf("ar" to "تاونسفيل", "en" to "Townsville"),
        "Cairns" to mapOf("ar" to "كايرنز", "en" to "Cairns"),
        "Perth" to mapOf("ar" to "بيرث", "en" to "Perth"),
        "Mandurah" to mapOf("ar" to "ماندوراه", "en" to "Mandurah"),
        "Bunbury" to mapOf("ar" to "بنبري", "en" to "Bunbury"),
        "Geraldton" to mapOf("ar" to "جيرالدتون", "en" to "Geraldton"),
        "Adelaide" to mapOf("ar" to "أديلايد", "en" to "Adelaide"),
        "Mount Gambier" to mapOf("ar" to "ماونت جامبيير", "en" to "Mount Gambier"),
        "Whyalla" to mapOf("ar" to "وايالا", "en" to "Whyalla"),
        "Port Pirie" to mapOf("ar" to "بورت بيرى", "en" to "Port Pirie"),
        "Hobart" to mapOf("ar" to "هوبرت", "en" to "Hobart"),
        "Launceston" to mapOf("ar" to "لونسيستون", "en" to "Launceston"),
        "Devonport" to mapOf("ar" to "ديفونبورت", "en" to "Devonport"),
        "Burnie" to mapOf("ar" to "بيرني", "en" to "Burnie"),
        "Darwin" to mapOf("ar" to "داروين", "en" to "Darwin"),
        "Alice Springs" to mapOf("ar" to "أليس سبرينغز", "en" to "Alice Springs"),
        "Palmerston" to mapOf("ar" to "بالميرستون", "en" to "Palmerston"),

        // --- Argentina ---
        "Argentina" to mapOf("ar" to "الأرجنتين", "en" to "Argentina"),
        "Buenos Aires" to mapOf("ar" to "بوينس آيرس", "en" to "Buenos Aires"),
        "La Plata" to mapOf("ar" to "لا بلاتا", "en" to "La Plata"),
        "Mar del Plata" to mapOf("ar" to "مار دل بلاتا", "en" to "Mar del Plata"),
        "Bahia Blanca" to mapOf("ar" to "باهيا بلانكا", "en" to "Bahia Blanca"),
        "Moron" to mapOf("ar" to "مورون", "en" to "Moron"),
        "Rosario" to mapOf("ar" to "روزاريو", "en" to "Rosario"),
        "Santa Fe" to mapOf("ar" to "سانتا في", "en" to "Santa Fe"),
        "Rafaela" to mapOf("ar" to "رافيلا", "en" to "Rafaela"),
        "Cordoba" to mapOf("ar" to "كوردوبا", "en" to "Cordoba"),
        "Rio Cuarto" to mapOf("ar" to "ريو كوارتو", "en" to "Rio Cuarto"),
        "Villa Maria" to mapOf("ar" to "فيلا ماريا", "en" to "Villa Maria"),
        "Mendoza" to mapOf("ar" to "مندوزا", "en" to "Mendoza"),
        "San Rafael" to mapOf("ar" to "سان رافاييل", "en" to "San Rafael"),
        "Godoy Cruz" to mapOf("ar" to "غودوي كروز", "en" to "Godoy Cruz"),
        "San Miguel de Tucuman" to mapOf(
            "ar" to "سان ميغيل دي توكومان",
            "en" to "San Miguel de Tucuman"
        ),
        "Tafí Viejo" to mapOf("ar" to "تافي فييخو", "en" to "Tafí Viejo"),
        "Salta" to mapOf("ar" to "سالطا", "en" to "Salta"),
        "San Ramon de la Nueva" to mapOf(
            "ar" to "سان رامون دي لا نيوفا",
            "en" to "San Ramon de la Nueva"
        ),
        "Parana" to mapOf("ar" to "بارانا", "en" to "Parana"),
        "Concordia" to mapOf("ar" to "كونكورديا", "en" to "Concordia"),
        "Gualeguaychu" to mapOf("ar" to "غواليجوايشو", "en" to "Gualeguaychu"),
        "Resistencia" to mapOf("ar" to "ريسيستينسيا", "en" to "Resistencia"),
        "Roque Saenz Peña" to mapOf("ar" to "روكي ساينز بينيا", "en" to "Roque Saenz Peña"),
        "Corrientes" to mapOf("ar" to "كوريينتس", "en" to "Corrientes"),
        "Goya" to mapOf("ar" to "غويا", "en" to "Goya"),
        "San Juan" to mapOf("ar" to "سان خوان", "en" to "San Juan"),
        "Rosario de Caldero" to mapOf("ar" to "روزاريو دي كاليديرو", "en" to "Rosario de Caldero"),
        "Neuquen" to mapOf("ar" to "نيوكوين", "en" to "Neuquen"),
        "Plottier" to mapOf("ar" to "بلوتيير", "en" to "Plottier"),
        "San Martin de los Andes" to mapOf(
            "ar" to "سان مارتن دي لوس أنديس",
            "en" to "San Martin de los Andes"
        ),
        "General Roca" to mapOf("ar" to "جنرال روكا", "en" to "General Roca"),
        "Bariloche" to mapOf("ar" to "باريولوشي", "en" to "Bariloche"),
        "Viedma" to mapOf("ar" to "فيدما", "en" to "Viedma"),
        "San Salvador de Jujuy" to mapOf(
            "ar" to "سان سلفادور دي خوخوي",
            "en" to "San Salvador de Jujuy"
        ),
        "Rio Gallegos" to mapOf("ar" to "ريو جاليغوس", "en" to "Rio Gallegos"),
        "El Calafate" to mapOf("ar" to "إل كلافاتي", "en" to "El Calafate"),
        "Ushuaia" to mapOf("ar" to "أوشوايا", "en" to "Ushuaia"),
        "Rio Grande" to mapOf("ar" to "ريو غراندي", "en" to "Rio Grande"),
        "Santa Rosa" to mapOf("ar" to "سانتا روسا", "en" to "Santa Rosa"),
        "San Luis" to mapOf("ar" to "سان لويس", "en" to "San Luis"),
        "Villa Mercedes" to mapOf("ar" to "فيلا ميرسيدس", "en" to "Villa Mercedes"),
        "Formosa" to mapOf("ar" to "فورموزا", "en" to "Formosa"),
        "San Fernando del Valle de Catamarca" to mapOf(
            "ar" to "سان فرناندو ديل فالي دي كاتاماركا",
            "en" to "San Fernando del Valle de Catamarca"
        ),

        // --- Italy ---
        "Italy" to mapOf("ar" to "إيطاليا", "en" to "Italy"),
        "Abruzzo" to mapOf("ar" to "أبروزو", "en" to "Abruzzo"),
        "Aosta Valley" to mapOf("ar" to "فال داوستا", "en" to "Aosta Valley"),
        "Apulia" to mapOf("ar" to "بوليا", "en" to "Apulia"),
        "Basilicata" to mapOf("ar" to "بازيليكاتا", "en" to "Basilicata"),
        "Calabria" to mapOf("ar" to "كالابريا", "en" to "Calabria"),
        "Campania" to mapOf("ar" to "كامبانيا", "en" to "Campania"),
        "Emilia-Romagna" to mapOf("ar" to "إميليا-رومانيا", "en" to "Emilia-Romagna"),
        "Friuli Venezia Giulia" to mapOf(
            "ar" to "فريولي فينيتسيا جوليا",
            "en" to "Friuli Venezia Giulia"
        ),
        "Lazio" to mapOf("ar" to "لاتسيو", "en" to "Lazio"),
        "Liguria" to mapOf("ar" to "ليغوريا", "en" to "Liguria"),
        "Lombardy" to mapOf("ar" to "لومبارديا", "en" to "Lombardy"),
        "Marche" to mapOf("ar" to "ماركي", "en" to "Marche"),
        "Molise" to mapOf("ar" to "موليز", "en" to "Molise"),
        "Piedmont" to mapOf("ar" to "بييمونتي", "en" to "Piedmont"),
        "Sardinia" to mapOf("ar" to "سردينيا", "en" to "Sardinia"),
        "Sicily" to mapOf("ar" to "صقلية", "en" to "Sicily"),
        "Tuscany" to mapOf("ar" to "توسكانا", "en" to "Tuscany"),
        "Trentino-Alto Adige" to mapOf(
            "ar" to "ترينتينو ألتو أديجي",
            "en" to "Trentino-Alto Adige"
        ),
        "Umbria" to mapOf("ar" to "أومبريا", "en" to "Umbria"),
        "Veneto" to mapOf("ar" to "فينيتو", "en" to "Veneto"),

        // --- Spain ---
        "Spain" to mapOf("ar" to "إسبانيا", "en" to "Spain"),
        "Andalusia" to mapOf("ar" to "أندلسيا", "en" to "Andalusia"),
        "Aragon" to mapOf("ar" to "أراغون", "en" to "Aragon"),
        "Asturias" to mapOf("ar" to "أستورياس", "en" to "Asturias"),
        "Balearic Islands" to mapOf("ar" to "جزر البليار", "en" to "Balearic Islands"),
        "Canary Islands" to mapOf("ar" to "جزر الكناري", "en" to "Canary Islands"),
        "Cantabria" to mapOf("ar" to "كانتابريا", "en" to "Cantabria"),
        "Castile and Leon" to mapOf("ar" to "قشتالة وليون", "en" to "Castile and Leon"),
        "Castile-La Mancha" to mapOf("ar" to "قشتالة-لا مانتشا", "en" to "Castile-La Mancha"),
        "Catalonia" to mapOf("ar" to "كتالونيا", "en" to "Catalonia"),
        "Extremadura" to mapOf("ar" to "إكستريمادورا", "en" to "Extremadura"),
        "Galicia" to mapOf("ar" to "جاليسيا", "en" to "Galicia"),
        "Madrid" to mapOf("ar" to "مدريد", "en" to "Madrid"),
        "Murcia" to mapOf("ar" to "مورسيا", "en" to "Murcia"),
        "Navarre" to mapOf("ar" to "نافارا", "en" to "Navarre"),
        "Basque Country" to mapOf("ar" to "بلاد الباسك", "en" to "Basque Country"),
        "La Rioja" to mapOf("ar" to "لا ريوخا", "en" to "La Rioja"),
        "Valencia" to mapOf("ar" to "فالنسيا", "en" to "Valencia"),
        "Ceuta" to mapOf("ar" to "سبتة", "en" to "Ceuta"),
        "Melilla" to mapOf("ar" to "مليلية", "en" to "Melilla"),

        // --- China ---
        "China" to mapOf("ar" to "الصين", "en" to "China"),
        "Beijing" to mapOf("ar" to "بكين", "en" to "Beijing"),
        "Shanghai" to mapOf("ar" to "شنغهاي", "en" to "Shanghai"),
        "Tianjin" to mapOf("ar" to "تيانجين", "en" to "Tianjin"),
        "Chongqing" to mapOf("ar" to "تشونغتشينغ", "en" to "Chongqing"),
        "Hebei" to mapOf("ar" to "خبي", "en" to "Hebei"),
        "Shanxi" to mapOf("ar" to "شانشي", "en" to "Shanxi"),
        "Liaoning" to mapOf("ar" to "لياونينغ", "en" to "Liaoning"),
        "Jilin" to mapOf("ar" to "جيلين", "en" to "Jilin"),
        "Heilongjiang" to mapOf("ar" to "هيلونغجيانغ", "en" to "Heilongjiang"),
        "Jiangsu" to mapOf("ar" to "جيانغسو", "en" to "Jiangsu"),
        "Zhejiang" to mapOf("ar" to "تشجيانغ", "en" to "Zhejiang"),
        "Anhui" to mapOf("ar" to "أنهوي", "en" to "Anhui"),
        "Fujian" to mapOf("ar" to "فوجيان", "en" to "Fujian"),
        "Jiangxi" to mapOf("ar" to "جيانغشي", "en" to "Jiangxi"),
        "Shandong" to mapOf("ar" to "شاندونغ", "en" to "Shandong"),
        "Henan" to mapOf("ar" to "خنان", "en" to "Henan"),
        "Hubei" to mapOf("ar" to "هوباي", "en" to "Hubei"),
        "Hunan" to mapOf("ar" to "هونان", "en" to "Hunan"),
        "Guangdong" to mapOf("ar" to "غوانغدونغ", "en" to "Guangdong"),
        "Hainan" to mapOf("ar" to "هاينان", "en" to "Hainan"),
        "Sichuan" to mapOf("ar" to "سيتشوان", "en" to "Sichuan"),
        "Guizhou" to mapOf("ar" to "قويتشو", "en" to "Guizhou"),
        "Yunnan" to mapOf("ar" to "يونان", "en" to "Yunnan"),
        "Shaanxi" to mapOf("ar" to "شانشي", "en" to "Shaanxi"),
        "Gansu" to mapOf("ar" to "قانسو", "en" to "Gansu"),
        "Qinghai" to mapOf("ar" to "تشينغهاي", "en" to "Qinghai"),
        "Inner Mongolia" to mapOf("ar" to "منغوليا الداخلية", "en" to "Inner Mongolia"),
        "Guangxi" to mapOf("ar" to "غوانغشي", "en" to "Guangxi"),
        "Tibet" to mapOf("ar" to "التبت", "en" to "Tibet"),
        "Ningxia" to mapOf("ar" to "نينغشيا", "en" to "Ningxia"),
        "Xinjiang" to mapOf("ar" to "شينجيانغ", "en" to "Xinjiang"),
        "Hong Kong" to mapOf("ar" to "هونغ كونغ", "en" to "Hong Kong"),
        "Macau" to mapOf("ar" to "ماكاو", "en" to "Macau"),

        // --- Turkey ---
        "Turkey" to mapOf("ar" to "تركيا", "en" to "Turkey"),

        // --- India ---
        "India" to mapOf("ar" to "الهند", "en" to "India"),

        // --- Brazil ---
        "Brazil" to mapOf("ar" to "البرازيل", "en" to "Brazil"),
        "Acre" to mapOf("ar" to "أكره", "en" to "Acre"),
        "Alagoas" to mapOf("ar" to "ألايغواس", "en" to "Alagoas"),
        "Amapa" to mapOf("ar" to "أماپا", "en" to "Amapa"),
        "Amazonas" to mapOf("ar" to "أمازوناس", "en" to "Amazonas"),
        "Bahia" to mapOf("ar" to "باهيا", "en" to "Bahia"),
        "Ceara" to mapOf("ar" to "سيارا", "en" to "Ceara"),
        "Espírito Santo" to mapOf("ar" to "إسبيريتو سانتو", "en" to "Espírito Santo"),
        "Goias" to mapOf("ar" to "غوياس", "en" to "Goias"),
        "Maranhao" to mapOf("ar" to "مارانهاو", "en" to "Maranhao"),
        "Mato Grosso" to mapOf("ar" to "ماتو غروسو", "en" to "Mato Grosso"),
        "Mato Grosso do Sul" to mapOf("ar" to "ماتو غروسو دو سول", "en" to "Mato Grosso do Sul"),
        "Minas Gerais" to mapOf("ar" to "مينا جيرايز", "en" to "Minas Gerais"),
        "Para" to mapOf("ar" to "بارا", "en" to "Para"),
        "Paraiba" to mapOf("ar" to "بارايبا", "en" to "Paraiba"),
        "Pernambuco" to mapOf("ar" to "بيرنامبوكو", "en" to "Pernambuco"),
        "Piaui" to mapOf("ar" to "بياوي", "en" to "Piaui"),
        "Rio de Janeiro" to mapOf("ar" to "ريو دي جانيرو", "en" to "Rio de Janeiro"),
        "Rio Grande do Norte" to mapOf(
            "ar" to "ريو غراندي دو نورتي",
            "en" to "Rio Grande do Norte"
        ),
        "Rio Grande do Sul" to mapOf("ar" to "ريو غراندي دو سول", "en" to "Rio Grande do Sul"),
        "Rondonia" to mapOf("ar" to "روندونيا", "en" to "Rondonia"),
        "Roraima" to mapOf("ar" to "رورايمه", "en" to "Roraima"),
        "Santa Catarina" to mapOf("ar" to "سانتا كاتارينا", "en" to "Santa Catarina"),
        "Sao Paulo" to mapOf("ar" to "ساو باولو", "en" to "Sao Paulo"),
        "Sergipe" to mapOf("ar" to "سيرجيبي", "en" to "Sergipe"),
        "Tocantins" to mapOf("ar" to "توكانتينس", "en" to "Tocantins"),
        "Federal District (Brasilia)" to mapOf(
            "ar" to "المنطقة الفدرالية (برازيليا)",
            "en" to "Federal District (Brasilia)"
        ),

        // --- Canada ---
        "Canada" to mapOf("ar" to "كندا", "en" to "Canada"),
        "Alberta" to mapOf("ar" to "ألبرتا", "en" to "Alberta"),
        "British Columbia" to mapOf("ar" to "بريتيش كولومبيا", "en" to "British Columbia"),
        "Manitoba" to mapOf("ar" to "مانيتوبا", "en" to "Manitoba"),
        "New Brunswick" to mapOf("ar" to "نيو برونزويك", "en" to "New Brunswick"),
        "Newfoundland and Labrador" to mapOf(
            "ar" to "نيوفاوندلاند ولابرادور",
            "en" to "Newfoundland and Labrador"
        ),
        "Nova Scotia" to mapOf("ar" to "نوفا سكوشيا", "en" to "Nova Scotia"),
        "Ontario" to mapOf("ar" to "أونتاريو", "en" to "Ontario"),
        "Prince Edward Island" to mapOf(
            "ar" to "جزيرة برنس إدوارد",
            "en" to "Prince Edward Island"
        ),
        "Quebec" to mapOf("ar" to "كيبك", "en" to "Quebec"),
        "Saskatchewan" to mapOf("ar" to "ساسكاتشوان", "en" to "Saskatchewan"),
        "Northwest Territories" to mapOf(
            "ar" to "الأقاليم الشمالية الغربية",
            "en" to "Northwest Territories"
        ),
        "Nunavut" to mapOf("ar" to "نوناڤوت", "en" to "Nunavut"),
        "Yukon" to mapOf("ar" to "يوكون", "en" to "Yukon"),

        // --- Germany (start) ---
        "Germany" to mapOf("ar" to "المانيا", "en" to "Germany"),
    )
}

object StringsExt {
    val data = mapOf(
        "ad_edit_permission_question" to mapOf(
            "ar" to "هل تسمح للمشرفين التعديل على الإعلان لتحسين الجودة أم الالتزام بما قمت بإنشائه فقط بدون أي تعديل من المشرفين؟",
            "en" to "Do you allow moderators to edit the ad to improve quality or should they stick strictly to what you created?"
        ),
        "error_add_details" to mapOf(
            "ar" to "يرجي اضافة كل تفاصيل الاعلان",
            "en" to "Please add all ad details"
        ),
        "search_hint" to mapOf(
            "ar" to "ادخل كلمات البحث \n يمكنك فصل كل كلمة بحث بعلامات الفاصلة او ادخال كلمة بحث واحدة فى كل سطر",
            "en" to "Enter search keywords \n You can separate keywords with commas or enter one keyword per line"
        ),
        "ad_goal_instructions" to mapOf(
            "ar" to "1- في حالة اختيار اكتر من هدف للاعلان في نفس الحملة الاعلانية سيتم عرض الاعلانين بالتبادل\n" +
                    "2- لأختيار اكتر من اعلان مختلف انشأ لكل اعلان حملة منفردة به\n" +
                    "3- يفضل اختيار هدف واحد لكل حملة اعلانية للحصول على افضل نتائج\n" +
                    "4- جميع الخدمات بجودة حقيقة وبدون نقص مع الضمان",
            "en" to "1- If you select more than one goal for the ad in the same campaign, ads will alternate.\n" +
                    "2- To create more than one different ad, create a separate campaign for each.\n" +
                    "3- It is recommended to select only one goal per campaign for best results.\n" +
                    "4- All services are guaranteed with real quality and no shortage."
        ),
        "have_no_link" to mapOf(
            "ar" to "هل ليس لديك رابط (اضغط نعم واجعل التطبيق يصنع لك رابط ولكن يجب أن تحول خطتك إلى خطة الإعلانات 20%)",
            "en" to "Don't have a link? (Click Yes and let the app generate one, but you must upgrade to the 20% ads plan)"
        ),
        "brand_awareness" to mapOf(
            "ar" to "زيادة الوعي بالعلامة التجارية أو المنتج لدى أكبر عدد من الجمهور",
            "en" to "Increase brand or product awareness among the largest possible audience"
        ),
        "link_page_to_app" to mapOf(
            "ar" to "ربط صفحتك بالتطبيق",
            "en" to "Link your page to the app"
        ),
        "upgrade_plan" to mapOf(
            "ar" to "اضغط هنا لتحويل خطتك",
            "en" to "Click here to upgrade your plan"
        ),
        "experts_delegate" to mapOf(
            "ar" to "تفويض الخبراء لاختيار البوست المناسب للترويج من خلال الصفحة",
            "en" to "Delegate experts to choose the best post to promote from your page"
        ),
        "page_activity" to mapOf(
            "ar" to "نشاط الصفحة",
            "en" to "Page activity"
        ),
        "choose_page_link_method" to mapOf(
            "ar" to "اختر طريقة ربط صفحتك",
            "en" to "Choose how to link your page"
        ),
        "create_page_by_experts" to mapOf(
            "ar" to "إنشاء صفحة لنشاطك من خلال خبرائنا",
            "en" to "Create a page for your business by our experts"
        ),
        "upgrade_required" to mapOf(
            "ar" to "ترقية الخطة مطلوبة",
            "en" to "Upgrade required"
        ),
        "upgrade_required_desc" to mapOf(
            "ar" to "لإنشاء صفحة لنشاطك من خلال خبرائنا يجب أن تكون على خطة الإعلانات 20%",
            "en" to "To create a page for your business by our experts you must be on the 20% ads plan"
        ),
        "watch_tutorial" to mapOf(
            "ar" to "مشاهدة الفيديو لربط الصفحة",
            "en" to "Watch tutorial to link the page"
        ),
        "contact_support" to mapOf(
            "ar" to "التواصل مع الدعم",
            "en" to "Contact support"
        ),
        "fill_data" to mapOf(
            "ar" to "املأ البيانات",
            "en" to "Fill the data"
        ),
        "page_name" to mapOf(
            "ar" to "اسم الصفحة",
            "en" to "Page name"
        ),
        "support_contact_method" to mapOf(
            "ar" to "اختر وسيلة التواصل مع الدعم",
            "en" to "Choose a method to contact support"
        ),
        "link_your_page" to mapOf(
            "ar" to "ربط صفحتك بالتطبيق",
            "en" to "Link your page to the app"
        ),
        "Encourage" to mapOf(
            "ar" to "تشجيع الأشخاص للتفاعل مع منشوراتك (الإعجابات، التعليقات، المشاركات، الرسائل)",
            "en" to "Encourage people to interact with your posts (likes, comments, shares, messages)"
        ),
        "link_post" to mapOf(
            "ar" to "رابط البوست",
            "en" to "Link Post"
        ),
        "Delegate" to mapOf(
            "ar" to "تفويض الخبراء لاختيار البوست المناسب للترويج من خلال الصفحة",
            "en" to "Delegate experts to choose the appropriate post to promote through the page."
        ),
        "linkOptional" to mapOf(
            "ar" to "رابط منتج/دفع/متجر/موقع..... (اختياري)",
            "en" to "Product/Payment/Store/Website Link..... (Optional)"
        ),
        "Increase" to mapOf(
            "ar" to "زيادة عمليات الشراء أو الطلب أو الإجراءات ذات العائد المباشر (مثل الاتصال والتواصل عبر واتساب او مسانجر أو الشراء من الموقع أو التسجيل)",
            "en" to "Increase purchases, orders, or actions with direct revenue (such as calling, communicating via WhatsApp or Messenger, purchasing from the website, or registering)"
        ),
        "Increase app" to mapOf(
            "ar" to "زيادة تنزيلات التطبيق أو التفاعل معه",
            "en" to "Increase app downloads or engagement"
        ),
        "AppStore" to mapOf(
            "ar" to "رابط  التطبيق إلى متجر App Store",
            "en" to "App link to the App Store"
        ),
        "GooglePlay" to mapOf(
            "ar" to "رابط  التطبيق إلى متجر Google Play",
            "en" to "App link to Google Play Store"
        ),
        "Video720*1280" to mapOf(
            "ar" to "مقاسات الفيديو 720*1280 بكسل (نسبة 16:9)",
            "en" to "Video dimensions: 720*1280 pixels (16:9 ratio)"
        ),
        "linkVedOrImg" to mapOf(
            "ar" to "رابط الفيديو او الصورة:",
            "en" to "Video or image link:"
        ),
        "Description11" to mapOf(
            "ar" to "الوصف",
            "en" to "Description"
        ),
        "Conclusion" to mapOf(
            "ar" to "الخلاصة",
            "en" to "Conclusion"
        ),
        "Body text" to mapOf(
            "ar" to "النص الأساسي",
            "en" to "Body text"
        ),
        "Address11" to mapOf(
            "ar" to "العنوان",
            "en" to "Address"
        ),
        "Image1080*1080" to mapOf(
            "ar" to "مقاسات الصورة 1080*1080",
            "en" to "Image dimensions 1080*1080"
        ),
        "SnapAdsViews" to mapOf(
            "ar" to "إعلانات Snap Ads: مثالي للعروض السريعة",
            "en" to "Snap Ads: Perfect for quick views"
        ),
        "SnapCollectionAds" to mapOf(
            "ar" to "إعلانات المجموعة (Collection Ads): مثالي للتجارة الإلكترونية",
            "en" to "Collection Ads: Ideal for eCommerce"
        ),
        "SnapStoryAds" to mapOf(
            "ar" to "إعلانات القصص (Story Ads): فعال للوصول إلى جمهور واسع",
            "en" to "Story Ads: Effective for Reaching a Wide Audience"
        ),
        "Video1920*1080" to mapOf(
            "ar" to "مقاسات الفيديو 1920*1080 بكسل (نسبة 16:9)",
            "en" to "Video dimensions: 1920*1080 pixels (16:9 ratio)"
        ),
        "linkVideo11" to mapOf(
            "ar" to "رابط الفيديو:",
            "en" to "Link Video:"
        ),
        "Video5-60Seconds" to mapOf(
            "ar" to "مدة الفيديو 5-60 ثانية (ويفضل 15-30 ثانية)",
            "en" to "Video duration 5-60 seconds (preferably 15-30 seconds)"
        ),
        "VideoCode" to mapOf(
            "ar" to "ضع كود الفديو هنا",
            "en" to "Put the video code here"
        ),
        "File size" to mapOf(
            "ar" to "حجم الملف",
            "en" to "File size"
        ),
        "Video duration" to mapOf(
            "ar" to "مدة الفيديو",
            "en" to "Video duration"
        ),
        "Hashtag" to mapOf(
            "ar" to "الهاشتاج",
            "en" to "Hashtag"
        ),
        "Promotional text" to mapOf(
            "ar" to "النص الترويجي",
            "en" to "Promotional text"
        ),
        "adFormat" to mapOf(
            "ar" to "اختيار تنسيق الإعلان",
            "en" to "Choose the ad format"
        ),
        "video5seconds" to mapOf(
            "ar" to "مدة الفيديو: 5-60 ثانية",
            "en" to "Video duration: 5-60 seconds"
        ),
        "minBudget" to mapOf(
            "ar" to "الميزانية: الحد الأدنى 20 دولار يوميا أو 50 دولار الإجمالي",
            "en" to "Budget: Minimum $20 per day or $50 total"
        ),
        "minBudgetText" to mapOf(
            "ar" to "الحد الادني 20 دولار",
            "en" to "Minimum $20"
        ),
        "bidding" to mapOf(
            "ar" to "اختر استراتيجية العروض",
            "en" to "Choose a bidding strategy"
        ),
        "display name" to mapOf(
            "ar" to "اسم العرض",
            "en" to "display name"
        ),
        "linkApp" to mapOf(
            "ar" to "رابط التطبيق",
            "en" to "Link App"
        ),
        "appID" to mapOf(
            "ar" to "معرف التطبيق: مثال (com.example.app)",
            "en" to "Application ID: Example (com.example.app)"
        ),
        "appIcon" to mapOf(
            "ar" to "الصورة الرمزية للتطبيق",
            "en" to "Application Icon"
        ),
        "fileSizeLess" to mapOf(
            "ar" to "حجم الملف: أقل من 500 ميجابايت (MP4 أو MOV)",
            "en" to "File size: less than 500MB (MP4 or MOV)"
        ),
        "ImageApp" to mapOf(
            "ar" to "الصورة (إذا لم يكن هناك فيديو)",
            "en" to "Image (if there is no video)"
        ),
        "ImageLinkApp" to mapOf(
            "ar" to "رابط الصورة: / مقاسات الصورة 1080*1920 بكسل (16:9)",
            "en" to "Image link: / Image dimensions 1080*1920 pixels (16:9)"
        ),
        "AdsInFeed" to mapOf(
            "ar" to "أعلانات In-Feed",
            "en" to "Ads In-Feed"
        ),
        "AdsTopView" to mapOf(
            "ar" to "أعلانات TopView",
            "en" to "Ads TopView"
        ),
        "AdsBranded" to mapOf(
            "ar" to "أعلانات Branded #Challenge",
            "en" to "Ads Branded #Challenge"
        ),
        "AdsSpark" to mapOf(
            "ar" to "أعلانات Spark Ads",
            "en" to "Ads Spark"
        ),
        "AdsAppInstall" to mapOf(
            "ar" to "أعلانات App Install Ads",
            "en" to "Ads App Install"
        ),
        "Thumbnail1" to mapOf(
            "ar" to "مقاسات الصورة المصغرة 720*1280 بكسل",
            "en" to "Thumbnail size 720*1280 pixels"
        ),
        "linkPhoto1" to mapOf(
            "ar" to "رابط الصورة:",
            "en" to "Link Photo:"
        ),
        "TrueView1AdsYoutube" to mapOf(
            "ar" to "إعلانات TrueView : القابلة للتخطي",
            "en" to "TrueView Ads: Skippable"
        ),
        "TrueView2AdsYoutube" to mapOf(
            "ar" to "إعلانات TrueView : غير القابلة للتخطي",
            "en" to "TrueView Ads: Non-skippable"
        ),
        "BumperAdsYoutube" to mapOf(
            "ar" to "إعلانات Bumper : إعلان قصير لا يتجاوز 6 ثوانٍ، غير قابل للتخطي",
            "en" to "Bumper Ads: A short, non-skippable ad, no longer than 6 seconds."
        ),
        "InFeedAdsYoutube" to mapOf(
            "ar" to "إعلانات In-feed : تظهر في نتائج البحث أو الصفحة الرئيسية كصورة مصغرة ونص.",
            "en" to "In-feed ads: Appear in search results or the home page as a thumbnail and text."
        ),
        "ShortsAdsYoutube" to mapOf(
            "ar" to "اعلانات Shorts : تعرض فى رأس الصفحة ويمكن أن تظهر تلقائيًا لعدد كبير من المستخدمين.",
            "en" to "Shorts ads: Displayed at the top of the page and can be automatically shown to a large number of users."
        ),
        "Search_ads" to mapOf(
            "ar" to "اعلانات البحث",
            "en" to "Search ads"
        ),
        "Advertising_network_ads" to mapOf(
            "ar" to "اعلانات الشبكة الاعلانية",
            "en" to "Advertising network ads"
        ),
        "Shopping_ads" to mapOf(
            "ar" to "اعلانات التسوق",
            "en" to "Shopping ads"
        ),
        "App_ads" to mapOf(
            "ar" to "اعلانات التطبيقات",
            "en" to "App ads"
        ),
        "Contact_ads_only" to mapOf(
            "ar" to "اعلانات الاتصال فقط",
            "en" to "Contact ads only"
        ),
        "Price_strategy" to mapOf(
            "ar" to "استراتيجية الأسعار",
            "en" to "Price strategy"
        ),
        "ManualCPC" to mapOf(
            "ar" to "يدوي (CPC)",
            "en" to "Manual (CPC)"
        ),
        "AutoMaximizeClicks" to mapOf(
            "ar" to "تلقائي (Maximize Clicks)",
            "en" to "Auto (Maximize Clicks)"
        ),
        "maximumpriceclick" to mapOf(
            "ar" to "ادخل أقصي سعر لنقرة",
            "en" to "Enter the maximum price per click"
        ),
        "Clickprice" to mapOf(
            "ar" to "دخل سعر النقرة بالجنية المصري",
            "en" to "Click price in Egyptian pounds"
        ),
        "Your Phone Number" to mapOf(
            "ar" to "رقم هاتفك",
            "en" to "Your Phone Number"
        ),
        "Your Number On WhatsApp" to mapOf(
            "ar" to "رقمك على الواتساب",
            "en" to "Your Number On WhatsApp"
        ),
        "Your Number" to mapOf(
            "ar" to "رقمك",
            "en" to "Your Number"
        ),
        "YourLinkSocialAccount" to mapOf(
            "ar" to "رابط حسابك على مواقع التواصل الاجتماعي (فيسبوك، إنستغرام)",
            "en" to "Your Link Social Media Account(Facebook, Instagram)"
        ),
        "Your Link" to mapOf(
            "ar" to "الرابط الخاص بك",
            "en" to "Your Link"
        ),
        "wantConvertPlan" to mapOf(
            "ar" to "هل تريد تحويل خطتك؟",
            "en" to "Do you want to convert your plan?"
        ),
        "appAutoCreate" to mapOf(
            "ar" to "(سوف يقوم التطبيق تلقائياً بإنشاء صفحة هبوط خاصة بك اعتماداً على المعلومات التي أدخلتها ضمن الحملة الإعلانية. يرجى الانتباه أن هذه الميزة متاحة فقط ضمن الخطة المتقدمة بنسبة 20%)",
            "en" to "(The app will automatically create a landing page for you based on the information you entered in the ad campaign. Please note that this feature is only available in the 20% Advanced plan.)"
        ),
        "alreadySubscribed" to mapOf(
            "ar" to "انت بالفعل مشترك في اعلي خطة",
            "en" to "You are already subscribed to the highest plan."
        ),
        "succesChangePlan" to mapOf(
            "ar" to "تم تغيير خطتك الي اعلي خطة",
            "en" to "Your plan has been changed to the highest plan."
        ),
        "Type" to mapOf(
            "ar" to "النوع",
            "en" to "Type"
        ),
        "Age from" to mapOf(
            "ar" to "العمر من",
            "en" to "Age from"
        ),
        "Age to" to mapOf(
            "ar" to "العمر الي",
            "en" to "Age to"
        ),
        "Country11" to mapOf(
            "ar" to "البلد",
            "en" to "Country"
        ),
        "city11" to mapOf(
            "ar" to "المدن",
            "en" to "City"
        ),
        "Banned Area" to mapOf(
            "ar" to "المستبعد",
            "en" to "Banned Area"
        ),
        "Important Area" to mapOf(
            "ar" to "المحدد",
            "en" to "Important Area"
        ),
        "Duration11" to mapOf(
            "ar" to "المدة",
            "en" to "Duration"
        ),
        "budget11" to mapOf(
            "ar" to "الميزانية",
            "en" to "Budget"
        ),
        "status11" to mapOf(
            "ar" to "قيد المراجعة",
            "en" to "Pending"
        ),
        "status2" to mapOf(
            "ar" to "مقبول",
            "en" to "Accepted"
        ),
        "status3" to mapOf(
            "ar" to "مرفوض",
            "en" to "Rejected"
        ),
    )
}