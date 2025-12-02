package hw2

class Dog(name: String, age: Int) : Animal(name, age) {

    override fun makeSound() {
        println("Гав-гав")
    }

    override fun sleep() {
        println("спит")
    }
}