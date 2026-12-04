package com.example.cryptowatch

import org.junit.Assert.assertEquals
import org.junit.Test

class CryptoWatchUnitTest {

    @Test
    fun testQuoteFormatting() {
        val quote = Quote("12:00:00", "BTC", "USD", 95000.0)
        assertEquals("12:00:00 — 1 BTC = 95000.0 USD", quote.formatted)
    }
}
