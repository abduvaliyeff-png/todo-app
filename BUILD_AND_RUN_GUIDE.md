# Step-by-Step Guide: Build and Run TodoApp in Android Studio

## 📋 Prerequisites Checklist

Before we start, make sure you have:
- [ ] Android Studio installed (Hedgehog 2023.1.1 or newer)
- [ ] Extracted the TodoApp.zip file
- [ ] Internet connection (for downloading dependencies)

---

## 🚀 STEP-BY-STEP INSTRUCTIONS

### STEP 1: Open the Project

1. **Launch Android Studio**

2. **Open the project:**
   - Click **"Open"** on the welcome screen
   - OR go to **File → Open**

3. **Navigate to the extracted TodoApp folder**
   - Find where you extracted TodoApp.zip
   - Select the **TodoApp** folder (the one containing `build.gradle.kts`)
   - Click **"OK"**

4. **Trust the project:**
   - When prompted "Trust and Open Project?", click **"Trust Project"**

### STEP 2: Wait for Gradle Sync

This is CRITICAL - don't skip this!

1. **Look at the bottom of Android Studio**
   - You'll see "Gradle Sync" starting automatically
   - A progress bar will appear

2. **Wait for completion** (2-10 minutes first time)
   - Status will show in the "Build" tab at the bottom
   - You'll see messages like:
     ```
     Gradle sync started
     Downloading dependencies...
     BUILD SUCCESSFUL in 3m 45s
     ```

3. **If Gradle sync doesn't start automatically:**
   - Click **File → Sync Project with Gradle Files**
   - OR click the elephant icon 🐘 in the toolbar

4. **Check for successful completion:**
   - Look for **"Gradle sync finished"** or **"BUILD SUCCESSFUL"**
   - The "Build" tab should show no errors

### STEP 3: Fix Common Sync Issues (If Any)

#### Issue A: "Failed to download dependencies"
**Solution:**
```
1. Check your internet connection
2. Go to File → Settings → Build, Execution, Deployment → Gradle
3. Make sure "Gradle JDK" is set to JDK 17 or higher
4. Click "OK" and retry sync
```

#### Issue B: "SDK location not found"
**Solution:**
```
1. Go to File → Project Structure → SDK Location
2. Android SDK location should be set (usually auto-detected)
3. If empty, download SDK:
   - Click "Edit" next to Android SDK location
   - Follow wizard to download SDK
   - Make sure API Level 34 is checked
   - Click "Finish"
```

#### Issue C: "JDK version incompatible"
**Solution:**
```
1. Go to File → Project Structure → Project
2. Set "SDK" to Java 17
3. If Java 17 not available:
   - Click "Download JDK"
   - Select version 17 (choose Temurin or Oracle)
   - Click "Download"
   - Wait and apply
```

### STEP 4: Verify Project Structure

1. **Check the Project panel (left side)**
   - Expand the folders, you should see:
   ```
   TodoApp
   ├── app
   │   ├── src
   │   │   └── main
   │   │       ├── java/com/example/todoapp
   │   │       ├── res
   │   │       └── AndroidManifest.xml
   │   └── build.gradle.kts
   ├── build.gradle.kts
   └── settings.gradle.kts
   ```

2. **Verify no red errors in files:**
   - Open `MainActivity.kt`
   - Code should be highlighted normally (not red)
   - If everything is red, wait for indexing to complete

### STEP 5: Set Up a Device

You need either a physical device OR an emulator.

#### OPTION A: Physical Android Device (Recommended for beginners)

1. **Enable Developer Options on your phone:**
   - Go to **Settings → About Phone**
   - Tap **"Build Number"** 7 times
   - You'll see "You are now a developer!"

2. **Enable USB Debugging:**
   - Go to **Settings → System → Developer Options**
   - Turn on **"USB Debugging"**

3. **Connect your phone:**
   - Use a USB cable to connect phone to computer
   - On your phone: Allow USB debugging when prompted
   - Select **"File Transfer"** or **"MTP"** mode

4. **Verify connection in Android Studio:**
   - Look at the device dropdown (top toolbar)
   - You should see your device name

#### OPTION B: Android Emulator (Virtual Device)

1. **Open AVD Manager:**
   - Click **Tools → Device Manager**
   - OR click the phone icon in the top toolbar

2. **Create a new virtual device:**
   - Click **"Create Device"** button

3. **Choose a device:**
   - Select **"Phone"** category
   - Choose **"Pixel 6"** or **"Pixel 5"** (recommended)
   - Click **"Next"**

4. **Select a system image:**
   - Click on **"Recommended"** tab
   - Select **"Tiramisu"** (API Level 33) or **"UpsideDownCake"** (API Level 34)
   - Click **"Download"** next to it (if not already downloaded)
   - Wait for download to complete
   - Click **"Next"**

5. **Configure AVD:**
   - Keep default settings
   - Click **"Finish"**

6. **Start the emulator:**
   - Find your device in Device Manager
   - Click the **Play ▶** button
   - Wait for emulator to boot (1-3 minutes)

### STEP 6: Build the App

1. **Clean the project (recommended first time):**
   - Go to **Build → Clean Project**
   - Wait for completion

2. **Build the app:**
   - Go to **Build → Make Project**
   - OR press **Ctrl+F9** (Windows/Linux) or **Cmd+F9** (Mac)

3. **Wait for build:**
   - Check the "Build" tab at the bottom
   - You should see:
     ```
     BUILD SUCCESSFUL in 15s
     ```

4. **Fix build errors if any:**
   - Read error messages in the "Build" tab
   - Common fixes:
     - Missing SDK: Download required SDK platform
     - Gradle error: Sync project again
     - Kotlin error: Update Kotlin plugin

### STEP 7: Run the App

1. **Select your device:**
   - Look at the top toolbar
   - Click the device dropdown (next to the run button)
   - Select your connected phone OR emulator

2. **Run the app:**
   - Click the green **"Run" ▶** button in the toolbar
   - OR press **Shift+F10** (Windows/Linux) or **Ctrl+R** (Mac)
   - OR go to **Run → Run 'app'**

3. **Wait for installation:**
   - Android Studio will:
     - Build the APK
     - Install it on your device
     - Launch the app
   - This takes 30-60 seconds

4. **Check Logcat for issues:**
   - Look at the "Logcat" tab at the bottom
   - Filter by "com.example.todoapp"
   - Look for any red error messages

### STEP 8: Verify App is Running

1. **On your device/emulator:**
   - You should see the TodoApp launch
   - Main screen shows "My Tasks" at the top
   - A floating + button at bottom-right
   - Filter chips (All/Active/Completed)

2. **Test the app:**
   - Tap the **+** button
   - Enter a task title
   - Tap **"Add"**
   - Your task should appear!

---

## 🔧 TROUBLESHOOTING COMMON ISSUES

### Problem 1: "Gradle sync failed"

**Symptoms:** Red error messages during sync

**Solutions:**
```
Try these in order:

1. Check internet connection
2. File → Invalidate Caches → Invalidate and Restart
3. Close Android Studio
4. Delete these folders in your TodoApp directory:
   - .gradle
   - .idea
   - app/build
5. Reopen project in Android Studio
6. Let Gradle sync again
```

### Problem 2: "No devices available"

**Symptoms:** Device dropdown is empty or grayed out

**Solutions:**
```
For Physical Device:
- Reconnect USB cable
- Check USB debugging is enabled
- Try different USB port
- Run: adb devices (in Terminal)

For Emulator:
- Start emulator from Device Manager
- Wait until fully booted
- Refresh device dropdown
```

### Problem 3: "App installed but won't launch"

**Symptoms:** Installation succeeds but app crashes immediately

**Solutions:**
```
1. Check Logcat for error messages
2. Look for "AndroidRuntime" errors
3. Common causes:
   - Minimum SDK too high (app requires Android 7.0+)
   - Corrupted APK - try: Build → Clean Project → Rebuild
   - Permission issues - check AndroidManifest.xml
```

### Problem 4: "Build failed with errors"

**Symptoms:** Red errors in Build tab

**Solutions:**
```
1. Read the error message carefully
2. Common errors:

   "SDK not found":
   - File → Project Structure → SDK Location
   - Download required SDK

   "Java version mismatch":
   - File → Project Structure → Project
   - Set SDK to Java 17

   "Dependency not found":
   - Check internet connection
   - File → Sync Project with Gradle Files

   "Kotlin plugin outdated":
   - File → Settings → Plugins
   - Update Kotlin plugin
```

### Problem 5: "Emulator is very slow"

**Solutions:**
```
1. Allocate more RAM to emulator:
   - Device Manager → Edit device
   - Advanced Settings → RAM: 2048 MB or more

2. Enable hardware acceleration:
   - Settings → Appearance & Behavior → System Settings → Android SDK
   - SDK Tools tab → Check "Intel x86 Emulator Accelerator (HAXM)"

3. Use x86_64 system image (not ARM)

4. Close other apps to free RAM
```

### Problem 6: "Code is all red/unresolved references"

**Symptoms:** All imports and classes show as errors

**Solutions:**
```
1. Wait for indexing to complete (check bottom-right corner)
2. File → Invalidate Caches → Invalidate and Restart
3. File → Sync Project with Gradle Files
4. Build → Rebuild Project
```

---

## 🎯 QUICK COMMAND REFERENCE

### Using Terminal in Android Studio (View → Tool Windows → Terminal)

```bash
# Check Gradle version
./gradlew --version

# Clean build
./gradlew clean

# Build debug APK
./gradlew assembleDebug

# Install on connected device
./gradlew installDebug

# Check connected devices
adb devices

# View app logs
adb logcat | grep TodoApp

# Uninstall app
adb uninstall com.example.todoapp
```

---

## ✅ SUCCESS CHECKLIST

You've successfully run the app when:
- [ ] Gradle sync completed without errors
- [ ] Build succeeded (BUILD SUCCESSFUL message)
- [ ] Device is detected in dropdown
- [ ] App installed on device
- [ ] App launches and shows "My Tasks" screen
- [ ] You can add a task and see it in the list

---

## 📸 Visual Guide

### What You Should See:

**1. After opening project:**
```
✓ Project structure in left panel
✓ "Gradle sync started..." at bottom
✓ Progress bar running
```

**2. After successful sync:**
```
✓ "BUILD SUCCESSFUL" message
✓ No red errors in files
✓ Run button (▶) is enabled
```

**3. Device ready:**
```
✓ Device name in dropdown (e.g., "Pixel 6 API 34")
✓ Device is online (green dot)
```

**4. App running:**
```
✓ TodoApp icon on device
✓ "My Tasks" screen visible
✓ + button at bottom right
✓ Filter chips at top
```

---

## 🆘 Still Having Issues?

If you're still stuck, provide me with:

1. **Exact error message** from Build or Logcat tab
2. **What step failed** (sync/build/run)
3. **Device info** (phone model or emulator API level)
4. **Screenshot** of the error if possible

I'll help you troubleshoot specifically!

---

## 🎓 Additional Resources

- **Android Studio User Guide:** https://developer.android.com/studio/intro
- **Gradle Build Guide:** https://developer.android.com/studio/build
- **Debugging Guide:** https://developer.android.com/studio/debug

---

**Good luck! 🚀 You've got this!**
