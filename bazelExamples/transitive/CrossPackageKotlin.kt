package com.example.transitive

import com.example.kotlin.KotlinCore
import com.example.kotlin.KotlinUtils

fun main() {
    // Uses //kotlin:kotlin_core which has transitive deps on //kotlin:kotlin_utils and kotlin-stdlib
    val core = KotlinCore(KotlinUtils.createList("cross", "package", "test"))
    val result = core.process()
    println("Cross-package result: $result")
}
