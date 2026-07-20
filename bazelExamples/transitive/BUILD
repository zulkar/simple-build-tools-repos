# Transitive dependencies package - demonstrating transitive dependency resolution

load("@rules_java//java:defs.bzl", "java_library", "java_binary")
load("@rules_kotlin//kotlin:jvm.bzl", "kt_jvm_library", "kt_jvm_binary")

# Level 1: Base library with external dependency
java_library(
    name = "base_java",
    srcs = ["BaseJava.java"],
    deps = [
        "@maven//:com_google_guava_guava",
    ],
)

# Level 2: Depends on base_java (transitive dependency on guava)
java_library(
    name = "middle_java",
    srcs = ["MiddleJava.java"],
    deps = [
        ":base_java",
    ],
)

# Level 3: Depends on middle_java (transitive dependency on base_java and guava)
java_library(
    name = "top_java",
    srcs = ["TopJava.java"],
    deps = [
        ":middle_java",
    ],
)

# Binary that uses top_java - should have access to all transitive deps
java_binary(
    name = "transitive_java_app",
    srcs = ["TransitiveJavaApp.java"],
    main_class = "com.example.transitive.TransitiveJavaApp",
    deps = [
        ":top_java",
    ],
)

# Kotlin version with transitive dependencies
kt_jvm_library(
    name = "base_kotlin",
    srcs = ["BaseKotlin.kt"],
    deps = [
        "@maven//:org_jetbrains_kotlin_kotlin_stdlib",
    ],
)

kt_jvm_library(
    name = "middle_kotlin",
    srcs = ["MiddleKotlin.kt"],
    deps = [
        ":base_kotlin",
    ],
)

kt_jvm_library(
    name = "top_kotlin",
    srcs = ["TopKotlin.kt"],
    deps = [
        ":middle_kotlin",
    ],
)

kt_jvm_binary(
    name = "transitive_kotlin_app",
    srcs = ["TransitiveKotlinApp.kt"],
    main_class = "com.example.transitive.TransitiveKotlinAppKt",
    deps = [
        ":top_kotlin",
    ],
)

# Cross-package transitive dependencies
# Depends on java package (which has transitive deps)
java_library(
    name = "cross_package_java",
    srcs = ["CrossPackageJava.java"],
    deps = [
        "//java:java_core",  # This has transitive deps on java_utils and guava
    ],
)

# Depends on kotlin package (which has transitive deps)
kt_jvm_library(
    name = "cross_package_kotlin",
    srcs = ["CrossPackageKotlin.kt"],
    deps = [
        "//kotlin:kotlin_core",  # This has transitive deps on kotlin_utils and kotlin-stdlib
    ],
)
