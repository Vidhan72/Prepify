proguard-rules.pro

# Keep Firebase classes
-keep class com.google.firebase.** { *; }
-keep class com.google.android.gms.** { *; }

# Keep Hilt annotations
-keep class javax.inject.** { *; }
-keep class dagger.hilt.** { *; }
-keep class com.google.dagger.hilt.** { *; }

# Keep Room database classes
-keep class androidx.room.** { *; }

# Keep Compose classes
-keep class androidx.compose.** { *; }

# Keep our classes
-keep class com.prepify.** { *; }

# Suppress warnings
-dontwarn com.google.firebase.**
-dontwarn com.google.android.gms.**
