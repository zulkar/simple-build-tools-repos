package com.example.mixed

object KotlinHelper {
    fun formatMessage(message: String): String {
        return "[$message]"
    }
    
    fun addNumbers(a: Int, b: Int): Int {
        return a + b
    }
    
    fun createList(vararg items: String): List<String> {
        return items.toList()
    }
}
