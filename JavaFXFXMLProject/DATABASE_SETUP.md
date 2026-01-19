# Travel Journal - Database Setup Guide

## Prerequisites
- PostgreSQL 12 atau lebih baru
- Java 11 atau lebih baru
- JavaFX SDK 25.0.1

## Database Configuration

### 1. Create Database in PostgreSQL
Buka PostgreSQL shell atau pgAdmin, lalu jalankan:

```sql
CREATE DATABASE travel_db;
```

### 2. Update Connection Credentials (Optional)
Jika Anda menggunakan username atau password yang berbeda, edit file:
**`src/app/model/DatabaseKoneksi.java`**

```java
private static final String URL = "jdbc:postgresql://localhost:5432/travel_db";
private static final String USER = "postgres";           // Ganti dengan username Anda
private static final String PASSWORD = "151515";         // Ganti dengan password Anda
```

### 3. Run Application
Aplikasi akan secara otomatis:
- ✓ Terhubung ke database PostgreSQL
- ✓ Membuat tabel `travels` jika belum ada
- ✓ Siap menyimpan journal ke database

```powershell
cd D:\JavaFXFXMLProject
powershell -NoProfile -ExecutionPolicy Bypass -File .vscode/build.ps1
```

## Database Schema

Tabel `travels` akan dibuat otomatis dengan struktur:

```sql
CREATE TABLE travels (
    id SERIAL PRIMARY KEY,
    travel_type VARCHAR(50),
    name VARCHAR(255),
    travel_date VARCHAR(50),
    place VARCHAR(255),
    duration VARCHAR(100),
    mood VARCHAR(50),
    weather VARCHAR(50),
    expectation TEXT,
    reality TEXT,
    rating INTEGER,
    note TEXT,
    photo_path VARCHAR(500)
);
```

## Features
✨ Semua journal disimpan ke PostgreSQL database
✨ Support upload foto
✨ Delete journal
✨ View all journal dengan mood summary
✨ Rating system dengan star display

## Troubleshooting

### Error: "Gagal koneksi: FATAL: database 'travel_db' does not exist"
**Solusi:** Buat database terlebih dahulu:
```sql
CREATE DATABASE travel_db;
```

### Error: "Gagal koneksi: FATAL: password authentication failed"
**Solusi:** Periksa username dan password di `DatabaseKoneksi.java`

### Error: "Gagal koneksi: Connection refused"
**Solusi:** Pastikan PostgreSQL service sudah running:
- Windows: Cek di Services (postgresql-x64-xx)
- Or restart: `net start postgresql-x64-15` (sesuaikan versi)

## Notes
- PostgreSQL JDBC driver sudah include di folder `lib/`
- Aplikasi membuat tabel otomatis saat pertama kali dijalankan
- Data disimpan ke database, tidak hilang saat aplikasi ditutup
