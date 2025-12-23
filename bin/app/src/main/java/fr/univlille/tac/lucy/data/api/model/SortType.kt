package fr.univlille.tac.lucy.data.api.model

import androidx.datastore.preferences.core.stringPreferencesKey

object UserPreferencesKeys {
    val SORT_TYPE = stringPreferencesKey("sort_type")
}

enum class SortType {
    FAVORITE,
    ALPHANUMERIC,
    RECENT
}
