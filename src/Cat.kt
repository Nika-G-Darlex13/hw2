package hw2

class Cat(name: String, age: Int) : Animal(name, age) {

    val sound: String = "Мяу-мяу"

    override fun sleep() {
        println("спит от 12 до 18 часов")
    }
}