class Cat(val name: String, var age: Int, var weight: Int) {

    fun walk(steps: Int) {
        weight -= steps
        if (weight < 0) weight = 0
    }

    fun eat() {
        if (weight < 20) {
            weight++
        } else {
            println("$name can't eat more! Weight can't go above 20.")
        }
    }

    override fun toString(): String {
        return "Name: $name, Age: $age, Weight: $weight"
    }
}

fun main() {
    val binnie = Cat("Binnie", 10, 10)
    val clyde = Cat("Clyde", 5, 5)
    val flathead = Cat("Flathead", 7, 10)
    val cupra = Cat("Cupra", 2, 7)

    binnie.walk(4)
    clyde.walk(2)

    println(binnie)
    println(clyde)
    println(cupra)
    println(flathead)
}