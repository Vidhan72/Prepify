# 🚀 RUN APP NOW - Step by Step (10 minutes)

## ✅ You Already Did:
- ✅ Pasted google-services.json in `app/src/main/`
- ✅ Build is successful

**Now let's RUN the app!**

---

## 📋 Steps to Follow (IN ORDER)

### **STEP 1: Sync Gradle (2 min)**

1. **In Android Studio**, go to top menu: **File → Sync with File System**
2. You should see: **"Sync Now"** button appears
3. Click **"Sync Now"**
4. **Wait** until you see: **"Build successful"** at the bottom
5. ✅ No red errors

---

### **STEP 2: Clean Project (2 min)**

1. Top menu: **Build → Clean Project**
2. **Wait** ~30 seconds for clean to complete
3. You'll see: **"Clean completed"** message

---

### **STEP 3: Set Up Device/Emulator (2 min)**

**Choose ONE option:**

#### **Option A: Connect Real Android Phone**
1. Plug phone into USB cable
2. On phone: Go to **Settings → Developer options → USB Debugging**
3. Turn **USB Debugging ON** (toggle switch)
4. Click **OK** when phone shows permission dialog
5. In Android Studio, top right, you should see your phone listed

#### **Option B: Use Android Emulator**
1. In Android Studio, top right corner, click **"AVD Manager"** (phone icon)
2. You should see a list of emulators
3. Click the **green ▶️ play button** next to any emulator (e.g., "Pixel 4")
4. **Wait** 1-2 minutes for emulator to start
5. You'll see Android phone screen open

✅ **Now you have device/emulator ready**

---

### **STEP 4: Run the App (2 min)**

1. Click the big green **▶️ RUN** button at the top (looks like play button)
2. A dialog appears asking: **"Select Deployment Target"**
3. You should see your device or emulator listed
4. Click to select it
5. Click **"OK"**
6. **WAIT** for:
   - "Building APK..."
   - "Installing APK..."
   - "Launching app..."
   - **App opens on your device!** 🎉

✅ **App is now running!**

---

### **STEP 5: Test the App (2 min)**

**When app opens, you'll see:**
- Prepify logo/title
- Login screen with:
  - Email field
  - Password field
  - "Sign Up" link

**Try signing up:**
1. Click **"Don't have account? Sign Up"**
2. Enter:
   - Email: `test@example.com`
   - Username: `testuser`
   - Password: `Password123`
3. Click **"Sign Up"**

**Wait** for response:
- ✅ If you see **Dashboard with 6 tabs at bottom** = Firebase working! 🎉
- ❌ If you see error = Firebase not set up yet (see troubleshooting below)

---

## 🎉 SUCCESS!

If you see the **Dashboard with tabs** (Home, Notes, Tasks, Events, Timer, Progress), then:
- ✅ App is running perfectly
- ✅ Firebase is connected
- **You're done!** 🚀

---

## 🆘 Troubleshooting

### ❌ "Build failed"
**Solution:**
1. Top menu: **File → Invalidate Caches → Invalidate and Restart**
2. Wait 2 minutes for restart
3. Try running again

### ❌ "No devices found"
**Solution:**
- **Phone:** Check USB connection, turn USB Debugging ON
- **Emulator:** Open AVD Manager and start an emulator

### ❌ "App crashes when signing up"
**Solution:**
1. This means Firebase isn't set up yet
2. Go to next section: "Setup Firebase Console" below

### ❌ "Installation failed"
**Solution:**
1. Top menu: **Build → Clean Project**
2. Wait 30 seconds
3. Run again with green button

---

## 🔥 SETUP FIREBASE CONSOLE (If App Crashes)

If app crashes when signing up, do this:

### 1. Go to Firebase Console
- Open browser: **https://console.firebase.google.com/**
- Click your **"Prepify"** project

### 2. Create Firestore Database
1. Left sidebar → **"Build"**
2. Click **"Firestore Database"**
3. Click **"Create database"**
4. Select: **"Start in test mode"**
5. Location: **"eur3"** (or closest to you)
6. Click **"Create"**
7. **Wait** ~2 minutes

✅ You'll see: "Database created"

### 3. Enable Authentication
1. Left sidebar → **"Build"**
2. Click **"Authentication"**
3. Click **"Get started"**
4. Click **"Email/Password"**
5. Toggle **"Enable"** to ON
6. Click **"Save"**

✅ You'll see: Green checkmark next to "Email/Password"

---

## ✅ Now Try Again

1. **Back in the app** on your device
2. Click **"Sign Up"** again
3. Enter email, username, password
4. Click **"Sign Up"**

🎉 **Should work now!**

---

## 🎯 All Done?

If you see:
- ✅ App running
- ✅ Dashboard with 6 tabs
- ✅ Can sign up

**Tell me and we'll move to next step: Deploying to GitHub!** 🚀

---

## 📝 Summary

| Step | Time | Action | Status |
|------|------|--------|--------|
| 1 | 2 min | Sync Gradle | ✅ |
| 2 | 2 min | Clean Project | ✅ |
| 3 | 2 min | Setup Device/Emulator | In Progress |
| 4 | 2 min | Run App | Pending |
| 5 | 2 min | Test Signup | Pending |
| **TOTAL** | **10 min** | **App is LIVE** | Pending |

**You're on STEP 3 now. Let's go!** 🚀
