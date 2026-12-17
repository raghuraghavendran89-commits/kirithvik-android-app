package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.ClientType
import com.example.model.ConsultationInquiry
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

private val Context.kirithvikDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "kirithvik_consultancy_prefs"
)

class LocalPreferencesStore(private val context: Context) {

    private object Keys {
        val COMPLETED_MODULES = stringSetPreferencesKey("completed_training_modules")
        val DIAGNOSTIC_SCORES = stringPreferencesKey("diagnostic_scores_json")
        val SAVED_INQUIRIES = stringPreferencesKey("saved_inquiries_json")
    }

    val completedModulesFlow: Flow<Set<String>> = context.kirithvikDataStore.data.map { prefs ->
        prefs[Keys.COMPLETED_MODULES] ?: emptySet()
    }

    val diagnosticScoresFlow: Flow<Map<String, Int>> = context.kirithvikDataStore.data.map { prefs ->
        val raw = prefs[Keys.DIAGNOSTIC_SCORES] ?: return@map emptyMap()
        runCatching {
            val obj = JSONObject(raw)
            buildMap {
                obj.keys().forEach { key ->
                    put(key, obj.optInt(key, 0))
                }
            }
        }.getOrDefault(emptyMap())
    }

    val savedInquiriesFlow: Flow<List<ConsultationInquiry>> = context.kirithvikDataStore.data.map { prefs ->
        val raw = prefs[Keys.SAVED_INQUIRIES] ?: return@map emptyList()
        runCatching {
            val array = JSONArray(raw)
            buildList {
                for (i in 0 until array.length()) {
                    val item = array.getJSONObject(i)
                    val clientTypeName = item.optString("clientType", ClientType.STARTUP.name)
                    val clientType = runCatching { ClientType.valueOf(clientTypeName) }
                        .getOrDefault(ClientType.STARTUP)
                    add(
                        ConsultationInquiry(
                            id = item.optString("id"),
                            createdAtMillis = item.optLong("createdAtMillis"),
                            clientType = clientType,
                            fullName = item.optString("fullName"),
                            organizationOrRole = item.optString("organizationOrRole"),
                            email = item.optString("email"),
                            engagementTitle = item.optString("engagementTitle"),
                            notes = item.optString("notes"),
                            attachedDiagnosticSummary = item.optString("attachedDiagnosticSummary")
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    suspend fun toggleTrainingModule(moduleId: String) {
        context.kirithvikDataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED_MODULES]?.toMutableSet() ?: mutableSetOf()
            if (!current.add(moduleId)) {
                current.remove(moduleId)
            }
            prefs[Keys.COMPLETED_MODULES] = current
        }
    }

    suspend fun setDiagnosticAnswer(dimensionId: String, score: Int) {
        context.kirithvikDataStore.edit { prefs ->
            val existing = runCatching {
                JSONObject(prefs[Keys.DIAGNOSTIC_SCORES] ?: "{}")
            }.getOrDefault(JSONObject())
            existing.put(dimensionId, score)
            prefs[Keys.DIAGNOSTIC_SCORES] = existing.toString()
        }
    }

    suspend fun resetDiagnostic() {
        context.kirithvikDataStore.edit { prefs ->
            prefs.remove(Keys.DIAGNOSTIC_SCORES)
        }
    }

    suspend fun saveInquiry(inquiry: ConsultationInquiry) {
        context.kirithvikDataStore.edit { prefs ->
            val currentList = runCatching {
                JSONArray(prefs[Keys.SAVED_INQUIRIES] ?: "[]")
            }.getOrDefault(JSONArray())
            val newArray = JSONArray()
            newArray.put(inquiry.toJson())
            for (i in 0 until currentList.length()) {
                newArray.put(currentList.getJSONObject(i))
            }
            prefs[Keys.SAVED_INQUIRIES] = newArray.toString()
        }
    }

    suspend fun deleteInquiry(inquiryId: String) {
        context.kirithvikDataStore.edit { prefs ->
            val currentList = runCatching {
                JSONArray(prefs[Keys.SAVED_INQUIRIES] ?: "[]")
            }.getOrDefault(JSONArray())
            val filtered = JSONArray()
            for (i in 0 until currentList.length()) {
                val obj = currentList.getJSONObject(i)
                if (obj.optString("id") != inquiryId) {
                    filtered.put(obj)
                }
            }
            prefs[Keys.SAVED_INQUIRIES] = filtered.toString()
        }
    }

    private fun ConsultationInquiry.toJson(): JSONObject = JSONObject().apply {
        put("id", id)
        put("createdAtMillis", createdAtMillis)
        put("clientType", clientType.name)
        put("fullName", fullName)
        put("organizationOrRole", organizationOrRole)
        put("email", email)
        put("engagementTitle", engagementTitle)
        put("notes", notes)
        put("attachedDiagnosticSummary", attachedDiagnosticSummary)
    }
}
