package org.example

const val enterMessage : String = "Enter your city..."
const val outputMessage : String = "User lives in"

fun main() {
    println(enterMessage)
    val city = readLine()
    println("$outputMessage $city")
}
