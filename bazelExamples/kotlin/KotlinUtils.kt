package com.example.kotlin

object KotlinUtils {
    fun createList(vararg items: String): List<String> {
        return items.toList()
    }
    
    fun join(items: List<String>): String {
        return items.joinToString(", ")
    }
    
    fun capitalize(text: String): String {
        return text.capitalize()
    }
}
