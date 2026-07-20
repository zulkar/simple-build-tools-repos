package com.example.kotlin

import kotlin.test.Test
import kotlin.test.assertEquals

class KotlinCoreTest {
    @Test
    fun testProcess() {
        val core = KotlinCore(KotlinUtils.createList("test1", "test2"))
        val result = core.process()
        assertEquals("test1, test2", result)
    }
    
    @Test
    fun testSize() {
        val core = KotlinCore(KotlinUtils.createList("a", "b", "c", "d"))
        assertEquals(4, core.size())
    }
    
    @Test
    fun testProcessWithCapitalization() {
        val core = KotlinCore(KotlinUtils.createList("hello", "world"))
        val result = core.processWithCapitalization()
        assertEquals(listOf("Hello", "World"), result)
    }
}
