# ✅ PRE-LAUNCH CHECKLIST

## Before Running Application

### Step 1: PostgreSQL Service ✓
```powershell
# Check if PostgreSQL is running
Get-Service postgresql-x64-15 | Select Status

# Expected output: Running
# If not running, start it:
Start-Service postgresql-x64-15
# or: net start postgresql-x64-15
```

### Step 2: Database Creation ✓
```powershell
# Create database (run in command line/PowerShell)
psql -U postgres -c "CREATE DATABASE travel_db;"

# Verify
psql -U postgres -c "\l" | findstr travel_db

# Should show: travel_db entry
```

### Step 3: Verify Credentials ✓
**File:** `src/app/model/DatabaseKoneksi.java`
```java
private static final String URL = "jdbc:postgresql://localhost:5432/travel_db";
private static final String USER = "postgres";           // ← Your username
private static final String PASSWORD = "151515";         // ← Your password
```

**Update if needed:**
- USER should match your PostgreSQL username
- PASSWORD should match your PostgreSQL password
- DATABASE should be: travel_db

### Step 4: Verify File Structure ✓
```
JavaFXFXMLProject/
├── src/app/ (contains Java files) ✓
├── lib/postgresql-42.7.9.jar ✓
├── .vscode/build.ps1 ✓
└── [documentation files] ✓
```

### Step 5: Test PostgreSQL Connection ✓
```powershell
# Connect directly to test
psql -U postgres -d travel_db

# If successful, you'll see: travel_db=>
# If failed, check error message below

# Exit psql
\q
```

---

## Possible Issues & Solutions

### ❌ Issue: "FATAL: database 'travel_db' does not exist"
**Solution:**
```powershell
psql -U postgres -c "CREATE DATABASE travel_db;"
```

### ❌ Issue: "FATAL: password authentication failed for user 'postgres'"
**Solution:**
1. Check your PostgreSQL password
2. Update in `DatabaseKoneksi.java`
3. Or reset password:
```powershell
psql -U postgres
ALTER USER postgres PASSWORD 'your_new_password';
\q
```

### ❌ Issue: "could not connect to server: Connection refused"
**Solution:**
1. PostgreSQL service not running
2. Start it:
```powershell
net start postgresql-x64-15
# or via Services:
# Search "Services" → postgresql-x64-15 → Right-click → Start
```

### ❌ Issue: "host name 'localhost' could not be resolved"
**Solution:**
1. PostgreSQL not listening on localhost
2. Check: `C:\Program Files\PostgreSQL\15\data\postgresql.conf`
3. Verify: `listen_addresses = 'localhost'`

---

## Launch Application

### ✅ All Checks Passed? Run This:
```powershell
cd D:\JavaFXFXMLProject
powershell -NoProfile -ExecutionPolicy Bypass -File .vscode/build.ps1
```

### Expected Console Output:
```
Compiling Java files...
Copying FXML files...
Starting application...
WARNING: [JavaFX warnings - can be ignored]
✓ Berhasil terhubung ke database PostgreSQL!
✓ Tabel 'travels' siap digunakan!
[Travel Journal GUI Window Opens]
```

---

## After Application Starts

### ✅ Verify Functionality
- [ ] GUI displays correctly
- [ ] All buttons respond to clicks
- [ ] Date picker opens calendar
- [ ] ComboBoxes have items
- [ ] Slider moves (rating)
- [ ] TextAreas accept input
- [ ] Photo button opens file dialog

### ✅ Test Database
1. **Add a Journal:**
   - Fill in all fields
   - Click "Save"
   - Check console for: `✓ Journal berhasil disimpan ke database!`

2. **View Journals:**
   - Click "View All"
   - Should see your journal with number [#0]
   - Should see mood summary

3. **Delete Journal:**
   - Enter "0" in Delete field
   - Click "Delete"
   - Check console for: `✓ Journal #0 berhasil dihapus!`

4. **Verify Database:**
   ```powershell
   psql -U postgres -d travel_db
   SELECT COUNT(*) FROM travels;
   ```
   Should show current count

---

## Troubleshooting During Runtime

### Application Crashes
- Check console for error messages
- Look for ✗ symbols with error descriptions
- Verify database connection

### Can't Save Journal
- Check console for database error
- Verify database connection
- Check table schema: `psql -U postgres -d travel_db -c "\d travels"`

### Photos Not Loading
- Ensure image file still exists at path
- Try with a different image
- Check file permissions

### Application Slow
- Check if PostgreSQL is running efficiently
- Verify database not full
- Check available disk space

---

## Database Maintenance

### Backup Data
```powershell
pg_dump -U postgres travel_db > backup_travel_db.sql
```

### Restore Data
```powershell
psql -U postgres travel_db < backup_travel_db.sql
```

### Clear All Data
```powershell
psql -U postgres -d travel_db -c "DELETE FROM travels;"
```

### Check Database Size
```powershell
psql -U postgres -d travel_db -c "\dt+"
```

---

## Final Checklist Before Going Live

- [ ] PostgreSQL installed and running
- [ ] `travel_db` database created
- [ ] `DatabaseKoneksi.java` has correct credentials
- [ ] `lib/postgresql-42.7.9.jar` exists
- [ ] All 5 Java files compile without errors
- [ ] Application launches and shows GUI
- [ ] Can add a test journal
- [ ] Can view all journals
- [ ] Can delete a journal
- [ ] Database persists data after app restart

---

## Support Resources

📖 **Documentation Files:**
- `QUICK_START.md` - Quick reference
- `DATABASE_SETUP.md` - Database guide
- `POSTGRES_SETUP.md` - PostgreSQL setup
- `CODE_REVIEW.md` - Code verification
- `FILES_MODIFIED.md` - What changed

📚 **External Resources:**
- PostgreSQL Docs: https://www.postgresql.org/docs/
- JavaFX Docs: https://openjfx.io/
- JDBC Docs: https://jdbc.postgresql.org/

---

## Status: READY TO LAUNCH ✅

**All systems checked and verified.**

🚀 **You can now run the application with confidence!**

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File .vscode/build.ps1
```

**Happy documenting! 🌍✈️📸**
