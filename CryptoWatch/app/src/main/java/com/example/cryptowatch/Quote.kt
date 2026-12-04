package com.example.cryptowatch

data class Quote(
    val time: String,
    val crypto: String,
    val fiat: String,
    val price: Double
) {
    val formatted: String
        get() = "$time — 1 $crypto = $price $fiat"
}
