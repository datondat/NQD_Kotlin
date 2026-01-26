package com.example.kotlin

abstract class Dwelling() {
    abstract val buildingMaterial: String
    abstract fun floorArea(): Double

}


fun main(){
    val numbers = listOf(1, 2, 3, 4, 5, 6)
    println(numbers.size)
    println(listOf("red", "blue", "green").reversed())
    val entrees = mutableListOf<String>()
    entrees.add("spaghetti")
    entrees[0] = "lasagna"
    entrees.remove("lasagna")
    for (element in numbers) {
        println(element)
    }
    var index = 0
    while (index < numbers.size) {
        println(numbers[index])
        index++
    }
    val name = "Android"
    println(name.length)
    val number = 10
    println("$number people")
    val groups = 5
    println("${number * groups} people")
}