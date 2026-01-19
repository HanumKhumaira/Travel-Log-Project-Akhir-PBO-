@echo off
REM Travel Journal Application - Run Script

echo.
echo ========================================
echo  Travel Journal Application
echo ========================================
echo.

REM Start PostgreSQL if not running
echo Starting PostgreSQL service...
net start postgresql-x64-15 >nul 2>&1

REM Create output directory
if not exist "out\app\view" mkdir "out\app\view"

REM Copy FXML
echo Copying FXML file...
copy "src\app\view\TravelView.fxml" "out\app\view\TravelView.fxml" >nul

REM Run application
echo.
echo Starting Travel Journal Application...
echo.

java --module-path "D:\javafx-sdk-25.0.1\lib" ^
     --add-modules javafx.controls,javafx.fxml ^
     -cp "out;lib\*" app.Main

echo.
echo Application closed.
pause
