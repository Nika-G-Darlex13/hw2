package hw2

class Cat(name: String, age: Int) : Animal(name, age) {

    override fun makeSound() {
        println("Мяу-мяу")
    }

    override fun sleep() {
        println("спит")
    }
}