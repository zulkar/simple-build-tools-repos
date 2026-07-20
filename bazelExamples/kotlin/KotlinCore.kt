package com.example.kotlin

class KotlinCore(private val items: List<String>) {
    fun process(): String {
        return KotlinUtils.join(items)
    }
    
    fun size(): Int {
        return items.size
    }
    
    fun processWithCapitalization(): List<String> {
        return items.map { KotlinUtils.capitalize(it) }
    }
}
