package com.example.transitive

class TopKotlin(private val middle: MiddleKotlin) {
    fun process(): String {
        val items = middle.getItems()
        return items.joinToString(" -> ")
    }
}
