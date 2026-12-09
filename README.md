# GluCare — CSC402 final submission candidate

Android educational diabetes tracking app using Kotlin, Jetpack Compose and Material 3. Not a clinically validated product.

## Run
Open the folder containing settings.gradle.kts in Android Studio, use JDK 17 and Android SDK 35, sync Gradle, and run the app module. Test with fictional data only.

## Architecture
MainActivity hosts AppNavigation and the single NavHost. GlucoseNavigation connects glucose destinations to route composables and screen callbacks. HealthViewModel exposes state and delegates health record operations to HealthRepository and Room (AppDatabase, RoomModels). GluCareDataStore stores preferences and reminder settings. ReminderAlarm handles local reminder notifications. Authentication is local to the device, not a production authentication service.

## Review status
The five glucose destinations have named Route/Screen entry points; form state, history filter, delete confirmation and dashboard reminder collection were hoisted into routes. Static UI text resources were consolidated into strings.xml and direct static UI calls migrated. Remaining dynamic labels, other feature Route/Screen boundaries and complete UDF/accessibility coverage still require review. No Android SDK build was performed in the editing environment. Run a clean build and smoke test before tagging v1.0-final. Record actual team contributions and AI-assisted changes in the final form.
