# Mixed Java/Kotlin package - demonstrating interoperability

load("@rules_java//java:defs.bzl", "java_library", "java_binary", "java_test")
load("@rules_kotlin//kotlin:jvm.bzl", "kt_jvm_library", "kt_jvm_binary", "kt_jvm_test")

# Java library that will be used by Kotlin
java_library(
    name = "java_service",
    srcs = ["JavaService.java"],
    deps = [
        "@maven//:com_google_guava_guava",
    ],
)

# Kotlin library that uses Java library
kt_jvm_library(
    name = "kotlin_wrapper",
    srcs = ["KotlinWrapper.kt"],
    deps = [
        ":java_service",
        "@maven//:org_jetbrains_kotlin_kotlin_stdlib",
    ],
)

# Kotlin library that will be used by Java
kt_jvm_library(
    name = "kotlin_helper",
    srcs = ["KotlinHelper.kt"],
    deps = [
        "@maven//:org_jetbrains_kotlin_kotlin_stdlib",
    ],
)

# Java library that uses Kotlin library
java_library(
    name = "java_client",
    srcs = ["JavaClient.java"],
    deps = [
        ":kotlin_helper",
        "@maven//:com_google_guava_guava",
    ],
)

# Mixed binary - Kotlin main that uses Java
kt_jvm_binary(
    name = "mixed_app_kt",
    srcs = ["MixedAppKt.kt"],
    main_class = "com.example.mixed.MixedAppKtKt",
    deps = [
        ":java_service",
        ":kotlin_wrapper",
        "@maven//:org_jetbrains_kotlin_kotlin_stdlib",
    ],
)

# Mixed binary - Java main that uses Kotlin
java_binary(
    name = "mixed_app_java",
    srcs = ["MixedAppJava.java"],
    main_class = "com.example.mixed.MixedAppJava",
    deps = [
        ":kotlin_helper",
        ":java_client",
        "@maven//:com_google_guava_guava",
    ],
)

# Mixed test - Kotlin test that uses Java
kt_jvm_test(
    name = "mixed_test_kt",
    srcs = ["MixedTestKt.kt"],
    deps = [
        ":java_service",
        ":kotlin_wrapper",
        "@maven//:org_jetbrains_kotlin_kotlin_test",
    ],
)

# Mixed test - Java test that uses Kotlin
java_test(
    name = "mixed_test_java",
    srcs = ["MixedTestJava.java"],
    test_class = "com.example.mixed.MixedTestJava",
    deps = [
        ":kotlin_helper",
        ":java_client",
        "@maven//:junit_junit",
    ],
)
