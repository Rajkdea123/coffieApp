package com.example.dream_decor
val userName: String  by lazy {
    println("This is the userName ")
    "Ravindra"
}
interface sound{
    fun makeSound()
}
class Dog: sound{
    override fun makeSound() {
        println("Woof!")
    }
}
class RobotDog(dog: sound): sound by dog
fun main(){
//    println("Before Accessed")
//    println(userName)
//    println(userName)
    val dog = Dog()
    val robo = RobotDog(dog)
    robo.makeSound()
}