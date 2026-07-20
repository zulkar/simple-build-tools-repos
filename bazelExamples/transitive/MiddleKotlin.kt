package com.example.transitive

class MiddleKotlin(private val items: List<String>) {
    fun getItems(): List<String> = items
    
    companion object {
        fun create(items: List<String>): MiddleKotlin {
            return MiddleKotlin(BaseKotlin.createBaseList(*items.toTypedArray()))
        }
    }
}
