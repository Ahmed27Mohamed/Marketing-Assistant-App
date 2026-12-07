expect suspend fun encodeImageToBase64(uri: String): String
expect fun openLink(url: String)
expect suspend fun pickImageFile(): String?
expect fun getCurrentDateTime(): String
expect fun copyToClipboard(text: String)
expect suspend fun isOnline(): Boolean
expect fun saveFile(base64: String, fileName: String): String
expect fun addDaysToDate(date: String, days: Int): String
