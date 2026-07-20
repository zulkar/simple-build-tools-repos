# Gradle Build Configuration Guide

### On Windows, Gradle can be used in several ways:

1. **System-installed Gradle** (`gradle` command)
   - Requires Gradle to be installed separately
   - Added to system PATH
   - Version managed by system administrator/user

2. **Gradle Wrapper** (`gradlew` or `gradlew.bat` on Windows)
   - Self-contained Gradle distribution bundled with the project
   - No system installation required
   - Ensures consistent Gradle version across all developers
   - Preferred approach for modern projects

## What the Gradle Wrapper Does

The Gradle Wrapper (`gradlew`/`gradlew.bat`) is a script that:

1. **Downloads Gradle automatically** if not present in `gradle/wrapper/` directory
2. **Uses a specific Gradle version** defined in `gradle/wrapper/gradle-wrapper.properties`
3. **Ensures consistency** - all developers use the same Gradle version
4. **Eliminates setup friction** - no need to install Gradle manually
5. **Works offline** once downloaded (Gradle distribution cached in `gradle/wrapper/`)

### Wrapper Files:
- `gradlew` / `gradlew.bat` - Wrapper scripts (Unix/Windows)
- `gradle/wrapper/gradle-wrapper.jar` - Wrapper executable
- `gradle/wrapper/gradle-wrapper.properties` - Configuration (Gradle version, distribution URL)

---

## How to Distinguish Android Projects in Gradle
Android apps are not supported and are not expected to be supported (in IDEA they are supported by a separate Android plugin maintained by Google).

### 1. **Android Gradle Plugin**
- Look for `com.android.tools.build:gradle` in `buildscript.dependencies` or `plugins`
- Presence of `classpath(libs.gradlePlugin.android)` or similar

### 2. **Android Plugin Application**
- Modules use `id("com.android.library")` or `id("com.android.application")`
- Check `plugins {}` block in module `build.gradle.kts` files

### 3. **Android SDK Configuration**
- `android {}` block with:
  - `compileSdk` (or `compileSdkVersion`)
  - `minSdk` (or `minSdkVersion`)
  - `targetSdk` (or `targetSdkVersion`)

### 4. **Android-Specific Dependencies**
- `androidTestImplementation` configuration
- `debugImplementation` / `releaseImplementation` configurations
- AndroidX libraries (e.g., `androidx.test.*`, `androidx.fragment.*`)

### 5. **Android Repositories**
- `google()` repository in `repositories {}` block

### 6. **Android Build Features**
- `namespace` property in `android {}` block
- `buildFeatures` configuration
- `lint {}` configuration
- `testInstrumentationRunner` in `defaultConfig`

### 7. **Project Structure**
- `src/main/res/` directories (Android resources)
- `AndroidManifest.xml` files
- `src/androidTest/` directories

---

## Quick Reference: Gradle Commands on Windows

```powershell
# Using Wrapper
.\gradlew.bat build
.\gradlew.bat --version
.\gradlew.bat tasks
.\gradlew.bat dependencies

# Using System Gradle
gradle build
gradle --version
gradle tasks
gradle dependencies

# Common Tasks
gradle clean                    # Clean build output
gradle compileJava              # Compile source code
gradle test                     # Run tests
gradle build                    # Build project (compile + test + package)
gradle jar                      # Create JAR
gradle install                  # Install to local repository (if plugin configured)
gradle publish                  # Publish to repository

# Useful Options
gradle build --refresh-dependencies  # Refresh dependencies
gradle build --offline               # Offline mode
gradle build --continue              # Continue despite failures
gradle build --parallel              # Parallel execution
gradle build --info                  # Verbose output
gradle build --stacktrace            # Show stacktrace on errors
```

---

## Configuration Priority (Highest to Lowest)

1. Command-line arguments (`-Pproperty=value` or `-DsystemProp.property=value`)
2. Project `gradle.properties` (in project root)
3. User `gradle.properties` (`%USERPROFILE%\.gradle\gradle.properties`)
4. Global `gradle.properties` (`%GRADLE_USER_HOME%\gradle.properties` if set)
5. Environment variables (`GRADLE_OPTS`, `JAVA_HOME`, etc.)
6. Gradle defaults
