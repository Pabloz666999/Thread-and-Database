# 🎯 CYBER HEIST SIMULATOR

### Multithreading + JDBC Project (Hacker Team Simulation)

Simulasi serangan cyber oleh tim hacker menggunakan **Java Multithreading** dan **JDBC (MySQL)**.  
Setiap hacker berjalan sebagai **thread terpisah** yang menyerang target bank secara paralel dengan spesialisasi berbeda.

---

## 🎮 Konsep Project

Lima hacker dengan spesialisasi berbeda menyerang database bank secara bersamaan:
- **Phantom** - Firewall Breaker 🔥
- **Cipher** - Encryption Specialist 🔐
- **Shadow** - Data Infiltrator 👤
- **Ghost** - Exploit Hunter 👻
- **Viper** - Network Scanner 🐍

Setiap thread membaca daftar bank dari database dan mensimulasikan proses:
1. **Scanning** - Mencari celah keamanan
2. **Attacking** - Menyerang berdasarkan level keamanan
3. **Extracting** - Mengambil data

---

## 🚀 Fitur Utama

✅ **Multithreading** - 5 threads berjalan paralel  
✅ **JDBC Integration** - Koneksi ke MySQL database  
✅ **Real-time Logging** - Timestamp untuk setiap aksi  
✅ **Security Levels** - Low, Medium, High, Maximum  
✅ **Random Delays** - Simulasi kecepatan berbeda tiap hacker  
✅ **Emoji Indicators** - Visual feedback untuk security level  

---

## 💾 Setup Database

### 1. Install MySQL
- Download XAMPP atau MySQL Workbench
- Start MySQL service

### 2. Jalankan SQL Script
```sql
mysql -u root -p < database_setup.sql
```

### 3. Verifikasi Data
```sql
USE cyber_heist_db;
SELECT * FROM bank_targets;
```

---

## ⚙️ Konfigurasi Project

### 1. Struktur Folder
```
CyberHeistSimulator/
├── src/
│   ├── Main.java
│   ├── Target.java
│   ├── TargetDAO.java
│   ├── HackerThread.java
│   └── DBUtil.java
├── lib/
│   └── mysql-connector-j-8.4.0.jar
├── database_setup.sql
└── README.md
```
---

## 🏃 Cara Menjalankan

### Via Command Line

**Compile:**
```bash
javac -cp ".:lib/mysql-connector-j-8.4.0.jar" src/*.java
```

**Run:**
```bash
java -cp ".:lib/mysql-connector-j-8.4.0.jar:src" Main
```

### Via VS Code

1. Install Extension: "Extension Pack for Java"
2. Tambahkan ke `.vscode/settings.json`:
```json
{
    "java.project.sourcePaths": ["src"],
    "java.project.outputPath": "bin",
    "java.project.referencedLibraries": [
        "lib/**/*.jar"
    ]
}
```
3. Klik Run pada `Main.java`

---

## 📊 Output

![alt text](image.png)

---

## 🧠 Konsep yang Dipelajari

| Konsep | Implementasi |
|--------|--------------|
| **Thread** | HackerThread extends Thread |
| **Multithreading** | 5 threads berjalan paralel |
| **JDBC** | Connection ke MySQL database |
| **DAO Pattern** | TargetDAO untuk database operations |
| **Model Class** | Target sebagai data model |
| **Timestamp** | LocalDateTime untuk logging |
| **Random** | Random delays untuk simulasi |
| **Thread.sleep()** | Delay antar aksi |
| **Thread.join()** | Wait semua thread selesai |

---

## 📝 Tugas Pengembangan (Opsional)

1. **Add Hack Logs** - Simpan setiap aksi ke tabel `hack_logs`
2. **Success Rate** - Tambahkan probabilitas gagal berdasarkan security level
3. **GUI Interface** - Buat tampilan visual dengan Java Swing
4. **Real-time Dashboard** - Monitor progress tiap hacker
5. **Thread Synchronization** - Prevent race condition saat update database

---
