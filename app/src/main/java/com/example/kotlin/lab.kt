package com.example.kotlin

fun main(){
    println("hello, world!")
    val age = "5"
    val name = "Rover"
    println("You are already ${age}!")
    println("You are already ${age} days old, ${name}!")

    printa()
    printBorder("xin chaoo",2)
    
}
fun printa(){
    println ("xin chaooo")
}
fun printBorder(border: String, timesToRepeat: Int) {
    repeat(timesToRepeat) {
        print(border)
    }
    println()
}