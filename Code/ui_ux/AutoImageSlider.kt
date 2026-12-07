

@Composable
fun AutoImageSlider(
    imageUrls: List<String>,
    modifier: Modifier = Modifier,
    slideDurationMs: Long = 3000L
) {
    val pagerState = rememberPagerState(initialPage = 0, pageCount = { imageUrls.size })

    LaunchedEffect(true) {
        while (true) {
            delay(slideDurationMs)
            if (imageUrls.isNotEmpty()) {
                val nextPage = (pagerState.currentPage + 1) % imageUrls.size
                pagerState.animateScrollToPage(nextPage)
            }
        }
    }

    Column(
        modifier = modifier.fillMaxWidth().height(220.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(modifier = Modifier.fillMaxWidth().weight(1f)) {
            HorizontalPager(state = pagerState) { page ->
                val img by remember { mutableStateOf(imageUrls[page]) }
//                val painter = asyncPainterResource(data = imageUrls[page])
//                KamelImage(
//                    resource = painter,
//                    contentDescription = "Image $page",
//                    modifier = Modifier.fillMaxWidth(),
//                    contentScale = ContentScale.FillWidth
//                )
                Base64Image(
                    base64String = img,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        Row(
            modifier = Modifier.padding(bottom = 10.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(imageUrls.size) { index ->
                val isSelected = index == pagerState.currentPage
                Box(
                    modifier = Modifier
                        .padding(4.dp)
                        .size(if (isSelected) 10.dp else 8.dp)
                        .clip(CircleShape)
                        .background(if (isSelected) mainColor else Color.LightGray)
                )
            }
        }
    }
}