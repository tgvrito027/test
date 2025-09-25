package com.example.myapplication


class Car(val brand: String, val model: String, var speed: Int) {
    fun drive() {
        println("$brand $model is driving at $speed km/h")
    }

    fun accelerate() {
        speed += 10
        println("$brand $model accelerated to $speed km/h")
    }
}
fun main (){
val myCar = Car("Toyota", "Corolla", 60)
    myCar.drive()
    myCar.accelerate()
}

