# Kotlin package - demonstrating kt_jvm_library, kt_jvm_binary, kt_jvm_test targets

load("@rules_kotlin//kotlin:jvm.bzl", "kt_jvm_library", "kt_jvm_binary", "kt_jvm_test")

# Kotlin library with external dependency
kt_jvm_library(
    name = "kotlin_utils",
    srcs = ["KotlinUtils.kt"],
    deps = [
        "@maven//:org_jetbrains_kotlin_kotlin_stdlib",
    ],
)

# Kotlin library with transitive dependency
kt_jvm_library(
    name = "kotlin_core",
    srcs = ["KotlinCore.kt"],
    visibility = ["//visibility:public"],
    deps = [
        ":kotlin_utils",
    ],
)

# Kotlin binary target
kt_jvm_binary(
    name = "kotlin_app",
    srcs = ["KotlinApp.kt"],
    main_class = "com.example.kotlin.KotlinAppKt",
    deps = [
        ":kotlin_core",
        "@maven//:org_jetbrains_kotlin_kotlin_stdlib",
    ],
)

# Kotlin test target
kt_jvm_test(
    name = "kotlin_utils_test",
    srcs = ["KotlinUtilsTest.kt"],
    deps = [
        ":kotlin_utils",
        "@maven//:org_jetbrains_kotlin_kotlin_test",
    ],
)

# Another Kotlin test
kt_jvm_test(
    name = "kotlin_core_test",
    srcs = ["KotlinCoreTest.kt"],
    deps = [
        ":kotlin_core",
        "@maven//:org_jetbrains_kotlin_kotlin_test",
    ],
)
