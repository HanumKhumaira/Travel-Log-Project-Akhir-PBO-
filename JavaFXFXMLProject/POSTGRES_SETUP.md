# PostgreSQL Setup Checklist

## Step-by-Step Database Setup

### 1️⃣ Verify PostgreSQL Installation
```powershell
# Check if PostgreSQL is installed
psql --version

# Should show: psql (PostgreSQL) 12.x or higher
```

### 2️⃣ Start PostgreSQL Service (Windows)
```powershell
# Start service
net start postgresql-x64-15

# Or manually start via Services app
# Search "Services" → Find "postgresql-x64-15" → Right-click → Start
```

### 3️⃣ Create Database
```powershell
# Open PostgreSQL prompt
psql -U postgres

# Inside psql:
CREATE DATABASE travel_db;

# Verify
\l

# Should show travel_db in the list
```

### 4️⃣ Update Credentials (If Needed)
Edit `src/app/model/DatabaseKoneksi.java`:
```java
private static final String URL = "jdbc:postgresql://localhost:5432/travel_db";
private static final String USER = "postgres";           // Your PostgreSQL username
private static final String PASSWORD = "151515";         // Your PostgreSQL password
```

### 5️⃣ Run the Application
```powershell
cd D:\JavaFXFXMLProject
powershell -NoProfile -ExecutionPolicy Bypass -File .vscode/build.ps1
```

### ✅ Expected Output
```
Compiling Java files...
Copying FXML files...
Starting application...
✓ Berhasil terhubung ke database PostgreSQL!
✓ Tabel 'travels' siap digunakan!
[GUI Window Opens]
```

### ❌ Troubleshooting

#### Problem: "FATAL: database 'travel_db' does not exist"
```powershell
# Solution: Create the database
psql -U postgres -c "CREATE DATABASE travel_db;"
```

#### Problem: "FATAL: password authentication failed"
- Check your PostgreSQL password
- Update it in `DatabaseKoneksi.java`
- Or reset password:
```powershell
psql -U postgres
ALTER USER postgres PASSWORD 'newpassword';
```

#### Problem: "psql: error: could not translate host name"
- PostgreSQL service not running
- Start it: `net start postgresql-x64-15`

#### Problem: "Connection refused"
- PostgreSQL not listening on localhost:5432
- Check PostgreSQL config: `C:\Program Files\PostgreSQL\15\data\postgresql.conf`
- Verify `listen_addresses = 'localhost'`

### 🔍 Verify Database is Working
```powershell
# Connect to the database
psql -U postgres -d travel_db

# List tables
\dt

# Should show: travels table

# Check table structure
\d travels

# Should show all columns
```

### 📝 Default Credentials
- Host: `localhost`
- Port: `5432`
- Database: `travel_db`
- User: `postgres`
- Password: `151515` (or your set password)

### ✨ If Everything Works
- GUI will display correctly
- You can save journals → Stored in database
- You can view journals → Retrieved from database
- You can delete journals → Deleted from database
- All data persists after app restart

**You're all set! 🎉**
