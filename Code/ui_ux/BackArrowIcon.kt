

@Composable
fun BackArrowIcon(): Painter {
    val languageState = LocalAppLanguage.current
    val icon = when (languageState.value) {
        AppLanguage.AR -> Res.drawable.right1arrow
        AppLanguage.EN -> Res.drawable.left1arrow
    }
    return painterResource(icon)
}

@Composable
fun BackArrowIconiOS(): Painter {
    val languageState = LocalAppLanguage.current
    val icon = when (languageState.value) {
        AppLanguage.AR -> Res.drawable.left1arrow1ios
        AppLanguage.EN -> Res.drawable.right1arrow1ios
    }
    return painterResource(icon)
}