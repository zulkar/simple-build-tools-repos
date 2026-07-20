package com.example.kotlin

fun main() {
    val core = KotlinCore(KotlinUtils.createList("Hello", "Kotlin", "Bazel"))
    val result = core.process()
    
    if (result.isNotEmpty()) {
        println("Result: $result")
    }
    
    val capitalized = core.processWithCapitalization()
    println("Capitalized: ${capitalized.joinToString(", ")}")
}
