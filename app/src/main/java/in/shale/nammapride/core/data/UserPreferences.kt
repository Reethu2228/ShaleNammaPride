package `in`.shale.nammapride.core.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import `in`.shale.nammapride.core.model.Language
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore by preferencesDataStore("shale_preferences")

@Singleton
class UserPreferences @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val languageKey = stringPreferencesKey("language")
    private val schoolKey = stringPreferencesKey("school_id")

    val language: Flow<Language> = context.dataStore.data.map { prefs ->
        runCatching { Language.valueOf(prefs[languageKey] ?: Language.English.name) }
            .getOrDefault(Language.English)
    }

    val schoolId: Flow<String> = context.dataStore.data.map { it[schoolKey] ?: "demo-school" }

    suspend fun setLanguage(language: Language) {
        context.dataStore.edit { it[languageKey] = language.name }
    }

    suspend fun setSchoolId(schoolId: String) {
        context.dataStore.edit { it[schoolKey] = schoolId }
    }
}
