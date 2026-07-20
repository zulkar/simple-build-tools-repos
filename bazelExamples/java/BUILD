# Java package - demonstrating java_library, java_binary, java_test targets

load("@rules_java//java:defs.bzl", "java_library", "java_binary", "java_test")

# External dependency from MODULE.bazel/WORKSPACE
java_library(
    name = "java_utils",
    srcs = ["JavaUtils.java"],
    deps = [
        "@maven//:com_google_guava_guava",
    ],
)

# Java library with transitive dependency
java_library(
    name = "java_core",
    srcs = ["JavaCore.java"],
    visibility = ["//visibility:public"],
    deps = [
        ":java_utils",
    ],
)

# Java binary target
java_binary(
    name = "java_app",
    srcs = ["JavaApp.java"],
    main_class = "com.example.java.JavaApp",
    deps = [
        ":java_core",
        "@maven//:com_google_guava_guava",
    ],
)

# Java test target
java_test(
    name = "java_utils_test",
    srcs = ["JavaUtilsTest.java"],
    test_class = "com.example.java.JavaUtilsTest",
    deps = [
        ":java_utils",
        "@maven//:junit_junit",
    ],
)

# Another test demonstrating test discovery
java_test(
    name = "java_core_test",
    srcs = ["JavaCoreTest.java"],
    deps = [
        ":java_core",
        "@maven//:junit_junit",
    ],
)
