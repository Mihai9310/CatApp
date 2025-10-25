class Cat(val name: String, var age: Int, var weight: Int) {

    fun walk() {
        if (weight > 0) weight--
    }

    fun eat() {
        weight++
    }

    override fun toString(): String {
        return "Name: $name, Age: $age, Weight: $weight"
    }
}

fun main() {
    val cat1 = Cat("Flathead", 7, 10)
    val cat2 = Cat("Cupra", 2, 7)

    // Flathead eats twice
    cat1.eat()
    cat1.eat()

    // Display Flathead's details
    println(cat1)

    // Cupra walks four times
    cat2.walk()
    cat2.walk()
    cat2.walk()
    cat2.walk()

    // Display Cupra's details
    println(cat2)
}
