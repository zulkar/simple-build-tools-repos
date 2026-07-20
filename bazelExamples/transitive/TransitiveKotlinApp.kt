package com.example.transitive

fun main() {
    // This uses TopKotlin -> MiddleKotlin -> BaseKotlin -> kotlin-stdlib
    // All transitive dependencies should be resolved
    val middle = MiddleKotlin.create(listOf("level1", "level2", "level3"))
    val top = TopKotlin(middle)
    val result = top.process()
    println("Transitive result: $result")
}
