@echo off
REM Runs the Download Folder Sorter with no prompts. Used by Windows Task Scheduler.
cd /d "%~dp0"
"%USERPROFILE%\.jdks\temurin-21.0.8\bin\javaw.exe" -cp target\classes com.downloadsorter.Main --auto
