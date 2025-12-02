package hw2

fun main() {
    val myDog = Dog("Бублик", 5)
    val myCat = Cat("Муська", 3)

    val randomAnimal: Animal = myCat

    print("${myDog.name} говорит: ")
    myDog.makeSound()

    print("${myCat.name} говорит: ")
    myCat.makeSound()

    print("${myDog.name} ")
    myDog.sleep()

    print("${myCat.name} ")
    myDog.sleep()

    print("Переменная Animal содержит данные о Cat: ")
    randomAnimal.makeSound()
}