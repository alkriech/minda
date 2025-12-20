**#SCREENSHOTS**
![1](https://github.com/user-attachments/assets/14e50918-e25f-42ca-a5e7-62bbfa665fd4)
![Screenshot_2025-12-20-22-22-39-898_id antasari myminda](https://github.com/user-attachments/assets/464e31f5-4f42-4b37-91f1-5728104e78ec)
![Screenshot_2025-12-20-22-22-44-615_id antasari myminda](https://github.com/user-attachments/assets/abd5e354-4116-489d-ad54-e38c7889ded0)
![Screenshot_2025-12-20-22-22-41-477_id antasari myminda](https://github.com/user-attachments/assets/1a52c224-bdda-44d6-81dc-eff95f656d20)


# Minda - Personal Journal & Mood Tracker

[![Android](https://img.shields.io/badge/Platform-Android-green.svg)](https://developer.android.com)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-blue.svg)](https://kotlinlang.org)
[![Jetpack Compose](https://img.shields.io/badge/UI-Jetpack%20Compose-brightgreen.svg)](https://developer.android.com/jetpack/compose)
[![Material 3](https://img.shields.io/badge/Design-Material%203-purple.svg)](https://m3.material.io)
[![Room](https://img.shields.io/badge/Database-Room%20ORM-orange.svg)](https://developer.android.com/training/data-storage/room)
[![Min SDK](https://img.shields.io/badge/Min%20SDK-24-orange.svg)](https://developer.android.com)
[![Target SDK](https://img.shields.io/badge/Target%20SDK-34-blue.svg)](https://developer.android.com)

> **Mobile Programming Practicum #6**  
> *"Your mind, in one place."*  
> Personal diary app with local database (Room ORM), mood tracking, calendar view, and insights - fully offline & private.

---

## 📋 Deskripsi Project

**Minda** adalah aplikasi jurnal harian pribadi yang dibangun untuk pembelajaran Mobile Programming, fokus pada implementasi **database lokal dengan Room ORM**. Aplikasi ini memungkinkan pengguna untuk:

- 📝 Menulis catatan harian dengan mood tracking
- 📅 Melihat entri berdasarkan kalender
- 📊 Menganalisis tren mood dengan visualisasi insights
- 🔒 Menyimpan semua data secara **offline dan privat** di device
- 🎨 Pengalaman UI modern dengan Material 3 & Jetpack Compose

### 🎯 Privacy-by-Design
**Semua data tersimpan lokal di perangkat, tanpa koneksi internet. Privasi pengguna dijaga 100%.**

---

## ✨ Fitur Utama

### 🚀 Onboarding Flow (4 Steps)
**Alur perkenalan yang personal & interaktif:**

1. **Welcome Screen** - "Welcome to My Minda!"
   - Intro singkat tentang aplikasi
   - Tombol "Get started" dan "Log in and restore"

2. **Ask Name Screen** - "What's your name?"
   - Input nama pengguna
   - Opsi Skip atau Confirm
   - Progress indicator (step 2/4)

3. **Hello Screen** - "Welcome to your Minda, {nama}!"
   - Sapaan personal
   - 3 info cards: Save moments, Privacy, Reflect mood
   - Progress indicator (step 3/4)

4. **Start Journaling** - "You're all set!"
   - Banner inspiratif
   - Tombol "Got it!" untuk memulai
   - Progress indicator (step 4/4)

**Features:**
- ✅ Nama tersimpan di DataStore (persistent)
- ✅ Onboarding hanya muncul sekali (first launch)
- ✅ Skip option untuk langsung ke app
- ✅ Smooth transitions antar screen

### 🏠 Home Screen
**Dashboard utama dengan overview semua catatan:**

- **Personal Greeting** - "Hi, {nama}!" dengan tagline app
- **Search Bar** - Cari catatan berdasarkan judul/konten
- **Banner Inspiratif** - Motivasi untuk menulis
- **Entry List** - Grid/List catatan dengan:
  - Mood emoji (😊 😔 😐 😢 😡)
  - Title & preview content
  - Timestamp (tanggal & jam)
  - Smooth scroll performance

**Actions:**
- **FAB (+)** di center bottom - Tambah catatan baru
- **Tap entry** - Lihat detail lengkap
- **Pull to refresh** - Update list

### 📝 Note Detail Screen
**Tampilan lengkap satu entri:**

- Mood emoji besar di header
- Title & full content
- Formatted timestamp
- **App Bar Actions:**
  - **Back (←)** - Kembali ke list
  - **Edit (✏️)** - Edit catatan
  - **Delete (⋯)** - Hapus dengan konfirmasi

**Features:**
- ✅ Read-only view yang nyaman
- ✅ Confirmation dialog sebelum delete
- ✅ Smooth navigation flow

### ✏️ Edit Entry Screen
**Form editor dengan auto-save:**

- Title field (single line)
- Content field (multi-line, expandable)
- Mood selector (5 emoji options)
- Character counter
- **Actions:**
  - **Save** - Simpan perubahan ke Room
  - **Cancel** - Batalkan & kembali

**Features:**
- ✅ Pre-filled dengan data existing
- ✅ Real-time character count
- ✅ Validation (title & content required)
- ✅ Auto-scroll untuk content panjang

### ➕ New Entry Screen
**Create catatan baru:**

- Empty form untuk title & content
- Default mood: 😊 (neutral)
- Real-time timestamp
- **Actions:**
  - **Save** - Insert ke Room & navigate ke detail
  - **Cancel** - Batalkan & kembali

**Features:**
- ✅ Seamless creation flow
- ✅ Auto-navigate ke detail setelah save
- ✅ Entry langsung muncul di Home & Calendar

### 📅 Calendar Screen
**View entri berdasarkan tanggal:**

**Calendar Grid:**
- Header: Sun-Sat (7 hari)
- Grid tanggal bulan aktif
- **Dot indicator** untuk tanggal yang ada entry
- Selected date dengan highlight pill
- **Month-Year Picker (▾)** untuk navigasi bulan

**Entry List per Tanggal:**
- Grouped by selected date
- Show mood + title + preview
- Tap untuk lihat detail
- Empty state: "No entries on this date"

**Features:**
- ✅ Real-time sync dengan Room (Flow)
- ✅ Smooth month navigation
- ✅ Responsive grid layout
- ✅ Dot indicator auto-update

### 📊 Insights Screen
**Analisis & statistik mood:**

**Summary Card:**
- Total entries count
- Entries in last 7 days
- Motivational prompt

**Mood Trends:**
- **Horizontal Bar Chart** per emoji
- Bar length proportional ke count
- Count number di kanan bar
- Color-coded bars

**Donut Chart:**
- Visual breakdown mood distribution
- Legend dengan percentage
- Color matching bar chart

**Ideas Prompt:**
- Inspirational card "No ideas to write about?"
- Quick prompts untuk menulis

**Features:**
- ✅ Live data dari Room
- ✅ Auto-refresh saat data berubah
- ✅ Visual yang menarik & informatif
- ✅ Empty state handling

### ⚙️ Settings Screen
**Pengaturan & info app:**

**Sections:**

1. **PERSONAL**
   - Display Name (show user name)
   - Theme preference (coming soon)

2. **MY DATA**
   - Export my data
   - Delete all entries
   - Backup & restore

3. **REMINDERS**
   - Daily journal reminder
   - Set reminder time

4. **OTHER**
   - About Minda
   - Privacy policy
   - Terms of service
   - App version

**Features:**
- ✅ Sectioned layout dengan headers
- ✅ Icon + text + chevron pattern
- ✅ Placeholder untuk future features
- ✅ Professional layout

---

## 🏗️ Architecture

### MVVM + Repository Pattern + Room ORM

```
┌─────────────────┐
│   UI (Compose)  │  ← Screens (Home, Detail, Edit, Calendar, etc.)
└────────┬────────┘
         │
         ↓
┌─────────────────┐
│   ViewModel     │  ← State management & business logic
└────────┬────────┘
         │
         ↓
┌─────────────────┐
│   Repository    │  ← Data abstraction layer
└────────┬────────┘
         │
         ↓
┌─────────────────┐
│   DAO (Room)    │  ← Database operations (CRUD)
└────────┬────────┘
         │
         ↓
┌─────────────────┐
│  Room Database  │  ← SQLite (minda.db)
└─────────────────┘
```

### Komponen Utama

#### **1. Database Layer (Room ORM)**

**Entity:**
```kotlin
@Entity(tableName = "diary_entries")
data class DiaryEntry(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val content: String,
    val mood: String = "😊",
    val timestamp: Long = System.currentTimeMillis()
)
```

**DAO (Data Access Object):**
```kotlin
@Dao
interface DiaryDao {
    @Query("SELECT * FROM diary_entries ORDER BY timestamp DESC")
    fun observeAll(): Flow<List<DiaryEntry>>
    
    @Query("SELECT * FROM diary_entries WHERE id = :id")
    suspend fun getById(id: Long): DiaryEntry?
    
    @Insert
    suspend fun insert(entry: DiaryEntry): Long
    
    @Update
    suspend fun update(entry: DiaryEntry)
    
    @Delete
    suspend fun delete(entry: DiaryEntry)
}
```

**Database:**
```kotlin
@Database(entities = [DiaryEntry::class], version = 1)
abstract class MindaDatabase : RoomDatabase() {
    abstract fun diaryDao(): DiaryDao
    
    companion object {
        @Volatile private var INSTANCE: MindaDatabase? = null
        
        fun getInstance(context: Context): MindaDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context, MindaDatabase::class.java, "minda.db"
                ).fallbackToDestructiveMigration().build()
            }
        }
    }
}
```

#### **2. Repository Pattern**

**DiaryRepository:**
```kotlin
class DiaryRepository(private val dao: DiaryDao) {
    fun entriesFlow(): Flow<List<DiaryEntry>> = dao.observeAll()
    
    suspend fun getById(id: Long) = dao.getById(id)
    
    suspend fun add(entry: DiaryEntry): Long = dao.insert(entry)
    
    suspend fun update(entry: DiaryEntry) = dao.update(entry)
    
    suspend fun remove(entry: DiaryEntry) = dao.delete(entry)
}
```

**UserPrefsRepository (DataStore):**
```kotlin
class UserPrefsRepository(context: Context) {
    private val dataStore = context.dataStore
    
    val userNameFlow: Flow<String?> = dataStore.data.map { it[NAME_KEY] }
    
    val onboardingCompletedFlow: Flow<Boolean> = dataStore.data.map {
        it[ONBOARDING_KEY] ?: false
    }
    
    suspend fun saveUserName(name: String) { /* ... */ }
    
    suspend fun setOnboardingCompleted(completed: Boolean) { /* ... */ }
}
```

#### **3. ViewModel Layer**

**CalendarViewModel:**
```kotlin
class CalendarViewModel(repository: DiaryRepository) : ViewModel() {
    val diaryByDate: StateFlow<Map<LocalDate, List<DiaryEntry>>> =
        repository.entriesFlow()
            .map { entries ->
                entries.groupBy { 
                    Instant.ofEpochMilli(it.timestamp)
                        .atZone(ZoneId.systemDefault())
                        .toLocalDate()
                }
            }
            .stateIn(viewModelScope, SharingStarted.Eagerly, emptyMap())
}
```

#### **4. Navigation**

**Routes:**
```kotlin
object Routes {
    const val ONBOARD_WELCOME = "onboard/welcome"
    const val ONBOARD_NAME = "onboard/name"
    const val ONBOARD_HELLO = "onboard/hello"
    const val ONBOARD_CTA = "onboard/cta"
    
    const val HOME = "home"
    const val CALENDAR = "calendar"
    const val INSIGHTS = "insights"
    const val SETTINGS = "settings"
    
    const val DETAIL = "detail/{entryId}"
    const val EDIT = "edit/{entryId}"
    const val NEW = "new"
}
```

**AppNavHost:**
```kotlin
@Composable
fun AppNavHost(
    navController: NavHostController,
    hasCompletedOnboarding: Boolean,
    userName: String?,
    repository: DiaryRepository,
    onSaveUserName: (String) -> Unit,
    onSetOnboardingCompleted: () -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = if (hasCompletedOnboarding) Routes.HOME 
                          else Routes.ONBOARD_WELCOME
    ) {
        // Onboarding flow
        composable(Routes.ONBOARD_WELCOME) { WelcomeScreen(...) }
        composable(Routes.ONBOARD_NAME) { AskNameScreen(...) }
        composable(Routes.ONBOARD_HELLO) { HelloScreen(...) }
        composable(Routes.ONBOARD_CTA) { StartJournalingScreen(...) }
        
        // Main app
        composable(Routes.HOME) { HomeScreen(...) }
        composable(Routes.CALENDAR) { CalendarScreen(...) }
        composable(Routes.INSIGHTS) { InsightsScreen(...) }
        composable(Routes.SETTINGS) { SettingsScreen(...) }
        
        // Entry management
        composable(Routes.DETAIL) { NoteDetailScreen(...) }
        composable(Routes.EDIT) { EditEntryScreen(...) }
        composable(Routes.NEW) { NewEntryScreen(...) }
    }
}
```

---

## 🛠️ Tech Stack

### Core Technologies
```
• Language: Kotlin 2.0.21
• UI Framework: Jetpack Compose
• Architecture: MVVM + Repository Pattern
• Database: Room ORM (SQLite)
• Storage: DataStore Preferences
• Navigation: Navigation Compose
• Design: Material 3
• Build System: Gradle (Kotlin DSL) + KSP
• Async: Kotlin Coroutines + Flow
```

### Key Dependencies

```gradle
dependencies {
    // Compose BOM
    implementation(platform("androidx.compose:compose-bom:2024.10.01"))
    
    // Core Compose
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    
    // Navigation
    implementation("androidx.navigation:navigation-compose:2.8.3")
    
    // Lifecycle & ViewModel
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.6")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.6")
    
    // Room Database
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    ksp("androidx.room:room-compiler:2.6.1")
    
    // SQLite JDBC (untuk Windows build)
    implementation("org.xerial:sqlite-jdbc:3.42.0.0")
    
    // DataStore Preferences
    implementation("androidx.datastore:datastore-preferences:1.1.1")
    
    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
    
    // Core Android
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.6")
    
    // Java Time API desugaring (untuk minSdk 24)
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.0.4")
    
    // Debug Tools
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}
```

### Build Configuration

**Project level `build.gradle.kts`:**
```gradle
plugins {
    id("com.android.application") version "8.7.3" apply false
    id("org.jetbrains.kotlin.android") version "2.0.21" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.21" apply false
    id("com.google.devtools.ksp") version "2.0.21-1.0.28" apply false
}
```

**Module level `build.gradle.kts`:**
```gradle
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
    id("com.google.devtools.ksp")
}

android {
    namespace = "id.antasari.p6minda_230104040226
    compileSdk = 34

    defaultConfig {
        applicationId = "id.antasari.p6minda_230104040226
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
        isCoreLibraryDesugaringEnabled = true
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.14"
    }
}
```

**`gradle.properties`:**
```properties
# Room KAPT/KSP settings (untuk Windows)
kapt.use.worker.api=true
kapt.incremental.apt=false
org.gradle.jvmargs=-Xmx2048m -Dfile.encoding=UTF-8 \
  -Djava.io.tmpdir=C:\\temp\\sqlite
```

**Catatan Penting untuk Windows:**
- Buat folder `C:\temp\sqlite` secara manual
- Setting ini mencegah crash Room compiler di Windows

---

## 📦 Struktur Project

```
id.antasari.p6minda_230104040226
│
├── data/                              # Data Layer
│   ├── DiaryEntry.kt                  # Room Entity
│   ├── DiaryDao.kt                    # Room DAO
│   ├── DiaryRepository.kt             # Repository untuk diary
│   ├── MindaDatabase.kt               # Room Database singleton
│   ├── UserPrefsRepository.kt         # DataStore repository
│   └── DateFormatter.kt               # Helper formatting tanggal
│
├── ui/                                # UI Layer
│   ├── navigation/
│   │   ├── Routes.kt                  # Route constants
│   │   └── AppNavHost.kt              # Navigation graph
│   │
│   ├── calendar/
│   │   ├── CalendarScreen.kt          # Calendar UI + grid
│   │   └── CalendarViewModel.kt       # Calendar state management
│   │
│   ├── HomeScreen.kt                  # Home/Dashboard
│   ├── NoteDetailScreen.kt            # Detail catatan
│   ├── EditEntryScreen.kt             # Edit catatan
│   ├── NewEntryScreen.kt              # Tambah catatan baru
│   ├── OnboardingScreens.kt           # 4 onboarding screens
│   ├── ExtraScreens.kt                # Insights + Settings
│   ├── BottomNav.kt                   # Bottom navigation bar
│   ├── TestRoomScreen.kt              # Testing screen (dev only)
│   └── theme/
│       └── MindaTheme.kt              # Material 3 theme
│
└── MainActivity.kt                    # Entry point + Scaffold

res/
├── drawable/
│   └── banner_diary.jpg               # Banner image untuk onboarding & home
├── mipmap-*/
│   └── ic_launcher.*                  # Adaptive launcher icon
├── values/
│   ├── strings.xml                    # String resources
│   └── themes.xml                     # Base theme
└── xml/
    └── backup_rules.xml               # Auto-backup exclusion rules
```

### Penjelasan File Penting

#### **Data Layer**

- **DiaryEntry.kt** - Room Entity untuk satu catatan
  - Fields: id, title, content, mood, timestamp
  - Auto-generate primary key
  
- **DiaryDao.kt** - Data Access Object
  - `observeAll()` - Flow untuk reactive updates
  - `getById()` - Get single entry
  - `insert()` - Create new entry (return ID)
  - `update()` - Update existing entry
  - `delete()` - Remove entry
  
- **DiaryRepository.kt** - Repository pattern implementation
  - Wrapper DAO operations
  - Single source of truth
  - Easy to test & mock

- **MindaDatabase.kt** - Room Database singleton
  - Database name: `minda.db`
  - Fallback to destructive migration
  - Thread-safe getInstance()

- **UserPrefsRepository.kt** - DataStore wrapper
  - Save/load user name
  - Track onboarding completion
  - Reactive Flow APIs

#### **UI Layer - Navigation**

- **Routes.kt** - Centralized route constants
  - Onboarding routes
  - Main tab routes (HOME, CALENDAR, INSIGHTS, SETTINGS)
  - Entry management routes (DETAIL, EDIT, NEW)

- **AppNavHost.kt** - Navigation graph setup
  - Dynamic start destination (onboarding vs home)
  - All screen composables
  - Parameter passing via route

#### **UI Layer - Screens**

- **HomeScreen.kt** - Main dashboard
  - Personal greeting dengan nama user
  - Search bar
  - Banner inspiratif
  - Entry list dengan FAB
  - Auto-seed sample data saat kosong

- **CalendarScreen.kt** - Calendar view
  - Grid 7x5/6 untuk satu bulan
  - Dot indicator untuk tanggal dengan entry
  - Month-year picker
  - Entry list per tanggal terpilih

- **CalendarViewModel.kt** - Calendar state
  - Convert timestamp → LocalDate
  - Group entries by date
  - Expose StateFlow untuk UI
  - Factory pattern untuk creation

- **NoteDetailScreen.kt** - Detail satu catatan
  - Full content display
  - Mood emoji header
  - Formatted timestamp
  - Edit & Delete actions

- **EditEntryScreen.kt** - Edit form
  - Pre-filled dengan data existing
  - Title & Content fields
  - Mood selector
  - Save & Cancel actions

- **NewEntryScreen.kt** - Create form
  - Empty fields
  - Default mood
  - Insert ke Room
  - Auto-navigate ke detail setelah save

- **OnboardingScreens.kt** - 4 composables
  - WelcomeScreen
  - AskNameScreen
  - HelloScreen
  - StartJournalingScreen

- **ExtraScreens.kt** - Insights & Settings
  - InsightsScreen: statistics + mood chart
  - SettingsScreen: user preferences & app info

- **BottomNav.kt** - Bottom navigation
  - 4 tabs dengan icons
  - Custom design dengan slot FAB di tengah
  - Helper function untuk hide/show logic

---

## 🚀 Getting Started

### Prerequisites

- **Android Studio**: Narwhal (2025.1.1) or later
- **JDK**: 17 (bundled with Android Studio)
- **Android SDK**:
  - Min SDK: 24 (Android 7.0)
  - Target SDK: 34
  - Compile SDK: 34
- **Gradle**: 8.x (wrapper included)
- **Device/Emulator**: Android 7.0+ (API 24+)

### Installation

#### 1. Clone Repository
```bash
git clone https://github.com/yourusername/minda-app.git
cd minda-app
```

#### 2. Open in Android Studio
- Open Android Studio
- Select "Open an Existing Project"
- Navigate to project folder
- Click "OK"

#### 3. Setup Folder untuk Windows (PENTING!)
```bash
# Buat folder temporary untuk Room compiler
mkdir C:\temp\sqlite
```

**Catatan:** Folder ini wajib ada untuk mencegah crash KSP/KAPT Room di Windows.

#### 4. Sync Gradle
- Android Studio akan automatically sync Gradle
- Wait for dependencies download
- If prompted, accept SDK licenses

#### 5. Enable Core Library Desugaring
Project sudah include desugaring untuk java.time API. Pastikan di `build.gradle.kts`:
```gradle
android {
    compileOptions {
        isCoreLibraryDesugaringEnabled = true
    }
}

dependencies {
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.0.4")
}
```

#### 6. Clean & Rebuild
```bash
# Via Android Studio menu
Build → Clean Project
Build → Rebuild Project

# Via Terminal/Command Line
./gradlew clean
./gradlew build
```

#### 7. Run App
```bash
# Via Android Studio
- Click Run button (▶️) or Shift+F10
- Select device/emulator
- Wait for build and installation

# Via Command Line
./gradlew installDebug
```

---

## 🎯 Cara Menggunakan Aplikasi

### 🚀 First Launch (Onboarding)

1. **Welcome Screen**
   - Baca intro singkat
   - Tap "Get started"

2. **Ask Name Screen**
   - Ketik nama kamu
   - Tap "Confirm" (atau "Skip" jika ingin lewati)

3. **Hello Screen**
   - Lihat sapaan personal
   - Baca 3 info cards
   - Tap "Next"

4. **Start Journaling**
   - Lihat banner motivasi
   - Tap "Got it!" untuk masuk ke app

**Onboarding hanya muncul sekali!** Setelah selesai, akan langsung masuk Home.

### 📝 Menulis Catatan

#### **Cara 1: Dari FAB**
1. Di Home screen, tap tombol **➕** (tengah bawah)
2. Isi **Title** (judul catatan)
3. Isi **Content** (isi catatan)
4. Pilih **Mood** emoji (😊 😔 😐 😢 😡)
5. Tap **Save**
6. Otomatis masuk ke detail catatan

#### **Cara 2: Dari Calendar**
1. Tap tab **Calendar**
2. Pilih tanggal
3. Tap **➕** atau "No entries" prompt
4. (sama seperti cara 1)

### 👁️ Melihat Catatan

#### **Di Home**
- Scroll list catatan
- Lihat preview: mood + title + snippet
- Tap kartu catatan → masuk detail

#### **Di Calendar**
- Pilih tanggal di grid
- Lihat semua catatan tanggal itu
- Tap catatan → masuk detail

#### **Detail View**
- Baca full content
- Lihat timestamp lengkap
- Mood emoji besar di header

### ✏️ Edit Catatan

1. Buka detail catatan
2. Tap icon **Edit (✏️)** di app bar
3. Ubah title/content/mood
4. Tap **Save** (atau **Cancel** untuk batalkan)
5. Kembali ke detail dengan data updated

### 🗑️ Hapus Catatan

1. Buka detail catatan
2. Tap icon **⋯** (three dots) di app bar
3. Pilih **Delete**
4. Konfirmasi "Yes" di dialog
5. Catatan terhapus, kembali ke Home

### 🔍 Cari Catatan

1. Di Home screen, tap **Search bar**
2. Ketik keyword (cari di title & content)
3. List otomatis filter
4. Hapus text untuk reset

### 📊 Lihat Insights

1. Tap tab **Insights**
2. Lihat summary:
   - Total entries
   - Entries last 7 days
3. Lihat **Mood Trends**:
   - Bar chart per emoji
   - Donut chart distribution
4. Scroll untuk lihat **Ideas prompt**

### ⚙️ Settings

1. Tap tab **Settings**
2. Lihat 4 section:
   - **PERSONAL**: Display name, theme
   - **MY DATA**: Export, delete, backup
   - **REMINDERS**: Daily reminder
   - **OTHER**: About, privacy, terms

**Note:** Sebagian besar fitur settings masih placeholder untuk development selanjutnya.

### 🔄 Navigation Flow

```
Onboarding (Welcome → Name → Hello → CTA)
    ↓
Home (FAB ➕)
    ├→ New Entry → Save → Detail
    ├→ Entry Card → Detail
    │       ├→ Edit → Save → Detail
    │       └→ Delete → Home
    └→ Search → Filtered List

Calendar
    ├→ Select Date → Entry List
    └→ Entry Card → Detail

Insights
    └→ (View only)

Settings
    └→ (View only)
```
---

## 🧪 Testing Checklist

### ✅ Onboarding Testing
- [ ] First launch → onboarding muncul
- [ ] Welcome → tap "Get started" → Ask Name screen
- [ ] Ask Name → input nama → tap "Confirm" → Hello screen
- [ ] Ask Name → tap "Skip" → Hello screen dengan nama default
- [ ] Hello → tap "Next" → Start Journaling screen
- [ ] Start Journaling → tap "Got it!" → Home screen
- [ ] Close app → reopen → langsung Home (no onboarding)
- [ ] Uninstall → reinstall → onboarding muncul lagi

### ✅ Database (Room) Testing
- [ ] Insert entry → data tersimpan di minda.db
- [ ] Read all entries → list muncul di Home
- [ ] Read by ID → detail entry benar
- [ ] Update entry → perubahan tersimpan
- [ ] Delete entry → data terhapus dari DB
- [ ] Close app → reopen → data tetap ada (persistence)
- [ ] Rotasi screen → data tidak hilang

### ✅ Home Screen Testing
- [ ] Personal greeting muncul dengan nama user
- [ ] Banner tampil dengan gambar benar
- [ ] Entry list tampil jika ada data
- [ ] Empty state tampil jika belum ada entry
- [ ] Search bar filter entries by title/content
- [ ] Clear search → list reset
- [ ] Tap entry card → navigate ke detail
- [ ] FAB (+) → navigate ke new entry
- [ ] Pull to refresh → list update

### ✅ Calendar Testing
- [ ] Grid tanggal tampil (7 columns Sun-Sat)
- [ ] Current date highlighted
- [ ] Dot indicator muncul di tanggal dengan entry
- [ ] Tap tanggal → list entries tanggal itu muncul
- [ ] Tap Month-Year picker (▾) → dialog picker muncul
- [ ] Select bulan lain → grid update
- [ ] Tap entry card → navigate ke detail
- [ ] Add new entry → dot muncul di tanggal itu (realtime)
- [ ] Delete entry → dot hilang jika tidak ada entry lagi

### ✅ Insights Testing
- [ ] Summary card menampilkan total entries benar
- [ ] "Last 7 days" count akurat
- [ ] Mood bar chart tampil untuk setiap mood
- [ ] Bar length proporsional dengan jumlah entries
- [ ] Count number di kanan bar benar
- [ ] Donut chart tampil dengan warna matching
- [ ] Legend tampil dengan percentage benar
- [ ] Add entry baru → statistics update realtime
- [ ] Delete entry → statistics update

### ✅ Entry CRUD Testing

**Create:**
- [ ] FAB (+) → New Entry screen
- [ ] Title & Content kosong
- [ ] Default mood: 😊
- [ ] Input validation (title & content required)
- [ ] Tap Save → insert ke Room
- [ ] Navigate ke detail entry baru
- [ ] Entry muncul di Home & Calendar

**Read:**
- [ ] Home list tampilkan semua entries
- [ ] Tap entry → detail screen tampil
- [ ] Full content readable
- [ ] Mood emoji benar
- [ ] Timestamp formatted benar

**Update:**
- [ ] Detail → tap Edit (✏️)
- [ ] Form pre-filled dengan data existing
- [ ] Edit title/content/mood
- [ ] Tap Save → update di Room
- [ ] Kembali ke detail dengan data baru
- [ ] Perubahan muncul di Home & Calendar

**Delete:**
- [ ] Detail → tap ⋯ → Delete
- [ ] Confirmation dialog muncul
- [ ] Tap "Yes" → entry terhapus dari Room
- [ ] Navigate kembali ke Home
- [ ] Entry hilang dari Home & Calendar

### ✅ Navigation Testing
- [ ] Bottom nav 4 tabs berfungsi
- [ ] Tap Home tab → HomeScreen
- [ ] Tap Calendar tab → CalendarScreen
- [ ] Tap Insights tab → InsightsScreen
- [ ] Tap Settings tab → SettingsScreen
- [ ] FAB (+) muncul di tab utama
- [ ] FAB hidden di detail/edit/new screen
- [ ] Bottom bar hidden di onboarding
- [ ] Bottom bar hidden di detail/edit/new
- [ ] Back button (←) navigate benar
- [ ] Back button system navigate benar
- [ ] Deep navigation tidak crash

### ✅ UI/UX Testing
- [ ] Material 3 theme applied (purple primary)
- [ ] Typography konsisten
- [ ] Spacing & padding rapi
- [ ] Touch targets cukup besar (min 48dp)
- [ ] Scrolling smooth di semua screen
- [ ] No text overflow
- [ ] Icons tampil benar
- [ ] Colors kontras & readable

### ✅ Responsiveness Testing
- [ ] Portrait mode → layout rapi
- [ ] Landscape mode → layout adapt
- [ ] Rotasi screen → state tidak hilang
- [ ] Small screen (phone) → UI tidak terpotong
- [ ] Large screen (tablet) → UI utilize space

### ✅ Edge Cases Testing
- [ ] Database kosong → empty state handling
- [ ] Very long title → ellipsize benar
- [ ] Very long content → scroll benar
- [ ] 100+ entries → performance OK
- [ ] Spam click buttons → tidak crash
- [ ] Fast navigation → tidak crash
- [ ] Memory pressure → app stabil

### ✅ DataStore Testing
- [ ] Save user name → tersimpan
- [ ] Load user name → tampil di greeting
- [ ] Onboarding flag set → tidak muncul lagi
- [ ] Clear app data → onboarding reset
- [ ] Backup exclude works (reinstall = reset)

---

## 🐛 Troubleshooting

### Issue: Room Compiler Crash (Windows)
**Error:**
```
java.io.IOException: The temporary upload location ... is not valid
```

**Solution:**
1. Buat folder secara manual:
```bash
mkdir C:\temp\sqlite
```

2. Pastikan `gradle.properties` contains:
```properties
org.gradle.jvmargs=-Xmx2048m -Djava.io.tmpdir=C:\\temp\\sqlite
```

3. Sync Gradle → Clean → Rebuild

---

### Issue: KSP vs KAPT Conflict
**Error:**
```
Cannot use both kapt and ksp in the same module
```

**Solution:**
Pilih salah satu. Proyek ini menggunakan **KSP** (recommended):

```gradle
plugins {
    id("com.google.devtools.ksp")  // ✅ Use this
    // id("kotlin-kapt")  // ❌ Remove this
}

dependencies {
    ksp("androidx.room:room-compiler:2.6.1")  // ✅
    // kapt("androidx.room:room-compiler:2.6.1")  // ❌
}
```

---

### Issue: java.time API Not Available (minSdk 24)
**Error:**
```
java.time.LocalDate not found
```

**Solution:**
Enable core library desugaring:

```gradle
android {
    compileOptions {
        isCoreLibraryDesugaringEnabled = true
    }
}

dependencies {
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.0.4")
}
```

---

### Issue: Navigation StartDestination Error
**Symptom:** App crash saat launch dengan "IllegalArgumentException: navigation destination ... is not a direct child of this NavHost"

**Solution:**
Pastikan `startDestination` valid:

```kotlin
NavHost(
    navController = navController,
    startDestination = if (hasCompletedOnboarding) Routes.HOME 
                      else Routes.ONBOARD_WELCOME  // Must exist in graph
) {
    composable(Routes.ONBOARD_WELCOME) { /* ... */ }
    composable(Routes.HOME) { /* ... */ }
    // ...
}
```

---

### Issue: Flow Not Updating UI
**Symptom:** Database berubah tapi UI tidak update

**Solution:**
Gunakan `collectAsState()` untuk Flow di Composable:

```kotlin
@Composable
fun CalendarScreen(viewModel: CalendarViewModel) {
    val diaryByDate by viewModel.diaryByDate.collectAsState()
    
    // UI akan auto-recompose saat diaryByDate berubah
}
```

DAO harus return `Flow`:
```kotlin
@Query("SELECT * FROM diary_entries")
fun observeAll(): Flow<List<DiaryEntry>>  // ✅ Flow
// fun getAll(): List<DiaryEntry>  // ❌ Tidak reactive
```

---

### Issue: DataStore Not Persisting
**Symptom:** User name atau onboarding flag hilang setelah close app

**Solution:**
Pastikan menggunakan `edit()` dengan suspend:

```kotlin
suspend fun saveUserName(name: String) {
    dataStore.edit { preferences ->
        preferences[NAME_KEY] = name
    }
}
```

Collect Flow dengan lifecycle-aware:
```kotlin
val userName by userPrefsRepository.userNameFlow
    .collectAsState(initial = null)
```

---

### Issue: Onboarding Loop (Muncul Terus)
**Symptom:** Setelah selesai onboarding, app restart → onboarding muncul lagi

**Solution:**
Pastikan flag `onboarding_completed` di-set setelah step terakhir:

```kotlin
// Di StartJournalingScreen, tombol "Got it!"
Button(
    onClick = {
        onSetOnboardingCompleted()  // Set flag = true
        navController.navigate(Routes.HOME) {
            popUpTo(0)  // Clear onboarding stack
        }
    }
) {
    Text("Got it!")
}
```

Di MainActivity:
```kotlin
val hasCompletedOnboarding by userPrefsRepository
    .onboardingCompletedFlow
    .collectAsState(initial = false)
```

---

### Issue: Build Error - Duplicate Class
**Error:**
```
Duplicate class kotlin.collections.* found in modules
```

**Solution:**
Pastikan Kotlin version consistent di semua plugins:

```gradle
// Project level build.gradle.kts
plugins {
    id("org.jetbrains.kotlin.android") version "2.0.21" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.21" apply false
    id("com.google.devtools.ksp") version "2.0.21-1.0.28" apply false
}
```

---

### Issue: Launcher Icon Not Showing
**Symptom:** App installed tapi icon default/blank

**Solution:**
1. Check `AndroidManifest.xml`:
```xml
<application
    android:icon="@mipmap/ic_launcher"
    android:roundIcon="@mipmap/ic_launcher_round">
```

2. Ensure `ic_launcher.*` files exist di semua `mipmap-*` folders

3. Uninstall app → Clean → Rebuild → Install again

---

## 📚 Resources & References

### Official Documentation
- [Android Developers](https://developer.android.com)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Room Database](https://developer.android.com/training/data-storage/room)
- [DataStore](https://developer.android.com/topic/libraries/architecture/datastore)
- [Navigation Compose](https://developer.android.com/jetpack/compose/navigation)
- [Material 3 Design](https://m3.material.io)
- [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)
- [Kotlin Flow](https://kotlinlang.org/docs/flow.html)

### Tutorials & Guides
- [Room with Compose](https://developer.android.com/codelabs/android-room-with-a-view-kotlin)
- [Compose State](https://developer.android.com/jetpack/compose/state)
- [MVVM Architecture](https://developer.android.com/topic/architecture)
- [Repository Pattern](https://developer.android.com/codelabs/basic-android-kotlin-compose-add-repository)

### Libraries Used
- [Room ORM](https://developer.android.com/training/data-storage/room)
- [DataStore Preferences](https://developer.android.com/topic/libraries/architecture/datastore)
- [Navigation Compose](https://developer.android.com/jetpack/compose/navigation)
- [Kotlin Coroutines](https://github.com/Kotlin/kotlinx.coroutines)
- [Material Icons](https://fonts.google.com/icons)

---

## 🤝 Contributing

Contributions are welcome! Jika Anda menemukan bug atau ingin menambah fitur:

### How to Contribute

1. **Fork** repository
2. Create **feature branch**
   ```bash
   git checkout -b feature/AmazingFeature
   ```
3. **Commit** changes
   ```bash
   git commit -m 'Add some AmazingFeature'
   ```
4. **Push** to branch
   ```bash
   git push origin feature/AmazingFeature
   ```
5. Open **Pull Request**

### Contribution Guidelines

- Follow existing code style & architecture
- Add comments untuk logic kompleks
- Update README jika menambah fitur baru
- Test thoroughly sebelum submit PR
- Gunakan conventional commits:
  - `feat:` untuk fitur baru
  - `fix:` untuk bug fixes
  - `docs:` untuk documentation
  - `refactor:` untuk code refactoring
  - `test:` untuk testing

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

```
MIT License

Copyright (c) 2025 Minda App

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

---

## 👨‍💻 Author

ALYA NUR MEDINA (230104040226) - TI23A
**Mobile Programming Practicum #6**  
**Lecturer:** Muhayat, M.IT  
**Institution:** Universitas Antasari  
**Duration:** 1×120 menit

---

## 🙏 Acknowledgments

- **Muhayat, M.IT** - Dosen Pengampu Mobile Programming
- **Universitas Antasari** - Institution support
- **Android Community** - Resources and inspiration
- **Material Design Team** - Design system guidelines
- **Room Team** - Excellent ORM library

---

## 📝 Changelog

### Version 1.0.0 (2025-01-xx)

#### Features
- ✨ Room ORM integration untuk offline database
- ✨ 4-step onboarding flow dengan DataStore
- ✨ CRUD lengkap untuk diary entries
- ✨ Calendar view dengan grid & dot indicators
- ✨ Insights screen dengan mood statistics
- ✨ Settings screen dengan multiple sections
- ✨ Bottom navigation dengan custom FAB slot
- ✨ Real-time UI updates dengan Flow
- ✨ Material 3 design system
- ✨ Privacy-by-design (100% offline)

#### Technical
- ✅ MVVM + Repository architecture
- ✅ Kotlin Coroutines & Flow
- ✅ KSP compiler untuk Room
- ✅ Core library desugaring (java.time API)
- ✅ Adaptive launcher icon
- ✅ Backup rules untuk DataStore

---

## 🎯 Future Enhancements

### Planned Features (v1.1)
- [ ] **Export/Import** - Backup data ke JSON/CSV
- [ ] **Search** - Advanced search dengan filter
- [ ] **Categories/Tags** - Organize entries dengan tags
- [ ] **Rich Text Editor** - Bold, italic, bullet points
- [ ] **Image Attachments** - Attach photos ke entries
- [ ] **Daily Reminders** - Notification untuk menulis
- [ ] **Themes** - Light/Dark mode + custom colors
- [ ] **Password Lock** - Biometric authentication
- [ ] **Cloud Sync** - Optional backup ke cloud
- [ ] **Widgets** - Home screen widget

### Technical Improvements
- [ ] **Unit Tests** - ViewModel & Repository tests
- [ ] **UI Tests** - Compose testing
- [ ] **Database Migration** - Proper version management
- [ ] **Performance** - Lazy loading untuk large datasets
- [ ] **Accessibility** - TalkBack support
- [ ] **Localization** - Multi-language support
- [ ] **CI/CD** - Automated testing & deployment

---

<div align="center">

**⭐ Star this repository if you find it helpful! ⭐**

---

Made with ❤️ for Mobile Programming Education

**"Your mind, in one place."**

</div>
