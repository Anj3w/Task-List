@echo off

rem blocker.sh - Process killer for gaming applications
rem Used within CommandLineInterface.java when an urgent task is detected

rem Script to kill gaming applications
echo "Urgent task detected. Blocking gaming applications..."

taskkill /F /IM "steam.exe" 2>nul
taskkill /F /IM "Battle.net.exe" 2>nul
taskkill /F /IM "EpicGamesLauncher.exe" 2>nul
taskkill /F /IM "RiotClientServices.exe" 2>nul

echo "Gaming applications have been blocked."
echo "Focus on your tasks."
exit /b 0