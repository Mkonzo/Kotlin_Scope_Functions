data class Student(
    var name: String = "",
    var age: Int = 0,
    var course: String = ""
)

data class Rectangle(
    var length: Double,
    var width: Double
)

data class Laptop(
    var brand: String,
    var ram: Int,
    var storage: Int
)

fun main() {

    println("========== KOTLIN SCOPE FUNCTIONS ==========\n")

    // APPLY
    println("1. apply")

    val student = Student().apply {
        name = "Shirlean"
        age = 22
        course = "Cyber Security"
    }

    println(student)

    println("\n----------------------------\n")

    // RUN
    println("2. run")

    val rectangle = Rectangle(10.0, 8.0)

    val area = rectangle.run {
        length * width
    }

    println("Area = $area")

    println("\n----------------------------\n")

    // LET
    println("3. let")

    val username: String? = "Shirlean"

    username?.let {
        println("Welcome, $it")
    }

    println("\n----------------------------\n")

    // ALSO
    println("4. also")

    val numbers = mutableListOf(1, 2, 3)

    numbers.also {
        println("Before adding: $it")
    }.add(4)

    println("After adding: $numbers")

    println("\n----------------------------\n")

    // WITH
    println("5. with")

    val laptop = Laptop("HP", 16, 512)

    with(laptop) {
        println("Brand: $brand")
        println("RAM: ${ram}GB")
        println("Storage: ${storage}GB")
    }

    println("\n----------------------------\n")

    // NULL CHAIN WITH LET
    println("6. Null Safety with let")

    val email: String? = "shirlean@gmail.com"

    email?.let {
        println("Sending email to $it")
    }

    val phone: String? = null

    phone?.let {
        println("Calling $it")
    } ?: println("No phone number available.")
}