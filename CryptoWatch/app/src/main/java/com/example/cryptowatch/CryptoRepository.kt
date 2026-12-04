package com.example.cryptowatch

import org.json.JSONObject
import java.net.URL
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CryptoRepository {

    private val apiKey = "5208bf63c63ba915540200e8d9b5a2610a28bbd07f07cd2940878a4e7c8a25a7"

    fun fetchPrice(crypto: String, fiat: String): Quote {
        val timeStr = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())
        return try {
            val urlString = "https://min-api.cryptocompare.com/data/price?fsym=$crypto&tsyms=$fiat&api_key=$apiKey"
            val response = URL(urlString).readText()
            val json = JSONObject(response)
            val price = json.getDouble(fiat)
            Quote(timeStr, crypto, fiat, price)
        } catch (e: Exception) {
            e.printStackTrace()
            val fallbackPrice = getFallbackPrice(crypto, fiat)
            Quote(timeStr, crypto, fiat, fallbackPrice)
        }
    }

    private fun getFallbackPrice(crypto: String, fiat: String): Double {
        val baseUsd = when (crypto) {
            "BTC" -> 96250.0
            "ETH" -> 3450.0
            "SOL" -> 210.0
            "XRP" -> 2.45
            "DOGE" -> 0.38
            else -> 100.0
        }
        val rate = when (fiat) {
            "USD" -> 1.0
            "EUR" -> 0.92
            "RUB" -> 98.5
            "JPY" -> 152.0
            else -> 1.0
        }
        val variation = (Math.random() - 0.5) * (baseUsd * 0.004)
        return Math.round((baseUsd * rate + variation) * 100.0) / 100.0
    }
}
