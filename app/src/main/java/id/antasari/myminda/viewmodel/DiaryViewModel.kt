package id.antasari.myminda.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import id.antasari.myminda.data.DiaryDatabase
import id.antasari.myminda.data.UserPreferences
import id.antasari.myminda.model.DiaryEntry
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class DiaryViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = DiaryDatabase.getDatabase(application).diaryDao()
    private val userPrefs = UserPreferences(application)

    // --- DataStore States ---
    val userName = userPrefs.userName.stateIn(viewModelScope, SharingStarted.Lazily, null)
    val isOnboardingCompleted = userPrefs.isOnboardingCompleted.stateIn(viewModelScope, SharingStarted.Lazily, null)

    // --- Room Database States ---
    val allEntries = dao.getAllEntries().stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun saveName(name: String) {
        viewModelScope.launch { userPrefs.saveUserName(name) }
    }

    fun completeOnboarding() {
        viewModelScope.launch { userPrefs.setOnboardingCompleted(true) }
    }

    fun addEntry(title: String, content: String, mood: String) {
        viewModelScope.launch {
            dao.insertEntry(DiaryEntry(title = title, content = content, mood = mood, date = System.currentTimeMillis()))
        }
    }

    fun updateEntry(entry: DiaryEntry) {
        viewModelScope.launch { dao.updateEntry(entry) }
    }

    fun deleteEntry(entry: DiaryEntry) {
        viewModelScope.launch { dao.deleteEntry(entry) }
    }

    suspend fun getEntryById(id: Int): DiaryEntry? {
        return dao.getEntryById(id)
    }

    fun resetApp() {
        viewModelScope.launch {
            dao.deleteAll() // Hapus semua diary
            userPrefs.clearData() // Hapus nama & status onboarding
            // Aplikasi akan kembali ke state awal (Onboarding) karena flow akan mendeteksi data kosong
        }
    }
}