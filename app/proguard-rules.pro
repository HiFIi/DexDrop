# General R8/ProGuard Optimization Settings
# It's recommended to use 'proguard-android-optimize.txt' as a base,
# as it includes more aggressive optimizations than 'proguard-android.txt'.
# R8 is enabled by default when minifyEnabled is true and uses these rules.
-include proguard-android-optimize.txt

# You were explicitly disabling some optimizations.
# R8 is generally more intelligent about optimizations, and explicitly disabling
# them might hinder its effectiveness for size and performance.
# Remove or re-evaluate the need for these specific exclusions unless you
# have a clear reason and have observed issues.
# -optimizations !code/simplification/arithmetic,!code/simplification/cast,!field/*,!class/merging/*

# Application-specific classes
# Be as specific as possible. Keeping an entire package with { *; } can prevent
# significant shrinking and obfuscation.
# If these are data models that are serialized/deserialized, consider using @Keep.
-keep class io.hifii.wiki.ui.models.** { *; }

# Keep Enum Methods (values and valueOf) - already in default files, but good to be explicit
-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

# Retain important attributes for debugging and reflection
# SourceFile and LineNumberTable are crucial for readable crash reports.
# Signature is important for generics and some libraries.
# *Annotation* is generally needed for reflection-based libraries.
-keepattributes Exceptions,LineNumberTable,Signature,SourceFile,*Annotation*,InnerClasses,EnclosingMethod

# Keep classes with native methods (allow optimization and obfuscation)
# This is generally a good practice for native code to function correctly.
-keepclasseswithmembernames,allowoptimization,allowobfuscation class * {
    native <methods>;
}

# --- Library-Specific Rules (Optimized for size and common practices) ---

# Firebase Libraries
# Instead of broad -keep class com.google.firebase.** { *; } and -keep class com.google.** { *; },
# which can be too aggressive, use more specific rules or rely on R8's
# built-in handling. Many Firebase modules have their own ProGuard rules
# embedded in their AARs, which R8 picks up automatically.
# However, if you're using custom data objects with Firestore, Realtime Database,
# or Remote Config, you should use @Keep on those specific model classes.
# The `dontwarn` rules are often necessary for Firebase, but try to be as
# specific as possible.

-dontwarn com.google.firebase.auth.**
-dontwarn com.google.android.gms.auth.api.signin.**
-dontwarn com.google.android.gms.common.api.**
-dontwarn com.google.firebase.analytics.**
-dontwarn com.google.firebase.firestore.**
-dontwarn com.google.firebase.remoteconfig.**
-dontwarn com.google.firebase.messaging.**
-dontwarn com.google.firebase.dynamiclinks.**
-dontwarn com.google.firebase.**

# Google Sign-In (already covered by Firebase rules, but good to be explicit if issues arise)
# -keep class com.google.android.gms.auth.api.signin.** { *; }
# -keep class com.google.android.gms.common.api.** { *; }


# Glide
# These are standard Glide rules. It's good that you're using specific ones.
# Ensure your GlideModule class path is correct.
-keep public class * implements com.bumptech.glide.module.GlideModule
-keep public class * extends com.bumptech.glide.annotation.GlideModule
-keep public enum com.bumptech.glide.load.resource.bitmap.ImageHeaderParser$** {
    **[] $VALUES;
    public *;
}
-keep public class * extends com.bumptech.glide.load.DecodeFormat
-keep public class com.bumptech.glide.load.resource.gif.GifBitmapProvider
-dontwarn com.bumptech.glide.**
# Corrected rule for AppGlideModule if it's named differently
# -keep public class * extends com.bumptech.glide.module.AppGlideModule # Check your actual AppGlideModule name [24]

# OkHttp and Okio
# OkHttp and Okio often bundle their own ProGuard rules within their JARs,
# especially when using R8. Explicitly keeping all classes with { *; }
# can be overly broad and prevent shrinking.
# You generally only need `dontwarn` rules for `okio` and `okhttp3` if problems occur. [12, 14, 23]
# Remove the broad -keep rules if R8 is managing them correctly.
# If you encounter issues, use more targeted `keep` rules.
# -keep class okhttp3.** { *; }
# -keep interface okhttp3.** { *; }
# -keep class okio.** { *; }
# -keep interface okio.** { *; }
-dontwarn okhttp3.**
-dontwarn okio.**

# JSON libraries (e.g., GSON, Jackson)
# If you are using `org.json` directly, keep it. If you're using GSON,
# you'd typically apply `@Keep` to your model classes.
-keep class org.json.** { *; }

# WorkManager
# WorkManager generally provides its own ProGuard rules. If you experience
# issues, these `keep` and `dontwarn` rules can be used.
-dontwarn androidx.work.**

# Multidex
# If your `minSdkVersion` is 21 or higher, multidex is enabled by default and you
# likely don't need explicit multidex rules or the multidex library itself. [11]
# If your `minSdkVersion` is 20 or lower and you exceed 65,536 methods,
# then you need multidex. [9, 11]
# The `dontwarn` is usually sufficient for multidex if it's correctly configured.
# -keepclassmembers class androidx.multidex.** { *; } # Often not needed with R8 and proper setup
-dontwarn androidx.multidex.**

# UI Components (ImageSlider, ViewPager)
# Keeping entire UI components with { *; } is often necessary if they are
# accessed via reflection or have specific internal logic.
-keep class com.denzcoskun.imageslider.ImageSlider {
    *;
}
-keep class com.denzcoskun.imageslider.models.SlideModel { *; } # If SlideModel is a data class for the ImageSlider
-keepclassmembers class com.denzcoskun.imageslider.ImageSlider {
    void setImageList(java.util.List);
}

-keep class androidx.viewpager.widget.ViewPager {
    *;
}
-keepclassmembers class androidx.viewpager.widget.ViewPager {
    void setAdapter(androidx.viewpager.widget.PagerAdapter);
}

# Annotations (e.g., @Keep)
# This is usually included in `proguard-android-optimize.txt` but good to be explicit.
-keep @interface androidx.annotation.Keep { <init>(); }

# Remove "Keep default constructors for all classes"
# -keepclassmembers class * { <init>(); }
# This rule is generally too broad and can prevent significant shrinking.
# ProGuard/R8 will keep constructors that are actually used.
# If you have specific classes that require their default constructors to be kept
# (e.g., for reflection or deserialization), apply `@Keep` to those specific classes.

# Keep AndroidSVG classes used by Markwon
-keep class com.caverock.androidsvg.** { *; }

# Keep GIF Drawable classes used by Markwon
-keep class pl.droidsonroids.gif.** { *; }

# Keep CommonMark Strikethrough extension classes
-keep class org.commonmark.ext.gfm.strikethrough.** { *; }

# Keep Re2j classes used by Jsoup
-keep class com.google.re2j.** { *; }
-dontwarn com.google.re2j.**