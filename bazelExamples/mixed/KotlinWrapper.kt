package com.example.mixed

class KotlinWrapper(private val service: JavaService) {
    fun processWithPrefix(prefix: String, input: String): String {
        val processed = service.process(input)
        return "$prefix: $processed"
    }
    
    fun getCount(input: String): Int {
        return service.count(input)
    }
}
