package com.example.peoplelist

data class Person(
    val id: Int,
    val firstName: String,
    val lastName: String
) {
    val fullName: String
        get() = "$lastName $firstName"
}
