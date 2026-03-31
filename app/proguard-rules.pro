# Retrofit/OkHttp specific rules
-keepattributes Signature
-keepattributes Exceptions
-keepclasseswithmembers class * {
    @retrofit2.http.* <methods>;
}

# Gson specific rules
-keepclassmembers class * {
    @com.google.gson.annotations.SerializedName <fields>;
}

# Hilt generated code
-keep class dagger.hilt.** { *; }

# llama.cpp JNI limits
-keep class com.juliassistant.juliE.feature.llm.LlamaCppEngine { *; }
-keepclasseswithmembernames class * {
    native <methods>;
}

# VOSK core logic
-keep class org.vosk.** { *; }

# ONNX Runtime optimizations limits
-keep class ai.onnxruntime.** { *; }

# Room DAOs / Entities limits
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
-keep @androidx.room.Dao class *

# Suppress Missing class warnings in libraries
-dontwarn javax.annotation.**
-dontwarn org.bouncycastle.**
-dontwarn java.lang.invoke.**
