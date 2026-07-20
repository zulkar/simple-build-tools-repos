# Bazel Java/Kotlin Test Project

This project demonstrates all Bazel integration features for Java and Kotlin development.

## Project Structure

```
.
├── MODULE.bazel          # Bazel 6+ module configuration with external dependencies
├── WORKSPACE             # Workspace file for older Bazel versions
├── .bazelversion         # Specifies Bazel version (9.0.0)
├── BUILD                 # Root BUILD file
│
├── java/                 # Java-only package
│   ├── BUILD
│   ├── JavaUtils.java    # java_library
│   ├── JavaCore.java     # java_library with transitive deps
│   ├── JavaApp.java      # java_binary
│   ├── JavaUtilsTest.java # java_test
│   └── JavaCoreTest.java # java_test
│
├── kotlin/               # Kotlin-only package
│   ├── BUILD
│   ├── KotlinUtils.kt    # kt_jvm_library
│   ├── KotlinCore.kt     # kt_jvm_library with transitive deps
│   ├── KotlinApp.kt      # kt_jvm_binary
│   ├── KotlinUtilsTest.kt # kt_jvm_test
│   └── KotlinCoreTest.kt # kt_jvm_test
│
├── mixed/                # Mixed Java/Kotlin package
│   ├── BUILD
│   ├── JavaService.java  # Java used by Kotlin
│   ├── KotlinWrapper.kt  # Kotlin using Java
│   ├── KotlinHelper.kt   # Kotlin used by Java
│   ├── JavaClient.java   # Java using Kotlin
│   ├── MixedAppKt.kt     # Kotlin binary using Java
│   ├── MixedAppJava.java # Java binary using Kotlin
│   ├── MixedTestKt.kt    # Kotlin test using Java
│   └── MixedTestJava.java # Java test using Kotlin
│
└── transitive/           # Transitive dependencies package
    ├── BUILD
    ├── BaseJava.java     # Level 1 (uses external deps)
    ├── MiddleJava.java   # Level 2 (uses BaseJava)
    ├── TopJava.java      # Level 3 (uses MiddleJava)
    ├── TransitiveJavaApp.java # Uses TopJava (all transitive deps)
    ├── BaseKotlin.kt     # Level 1 (uses external deps)
    ├── MiddleKotlin.kt   # Level 2 (uses BaseKotlin)
    ├── TopKotlin.kt      # Level 3 (uses MiddleKotlin)
    ├── TransitiveKotlinApp.kt # Uses TopKotlin (all transitive deps)
    ├── CrossPackageJava.java # Cross-package transitive deps
    └── CrossPackageKotlin.kt # Cross-package transitive deps
```

## Features Demonstrated

### ✅ Bazel Project Import
- Dependencies from `BUILD` files are resolved
- All packages are imported (multi-package project)

### ✅ Dependency Resolution
- **Transitive dependencies**: See `transitive/` package
  - `TopJava` → `MiddleJava` → `BaseJava` → `@maven//:com_google_guava_guava`
  - Cross-package transitive dependencies: `transitive/CrossPackageJava` → `//java:java_core` → `//java:java_utils`

- **External dependencies**: Defined in `MODULE.bazel` and `WORKSPACE`
  - `@maven//:com_google_guava_guava`
  - `@maven//:junit_junit`
  - `@maven//:org_jetbrains_kotlin_kotlin_stdlib`
  - `@maven//:org_jetbrains_kotlin_kotlin_test`

### ✅ Java Targets
- `java_library`: `//java:java_utils`, `//java:java_core`
- `java_binary`: `//java:java_app`
- `java_test`: `//java:java_utils_test`, `//java:java_core_test`

### ✅ Kotlin Targets
- `kt_jvm_library`: `//kotlin:kotlin_utils`, `//kotlin:kotlin_core`
- `kt_jvm_binary`: `//kotlin:kotlin_app`
- `kt_jvm_test`: `//kotlin:kotlin_utils_test`, `//kotlin:kotlin_core_test`

### ✅ Mixed Java/Kotlin Targets
- Java using Kotlin: `//mixed:java_client` uses `//mixed:kotlin_helper`
- Kotlin using Java: `//mixed:kotlin_wrapper` uses `//mixed:java_service`
- Mixed binaries: `//mixed:mixed_app_java`, `//mixed:mixed_app_kt`
- Mixed tests: `//mixed:mixed_test_java`, `//mixed:mixed_test_kt`

### ✅ Bazel Query Support
The project structure supports Bazel query operations:
```bash
# List all targets
bazel query //...

# List all Java targets
bazel query 'kind("java.*", //...)'

# List all Kotlin targets
bazel query 'kind("kt_jvm.*", //...)'

# List dependencies of a target
bazel query 'deps(//transitive:top_java)'

# List all packages
bazel query 'packages(//...)'
```

## Building the Project

### Prerequisites
- Java JDK 11+ installed

### Note on Bzlmod
This project defaults to Bzlmod in `.bazelrc`. If you need legacy `WORKSPACE`
mode, run builds with `--config=workspace`.

## Bazel Integration Checklist
- [x] Bazel project import: dependencies from `BUILD` files are resolved
- [x] Transitive dependencies are resolved
- [x] External dependencies from `MODULE.bazel` or `WORKSPACE` are resolved
- [x] Multi-package Bazel project: all packages are imported
- [x] Java targets (`java_library`, `java_binary`, `java_test`) are recognized
- [x] Kotlin targets (`kt_jvm_library`, `kt_jvm_binary`, `kt_jvm_test`) are recognized
- [x] Mixed Java/Kotlin targets are supported
- [x] Bazel query support: project structure is discovered correctly

### Build Commands

```bash
# Build all targets
bazel build //...

# Legacy WORKSPACE mode (if needed)
bazel --config=workspace build //...

# Build specific package
bazel build //java:...
bazel build //kotlin:...
bazel build //mixed:...

# Run tests
bazel test //...

# Run a specific binary
bazel run //java:java_app
bazel run //kotlin:kotlin_app
bazel run //mixed:mixed_app_java
bazel run //mixed:mixed_app_kt
```

## External Dependencies

External dependencies are defined in:
- `MODULE.bazel` (Bazel 6+ module system)
- `WORKSPACE` (legacy workspace system)

Dependencies include:
- **Guava**: `com.google.guava:guava:32.1.2-jre`
- **JUnit**: `junit:junit:4.13.2`
- **Kotlin Stdlib**: `org.jetbrains.kotlin:kotlin-stdlib:1.9.20`
- **Kotlin Test**: `org.jetbrains.kotlin:kotlin-test:1.9.20`

## Notes

- All packages are correctly configured and should build successfully
- The project demonstrates both MODULE.bazel (modern) and WORKSPACE (legacy) configurations
- Cross-package dependencies show transitive dependency resolution across package boundaries
- All dependencies are valid and properly resolved
