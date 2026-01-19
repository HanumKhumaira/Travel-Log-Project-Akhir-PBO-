# 🚀 Quick Start Guide - Travel Journal Application

## Prerequisites Check ✅
- [ ] PostgreSQL installed and running
- [ ] Database `travel_db` created
- [ ] Java 11+ installed
- [ ] JavaFX SDK 25.0.1 available

## First Time Setup (5 menit)

### 1. Create Database
```sql
CREATE DATABASE travel_db;
```

### 2. Check Credentials
File: `src/app/model/DatabaseKoneksi.java`
- HOST: `localhost:5432`
- USER: `postgres` (or your username)
- PASSWORD: `151515` (or your password)
- DATABASE: `travel_db`

### 3. Run Application
```powershell
cd D:\JavaFXFXMLProject
.\vscode\build.ps1
# Or: powershell -NoProfile -ExecutionPolicy Bypass -File .vscode/build.ps1
```

## Expected Startup Log
```
✓ Berhasil terhubung ke database PostgreSQL!
✓ Tabel 'travels' siap digunakan!
[Travel Journal GUI opens]
```

## Application Features

### 📝 Add Journal
1. Fill in all fields (Trip Type, Name, Date, Place, Duration, Mood, Weather)
2. Add Expectations & Reality
3. Optionally upload a photo
4. Click "Save" button
5. ✓ Journal saved to database

### 👀 View Journals
1. Click "View All" button
2. All journals from database appear in right panel
3. Shows mood summary with statistics
4. Click on a journal entry to see photo (if attached)

### 🗑️ Delete Journal
1. Note the journal number [#0], [#1], etc.
2. Enter the number in "Delete #:" field
3. Click "Delete" button
4. ✓ Journal removed from database

### 📸 Photo Management
- Click "📤 Upload Photo" to select image from computer
- Photo path saved to database
- Click "✕ Clear Photo" to remove selection before saving
- Photos persist in database even after app closes

### ⭐ Rating System
- Use slider to rate journey (1-5 stars)
- Rating automatically displayed with stars
- Rating saved to database

## Database Schema

Table: `travels`
```
Column          | Type      | Description
----------------|-----------|------------------
id              | SERIAL    | Primary key
travel_type     | VARCHAR   | Personal, Family, Holiday, Business
name            | VARCHAR   | Journey name
travel_date     | VARCHAR   | Date (dd/MM/yyyy format)
place           | VARCHAR   | Destination
duration        | VARCHAR   | e.g., "3 days 2 nights"
mood            | VARCHAR   | Happy, Calm, Excited, Tired
weather         | VARCHAR   | Sunny, Rainy, Cloudy, Windy
expectation     | TEXT      | What you expected
reality         | TEXT      | What actually happened
rating          | INTEGER   | 1-5 stars
note            | TEXT      | Additional notes/memories
photo_path      | VARCHAR   | File path to uploaded photo
```

## Important Notes

⚠️ **Before Running:**
- Make sure PostgreSQL is running
- Database `travel_db` must exist
- Check username/password in DatabaseKoneksi.java

💾 **Data Storage:**
- All journals stored in PostgreSQL
- Data persists after app closes
- No data lost if app crashes (database is persistent)

🐛 **If Issues Occur:**
1. Check PostgreSQL is running: `net start postgresql-x64-15`
2. Verify database exists: `psql -U postgres -l | findstr travel_db`
3. Verify credentials in DatabaseKoneksi.java
4. Check console output for error messages

## Useful PostgreSQL Commands

```powershell
# Connect to database
psql -U postgres -d travel_db

# List all journals
SELECT id, name, travel_date, place FROM travels;

# Count journals
SELECT COUNT(*) FROM travels;

# Delete all journals (⚠️ Careful!)
DELETE FROM travels;

# Drop table
DROP TABLE travels;

# Exit psql
\q
```

## File Structure
```
src/app/
├── Main.java                    ← Application entry point
├── controller/
│   └── TravelController.java    ← GUI logic
├── model/
│   ├── DatabaseKoneksi.java     ← Database connection
│   ├── TravelManager.java       ← Database operations
│   └── PersonalTravel.java      ← Data model
└── view/
    ├── TravelView.fxml         ← GUI layout
    └── styles.css              ← Styling

lib/
└── postgresql-42.7.9.jar       ← PostgreSQL driver

.vscode/
└── build.ps1                   ← Build & run script
```

## Next Steps

1. ✅ Setup database (see POSTGRES_SETUP.md)
2. ✅ Run application
3. ✅ Add test journal
4. ✅ View journals
5. ✅ Delete a journal
6. ✅ Upload a photo
7. ✅ Check database directly

**Enjoy documenting your adventures! ✈️🌍🎉**
