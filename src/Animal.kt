package hw2

abstract class Animal(val name: String, var age: Int) {

    override fun toString(): String {
        return "$name, $age"
    }

    abstract fun makeSound()

    abstract fun sleep()
}