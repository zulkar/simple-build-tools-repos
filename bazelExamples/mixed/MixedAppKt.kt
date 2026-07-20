package com.example.mixed

fun main() {
    val service = JavaService()
    val wrapper = KotlinWrapper(service)
    
    val result = wrapper.processWithPrefix("OUTPUT", "hello world")
    println(result)
    
    val count = wrapper.getCount("test")
    println("Count: $count")
}
