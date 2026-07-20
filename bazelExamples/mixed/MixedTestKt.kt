package com.example.mixed

import kotlin.test.Test
import kotlin.test.assertEquals

class MixedTestKt {
    @Test
    fun testKotlinWrapperWithJavaService() {
        val service = JavaService()
        val wrapper = KotlinWrapper(service)
        
        val result = wrapper.processWithPrefix("TEST", "hello")
        assertEquals("TEST: HELLO", result)
    }
    
    @Test
    fun testGetCount() {
        val service = JavaService()
        val wrapper = KotlinWrapper(service)
        
        assertEquals(5, wrapper.getCount("hello"))
    }
}
