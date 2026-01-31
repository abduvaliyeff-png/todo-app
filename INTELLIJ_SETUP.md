# Running TodoApp in IntelliJ IDEA

Yes, you can run this Android project in IntelliJ IDEA! Here's how:

## ✅ Requirements

### 1. IntelliJ IDEA Version
You need **IntelliJ IDEA Ultimate Edition** (not Community Edition) because:
- Community Edition doesn't support Android development
- Ultimate Edition has full Android plugin support

**Alternatives if you don't have Ultimate:**
- Use **Android Studio** (recommended - it's free and built on IntelliJ)
- Get IntelliJ IDEA Ultimate (has 30-day free trial)

### 2. Required Plugins
Make sure these plugins are installed and enabled:
- **Android Support** (comes with Ultimate Edition)
- **Kotlin** 
- **Gradle**

### 3. Android SDK
You need Android SDK installed:
- Download from: https://developer.android.com/studio#command-tools
- Or install via IntelliJ IDEA's SDK Manager

## 📝 Setup Steps for IntelliJ IDEA Ultimate

### Step 1: Install Android SDK
1. Open IntelliJ IDEA
2. Go to **File → Project Structure → SDKs**
3. Click **+ → Android SDK**
4. Point to your Android SDK location or download it
5. Make sure SDK Platform 34 (Android 14) is installed

### Step 2: Configure Android Support
1. Go to **File → Settings** (Windows/Linux) or **IntelliJ IDEA → Preferences** (Mac)
2. Navigate to **Plugins**
3. Ensure **Android Support** plugin is enabled
4. Restart if needed

### Step 3: Open the Project
1. **Extract** TodoApp.zip
2. In IntelliJ IDEA: **File → Open**
3. Navigate to the TodoApp folder
4. Select the **TodoApp** folder (containing build.gradle.kts)
5. Click **OK**
6. When prompted, choose **"Trust Project"**

### Step 4: Gradle Sync
1. IntelliJ will automatically start Gradle sync
2. Wait for it to complete (may take a few minutes first time)
3. If it doesn't start automatically:
   - Click the **Gradle** tab on the right
   - Click the **Refresh** icon

### Step 5: Configure Run Configuration
1. Click **Run → Edit Configurations**
2. Click **+ → Android App**
3. Configure:
   - **Name:** TodoApp
   - **Module:** app
   - **Deploy:** Default APK
   - **Launch:** Default Activity
4. Click **OK**

### Step 6: Run the App
1. Connect an Android device via USB (with USB debugging enabled)
   OR
2. Create an Android Virtual Device (AVD):
   - Go to **Tools → AVD Manager**
   - Click **Create Virtual Device**
   - Choose a device (e.g., Pixel 6)
   - Select a system image (API 34 or 33)
   - Finish setup

3. Select your device from the dropdown
4. Click the **Run** button (green triangle) or press **Shift+F10**

## 🔧 Troubleshooting

### Issue: "Android SDK not found"
**Solution:**
1. Go to **File → Project Structure**
2. Select **SDKs** on the left
3. Add Android SDK location
4. Common locations:
   - Windows: `C:\Users\YourName\AppData\Local\Android\Sdk`
   - Mac: `~/Library/Android/sdk`
   - Linux: `~/Android/Sdk`

### Issue: "Gradle sync failed"
**Solution:**
1. Check internet connection
2. Go to **File → Invalidate Caches → Invalidate and Restart**
3. Try **File → Sync Project with Gradle Files**

### Issue: "Android plugin not available"
**Solution:**
- You're likely using Community Edition
- Download **Android Studio** (free) instead
- Or upgrade to IntelliJ IDEA Ultimate Edition

### Issue: "Java/JDK version mismatch"
**Solution:**
1. This project requires JDK 17
2. Go to **File → Project Structure → Project**
3. Set **SDK** to JDK 17
4. If not installed:
   - Click **Download JDK**
   - Choose version 17
   - Download and apply

### Issue: "No devices available"
**Solution:**
1. For Physical Device:
   - Enable Developer Options on your Android phone
   - Enable USB Debugging
   - Connect via USB
   - Allow debugging when prompted

2. For Emulator:
   - **Tools → AVD Manager → Create Virtual Device**
   - Follow the wizard to create an emulator

## 🎯 Recommended: Use Android Studio Instead

While you CAN use IntelliJ IDEA Ultimate, **Android Studio is recommended** because:

✅ **It's FREE** (IntelliJ Ultimate requires license)
✅ **Purpose-built** for Android development
✅ **Better Android tools** (Layout Inspector, Profiler, etc.)
✅ **Pre-configured** with Android SDK
✅ **Same IntelliJ base** - familiar interface
✅ **Regular updates** for Android features

### Download Android Studio:
https://developer.android.com/studio

Android Studio IS IntelliJ IDEA + Android-specific features, so you'll feel right at home!

## 📊 Comparison

| Feature | IntelliJ IDEA Ultimate | IntelliJ IDEA Community | Android Studio |
|---------|----------------------|------------------------|----------------|
| Android Support | ✅ Yes | ❌ No | ✅ Yes |
| Cost | 💰 Paid | ✅ Free | ✅ Free |
| Kotlin Support | ✅ Yes | ✅ Yes | ✅ Yes |
| Compose Preview | ✅ Yes | ❌ No | ✅ Yes |
| Layout Editor | ✅ Yes | ❌ No | ✅ Yes |
| Recommended for Android | ⚠️ OK | ❌ No | ✅✅✅ Best |

## 🚀 Quick Start Commands

If you prefer terminal/command line:

```bash
# Navigate to project
cd TodoApp

# Build project
./gradlew build

# Install on connected device
./gradlew installDebug

# Run on device
./gradlew installDebug
adb shell am start -n com.example.todoapp/.MainActivity
```

## 💡 Tips for IntelliJ IDEA Users

1. **Enable Compose Preview:**
   - Right-click on any `@Composable` function
   - Select "Show Compose Preview"

2. **Live Literals:**
   - Modify string/number values in code
   - See changes instantly without rebuilding

3. **Keyboard Shortcuts:**
   - `Shift+F10` - Run app
   - `Ctrl+Shift+F10` - Run current file
   - `Shift+F9` - Debug app

4. **Useful Panels:**
   - **Logcat** - View app logs
   - **Build** - See build output
   - **Gradle** - Gradle tasks

## ✅ Summary

**CAN you use IntelliJ IDEA?** 
- ✅ YES with **Ultimate Edition**
- ❌ NO with **Community Edition**

**SHOULD you use IntelliJ IDEA?**
- If you already have Ultimate license → Sure!
- If you don't → Use **Android Studio** (it's free and better for Android)

Both use the same IntelliJ platform, so the experience is nearly identical! 🎉
