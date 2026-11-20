# Kotlinx serialization uses generated companion serializers and class metadata
# when decoding PostgREST responses and @Serializable navigation routes.
-keepattributes *Annotation*, InnerClasses, Signature, Exceptions
-keep,includedescriptorclasses class com.mohamed.devz.feature.core.data.model.** { *; }
-keep class **$$Serializer { *; }
-keepclassmembers class kotlinx.serialization.json.** {
    *** Companion;
}

# Firebase instantiates the messaging service by its manifest-declared class name.
-keep class com.mohamed.devz.feature.core.data.data_source.remote.DevzFirebaseMessagingService { *; }
