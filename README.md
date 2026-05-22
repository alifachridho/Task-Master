# Task Master - Android To-Do List App

[![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)]()
[![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)]()
[![Material Design 3](https://img.shields.io/badge/Material%20Design%203-3DDC84?style=for-the-badge)]()

**Task Master** adalah aplikasi to-do list native Android dengan design Material Design 3, dilengkapi dengan fitur-fitur canggih seperti pengingat push notification, kategori/tag, prioritas, recurring tasks, dark mode, dan widget support.

## 🌟 Fitur Utama

### ✨ Core Features
- 📝 **Manajemen Task Lengkap** - Tambah, edit, hapus, dan tandai task sebagai selesai
- 🎨 **Material Design 3** - UI modern dengan desain terbaru Material Design
- 🌙 **Dark Mode** - Dukungan penuh untuk dark mode dengan preferensi pengguna

### 🎯 Advanced Features
- 📂 **Kategori Task** - Kelompokkan task berdasarkan kategori
- 🏷️ **Tag Support** - Tambahkan multiple tags untuk setiap task
- 🔴 **Priority Levels** - Tiga level prioritas: Low, Medium, High
- 🔁 **Recurring Tasks** - Support untuk recurring harian, mingguan, dan bulanan
- ⏰ **Smart Reminder** - Pengingat otomatis dengan push notification
- 🔔 **Push Notification** - Notifikasi dengan sound alert dan vibration
- 🎵 **Sound Alert** - Default notification sound dan custom vibration

### 🌍 Localization
- 🇬🇧 **English** - Full English support
- 🇮🇩 **Bahasa Indonesia** - Dukungan lengkap untuk Bahasa Indonesia
- 🔄 **Easy Language Switch** - Ganti bahasa kapan saja dari settings

### 🏠 Widget Support
- 📱 **Home Screen Widget** - Quick access ke aplikasi dari home screen
- 🔧 **Resizable Widget** - Widget dapat di-resize sesuai kebutuhan

### 💾 Storage
- 🗄️ **Local Database** - Penyimpanan data lokal menggunakan Room Database
- 💫 **Data Persistence** - Semua data tersimpan aman dan offline

## 🛠️ Tech Stack

- **Language**: Kotlin
- **UI Framework**: Android Material Design 3
- **Database**: Room Database
- **Preferences**: DataStore
- **Notification**: Android Notification API
- **Reminder**: AlarmManager
- **Architecture**: MVVM Pattern
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)

## 📁 Struktur Project

```
Task-Master/
├── app/
│   └── src/main/
│       ├── java/com/alifachridho/taskmaster/
│       │   ├── MainActivity.kt              # Activity utama
│       │   ├── model/
│       │   │   └── Task.kt                  # Data class & enums
│       │   ├── database/
│       │   │   ├── AppDatabase.kt           # Database setup
│       │   │   └── TaskDao.kt               # Data Access Object
│       │   ├── notification/
│       │   │   ├── ReminderReceiver.kt      # Broadcast Receiver
│       │   │   └── ReminderManager.kt       # Alarm Manager
│       │   ├── preferences/
│       │   │   └── PreferencesManager.kt    # DataStore Management
│       │   ├── adapter/
│       │   │   └── TaskAdapter.kt           # RecyclerView Adapter
│       │   ├── ui/
│       │   │   ├── AddTaskBottomSheet.kt    # Add/Edit Task Dialog
│       │   │   └── SettingsBottomSheet.kt   # Settings Dialog
│       │   └── widget/
│       │       └── TaskWidgetProvider.kt    # Widget Provider
│       ├── res/
│       │   ├── layout/                      # Layout files
│       │   ├── menu/                        # Menu resources
│       │   ├── values/                      # Strings & resources
│       │   ├── values-id/                   # Indonesian localization
│       │   ├── drawable/                    # Icons
│       │   └── xml/                         # Widget info
│       └── AndroidManifest.xml
├── build.gradle
├── settings.gradle
└── .gitignore
```

## 🚀 Setup & Installation

### Requirements
- Android Studio Flamingo atau lebih baru
- Gradle 8.0+
- Kotlin 1.8+
- JDK 11+
- Min SDK: 24 (Android 7.0)
- Target SDK: 34 (Android 14)

### Steps

1. **Clone Repository**
   ```bash
   git clone https://github.com/alifachridho/Task-Master.git
   cd Task-Master
   ```

2. **Buka di Android Studio**
   - File > Open > Pilih folder Task-Master
   - Tunggu Gradle sync selesai

3. **Run Aplikasi**
   - Pilih device atau emulator (Min API 24)
   - Klik Run atau tekan Shift + F10

## 🔐 Permissions

Aplikasi memerlukan permissions berikut:

```xml
<uses-permission android:name="android.permission.POST_NOTIFICATIONS" />
<uses-permission android:name="android.permission.VIBRATE" />
<uses-permission android:name="android.permission.SCHEDULE_EXACT_ALARM" />
```

## 📖 Panduan Penggunaan

### 1️⃣ Membuat Task Baru
- Tap tombol **FAB (+)** di layar utama
- Masukkan:
  - **Judul** (required)
  - **Deskripsi** (optional)
  - **Kategori** (default: "General")
  - **Tags** (optional, pisahkan dengan koma)
  - **Prioritas** (Low/Medium/High)
  - **Recurring** (None/Daily/Weekly/Monthly)
  - **Due Date** (required)
  - **Reminder Time** (optional)
- Tap **Save**

### 2️⃣ Edit Task
- Tap tombol **Edit** pada task card
- Update informasi task
- Tap **Save** untuk menyimpan perubahan

### 3️⃣ Tandai Selesai
- Centang **checkbox** pada task card untuk menandai selesai
- Uncek checkbox untuk menandai belum selesai

### 4️⃣ Hapus Task
- Tap tombol **Delete** pada task card
- Atau gunakan menu **Delete All Tasks** dari settings

### 5️⃣ Filter & Kategori
- Task ditampilkan dengan kategorinya
- Gunakan category field saat membuat task untuk pengelompokan

### 6️⃣ Reminder & Notification
- Atur waktu reminder saat membuat/edit task
- Pada waktu yang ditentukan, aplikasi akan:
  - Menampilkan push notification
  - Memutar default notification sound
  - Memberikan vibration pattern
- Recurring tasks akan menampilkan reminder sesuai jadwal

### 7️⃣ Dark Mode
- Buka Settings dari menu hamburger
- Toggle **Dark Mode** sesuai preferensi
- Perubahan diterapkan secara real-time

### 8️⃣ Ganti Bahasa
- Buka Settings dari menu hamburger
- Pilih bahasa di bawah **Language**:
  - **English** - Untuk Bahasa Inggris
  - **Bahasa Indonesia** - Untuk Bahasa Indonesia
- Interface akan berubah sesuai pilihan

### 9️⃣ Widget
- Long press di home screen
- Pilih "Widgets"
- Cari dan add "Task Master" widget
- Tap widget untuk membuka aplikasi

## 💻 Development Guide

### Menambah Fitur Baru

#### 1. Tambah Column di Database
```kotlin
// Dalam Task.kt
data class Task(
    // ... existing fields
    val newField: String = "default"
)
```

#### 2. Update DAO Queries
```kotlin
// Dalam TaskDao.kt
@Query("SELECT * FROM tasks WHERE newField = :value")
fun getTasksByNewField(value: String): Flow<List<Task>>
```

#### 3. Update Database Version
```kotlin
// Dalam AppDatabase.kt
@Database(entities = [Task::class], version = 3) // Increment version
```

#### 4. Update UI
- Tambah UI element di layout file
- Update Activity/Fragment untuk menangani user input

#### 5. Sinkronisasi dengan Logic
- Update DAO untuk query baru
- Update ViewModel/Activity dengan business logic

### Build APK

**Debug APK**
```bash
./gradlew assembleDebug
```

**Release APK** (butuh signing key)
```bash
./gradlew assembleRelease
```

## 🔧 Troubleshooting

### ❌ Notification tidak muncul
- ✅ Pastikan permission `POST_NOTIFICATIONS` sudah granted (Android 13+)
- ✅ Cek notification settings di device
- ✅ Pastikan reminder time sudah dipilih saat membuat task
- ✅ Verifikasi device tidak dalam Do Not Disturb mode

### ❌ Reminder tidak trigger
- ✅ Pastikan device tidak dalam Doze mode
- ✅ Cek battery saver settings
- ✅ Verify alarm permission di app settings
- ✅ Pastikan reminder time di masa depan

### ❌ Database error
- ✅ Clear app data: Settings > Apps > Task Master > Storage > Clear Data
- ✅ Rebuild project: Build > Clean Project > Rebuild
- ✅ Uninstall dan reinstall app

### ❌ Dark mode tidak berubah
- ✅ Verifikasi device support dynamic theme
- ✅ Restart aplikasi
- ✅ Clear app cache

### ❌ Bahasa tidak berubah
- ✅ Pastikan resource file exists (values-id/strings.xml)
- ✅ Restart aplikasi
- ✅ Clear app data dan restart

## 🎯 Roadmap

- [x] Kategori/Tag untuk tasks
- [x] Priority levels
- [x] Recurring tasks
- [x] Dark mode improvements
- [x] Widget support
- [x] Multi-language (English & Indonesian)
- [ ] Cloud sync (Firebase)
- [ ] Collaboration features
- [ ] Export tasks (PDF/CSV)
- [ ] Advanced analytics
- [ ] Subtasks support
- [ ] Custom themes
- [ ] Integration dengan calendar
- [ ] Voice-to-text untuk task creation

## 🤝 Contributing

Jika ingin berkontribusi:

1. Fork repository
2. Buat branch fitur (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add AmazingFeature'`)
4. Push ke branch (`git push origin feature/AmazingFeature`)
5. Buka Pull Request

## 📝 License

Project ini menggunakan MIT License. Lihat file `LICENSE` untuk detail.

## 👤 Author

**Alifa Chridho**
- GitHub: [@alifachridho](https://github.com/alifachridho)
- Location: Indonesia

---

**Dibuat dengan ❤️ untuk membuat task management menjadi mudah dan produktif**

## 📞 Support

Jika Anda mengalami masalah atau memiliki saran:
- Buat Issue di [GitHub Issues](https://github.com/alifachridho/Task-Master/issues)
- Email: support@taskmaster.com (jika tersedia)

---

**Terima kasih telah menggunakan Task Master!** 🎉
