@echo off
echo ========================================
echo    TodoApp GitHub Deployment Script
echo ========================================
echo.

echo Checking if Git is installed...
git --version >nul 2>&1
if errorlevel 1 (
    echo ERROR: Git is not installed or not in PATH
    echo Please install Git from: https://git-scm.com/download/windows
    echo Then run this script again.
    pause
    exit /b 1
)

echo Git is installed. Proceeding with deployment...
echo.

echo Initializing Git repository...
git init

echo Adding all files to Git...
git add .

echo Committing files...
git commit -m "Initial commit: Complete TodoApp Java project with OOP implementation"

echo Adding GitHub remote repository...
git remote add origin https://github.com/anshika-2506/To-Do-List.git

echo Setting main branch...
git branch -M main

echo Pushing to GitHub...
echo NOTE: You may be prompted for GitHub credentials
echo Use your GitHub username and Personal Access Token (not password)
git push -u origin main

if errorlevel 1 (
    echo.
    echo ERROR: Push failed. This might be due to:
    echo 1. Authentication issues - use Personal Access Token
    echo 2. Repository already has content - try force push
    echo 3. Network connectivity issues
    echo.
    echo To force push (WARNING: This will overwrite existing content):
    echo git push -u origin main --force
    echo.
    pause
    exit /b 1
)

echo.
echo ========================================
echo    DEPLOYMENT SUCCESSFUL!
echo ========================================
echo.
echo Your TodoApp has been deployed to:
echo https://github.com/anshika-2506/To-Do-List
echo.
echo What to do next:
echo 1. Visit your repository URL above
echo 2. Check that all files are visible
echo 3. Verify the README.md displays correctly
echo 4. Enable Issues and Discussions in Settings
echo.
pause
