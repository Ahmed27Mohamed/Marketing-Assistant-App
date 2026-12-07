

import com.a2004256_ahmedmohamed.adsappkmp.SettingsProvider
import com.russhwolf.settings.Settings

enum class AppLanguage { AR, EN }

object LanguageSettings {
    private const val KEY_LANGUAGE = "app_language"
    private val settings: Settings = SettingsProvider.settings

    fun saveLanguage(language: AppLanguage) {
        settings.putString(KEY_LANGUAGE, language.name)
    }

    fun getSavedLanguage(): AppLanguage {
        val saved = settings.getStringOrNull(KEY_LANGUAGE)
        return AppLanguage.values().find { it.name == saved } ?: AppLanguage.AR
    }

}