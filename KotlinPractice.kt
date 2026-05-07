package com.example.hellosuza

// KotlinPractice.kt

fun main() {

    // 1. Variables & Types
    val name = "Lukman"
    var age = 21

    println("My name is $name and I am $age years old.")


    // 2. Function — Area of a Rectangle
    println("Area = ${area(3.0, 4.0)}")


    // 3. Control Flow — Grade Calculator
    println("Grade for 85 = ${grade(85)}")
    println("Grade for 72 = ${grade(72)}")
    println("Grade for 40 = ${grade(40)}")


    // 4. Loop — FizzBuzz
    for (i in 1..30) {

        when {

            i % 15 == 0 -> println("FizzBuzz")

            i % 3 == 0 -> println("Fizz")

            i % 5 == 0 -> println("Buzz")

            else -> println(i)
        }
    }


    // 5. List Operations
    val nums = listOf(1, 2, 3, 4, 5, 6)

    // Sum
    println("Sum = ${nums.sum()}")

    // Even numbers
    println("Even numbers = ${nums.filter { it % 2 == 0 }}")

    // Doubled numbers
    println("Doubled numbers = ${nums.map { it * 2 }}")


    // 6. Classes
    val courses = listOf(

        Course("BIT101", "Programming", 3),

        Course("ACC102", "Financial Accounting", 4),

        Course("DB103", "Database Systems", 3)
    )

    println("Courses:")

    courses.forEach {
        println(it)
    }


    // 7. Null Safety
    val studentName: String? = readLine()

    println(studentName?.length ?: 0)

    // ?.  -> Safe call operator
    // It checks if value is null before accessing properties

    // ?: -> Elvis operator
    // If value is null, it returns the value after ?:
}



// Function for area
fun area(width: Double, height: Double): Double {

    return width * height
}



// Function for grade
fun grade(score: Int): String {

    return when {

        score >= 80 -> "A"

        score >= 70 -> "B"

        score >= 60 -> "C"

        score >= 50 -> "D"

        else -> "F"
    }
}



// Class
class Course(

    val code: String,

    val title: String,

    val credits: Int
) {

    override fun toString(): String {

        return "[$code] $title ($credits)"
    }
}