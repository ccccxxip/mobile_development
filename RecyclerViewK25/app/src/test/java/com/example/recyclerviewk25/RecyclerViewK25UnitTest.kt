package com.example.recyclerviewk25

import org.junit.Assert.assertEquals
import org.junit.Test

class RecyclerViewK25UnitTest {

    @Test
    fun testColorFormat() {
        val color = 0xFFFF0000.toInt()
        val formatted = String.format("#%08x", color)
        assertEquals("#ffff0000", formatted)
    }
}
