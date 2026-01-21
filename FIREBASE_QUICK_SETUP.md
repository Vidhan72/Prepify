# 🔥 Firebase Setup - Complete Guide

## Step 1: Go to Firebase Console (5 min)

1. Open browser: **https://console.firebase.google.com/**
2. Sign in with your Google account
3. Click **"Create a project"** (if not already done)
4. Project name: **`Prepify`** (or whatever you named it)
5. Click **"Continue"**
6. Uncheck **"Enable Google Analytics"** (not needed)
7. Click **"Create project"**
8. **Wait 1-2 minutes** for project to be created

✅ You'll see: "Your new Cloud Firestore database is ready"

---

## Step 2: Add Android App to Firebase (5 min)

1. You're in Firebase Console for "Prepify"
2. Look for **"Get started by adding an app"** or click the **Android icon** (green Android robot)
3. Click **"Android"**

**Fill in these fields:**
- **Android package name:** `com.prepify` (EXACTLY this)
- **App nickname:** `Prepify`
- **SHA-1 certificate hash:** (leave blank for now)

4. Click **"Register app"**

✅ You'll see: "App registered successfully"

---

## Step 3: Download google-services.json (2 min)

**After clicking "Register app":**

1. You'll see a button: **"Download google-services.json"**
2. **CLICK IT** - file will download to your Downloads folder
3. Verify file exists: Open File Explorer → Downloads → you should see **`google-services.json`**

---

## Step 4: Copy File to Your Android Project (2 min)

**This is CRITICAL - file must be in EXACT location:**

1. Go to: 
   ```
   C:\Users\HP\OneDrive\Desktop\App\Prepify\app\src\main\
   ```

2. **COPY** `google-services.json` from Downloads folder
3. **PASTE** it into `app\src\main\` folder

✅ **Correct path should be:**
```
Prepify/
└── app/
    └── src/
        └── main/
            └── google-services.json  ← HERE
            └── AndroidManifest.xml
            └── java/
            └── res/
```

**Verify:** If you see `google-services.json` in the same folder as `AndroidManifest.xml`, you're good!

---

## Step 5: Sync Gradle (2 min)

**Back in Android Studio:**

1. Click **"File → Sync with File System"**
2. Android Studio will detect the `google-services.json` file
3. Click **"Sync Now"** if prompted
4. **Wait for "Build successful"**

✅ You should see:
- No red errors
- Message at bottom: "Build successful"

---

## Step 6: Enable Firestore Database (3 min)

**Back in Firebase Console:**

1. Go to **"Build"** (left sidebar)
2. Click **"Firestore Database"**
3. Click **"Create database"**
4. Select: **"Start in test mode"** (for development)
5. Choose location: **"eur3"** or closest to you
6. Click **"Create"**

✅ You'll see: "Database created successfully"

---

## Step 7: Enable Authentication (2 min)

**In Firebase Console:**

1. Go to **"Build"** → **"Authentication"**
2. Click **"Get started"**
3. Click **"Email/Password"** method
4. Toggle **"Enable"** to ON
5. Click **"Save"**

✅ You'll see green checkmark next to "Email/Password"

---

## ✅ Firebase Setup Complete!

Your app is now connected to Firebase with:
- ✅ Firestore Database
- ✅ Email/Password Authentication
- ✅ Cloud Messaging (ready)
- ✅ Cloud Storage (ready)

---

## 🚀 Next Step: Run the App

Go back to Android Studio and:

1. Click the green **▶️ Run** button
2. Select your device or emulator
3. App will launch!

**In app, try:**
1. Sign up with email/password
2. Check if it logs in successfully
3. If yes, Firebase is working! 🎉

---

## 🆘 Troubleshooting

### "Build failed after adding google-services.json"
**Solution:**
- File → Invalidate Caches → Restart
- Wait 2 minutes

### "Can't find Firestore database"
**Solution:**
- Make sure you clicked "Create database" in Firebase Console
- Refresh Firebase Console page

### "Authentication error when signing up"
**Solution:**
- Go to Firebase Console → Authentication
- Make sure Email/Password is ENABLED (toggle is ON)

---

**You're all set! Ready to run? Tell me when build is successful!** ✅
