package hw2

class Dog(name: String, age: Int) : Animal(name, age) {

    val sound: String = "Гав-гав"

    override fun sleep() {
        println("спит от 8 до 14 часов")
    }
}