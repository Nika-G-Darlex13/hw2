package hw2

fun main() {
    val myDog = Dog("Бублик", 5)
    val myCat = Cat("Муська", 3)

    val selectedAnimal: Animal = myCat

    println("Имя собаки: ${myDog.name}, возраст: ${myDog.age}")
    println("Имя кошки: ${myCat.name}, возраст: ${myCat.age}")

    println("${myDog.name} говорит: ${myDog.sound}")

    println("${myCat.name} говорит: ${myCat.sound}")

    print("${myDog.name} ")
    myDog.sleep()

    print("${myCat.name} ")
    myCat.sleep()

    println("Переменная Animal содержит данные о Cat: ${myCat.sound}")
}