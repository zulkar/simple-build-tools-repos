package com.example.transitive

object BaseKotlin {
    fun createBaseList(vararg items: String): List<String> {
        return items.toList()
    }
}
