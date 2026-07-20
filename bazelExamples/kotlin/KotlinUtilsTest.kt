package com.example.kotlin

import kotlin.test.Test
import kotlin.test.assertEquals

class KotlinUtilsTest {
    @Test
    fun testCreateList() {
        val list = KotlinUtils.createList("a", "b", "c")
        assertEquals(3, list.size)
        assertEquals("a", list[0])
    }
    
    @Test
    fun testJoin() {
        val list = KotlinUtils.createList("x", "y", "z")
        val result = KotlinUtils.join(list)
        assertEquals("x, y, z", result)
    }
    
    @Test
    fun testCapitalize() {
        val result = KotlinUtils.capitalize("hello")
        assertEquals("Hello", result)
    }
}
