//1.
//A person is elligible to vote if his/her age is greater than or equal to 18.
// Define a method to find out if he/she is elligible to vote.
// Let the user input their age. Get inspiration in the terminal output below:

fun opgave1() {

    println("Enter your age: ")

    val age = readLine()!!.toInt()
    if (age < 18) {
        println("You can't vote yet")
    } else {
        println("You can voooote")
    }

}

//Define two functions to print the maximum and the minimum number respectively among three numbers

fun opgave2() {

    val max: Int = maxOf(1, 18, 8);

    val min: Int = minOf(1, 18, -8);

    println(max);
    println(min)
}

//3.
//Write a Kotlin function named calculateAverage that takes in a list of numbers and returns their average.

fun opgave3() {

    val numbers = listOf<Int>(2, 3, 1, 4, 5)
    val average = numbers.average()
    println(average)
}

//4.
//Write a method that returns if a user has input a valid CPR number.
//A valid CPR number has:
//10 Digits.
//The first 2 digits are not above 31.
//The middle 2 digits are not above 12.
//The method returns true if the CPR number is valid, false if it is not.

fun opgave4() {
    println("Enter CPR number:")

    fun isCPRValid(): Boolean {
        val cpr = readLine()!!

        if (cpr.length != 10) return false

        val firstTwoDigits = (cpr[0] - '0') * 10 + (cpr[1] - '0')
        val secondTwoDigits = (cpr[2] - '0') * 10 + (cpr[3] - '0')

        if (firstTwoDigits > 31) return false
        if (secondTwoDigits > 12) return false

        return true
    }
    println(isCPRValid())
}

//5.
//Write a program that prints the numbers from 1 to 100.
// But for multiples of three print “Fizz” instead of the number and for the multiples of five print “Buzz”.
// For numbers which are multiples of both three and five print “FizzBuzz”.

fun opgave5() {

    for (i in 1..100) {
        if (i % 3 == 0 && i % 5 == 0) {
            println("FizzBuzz")

        } else if (i % 3 == 0) {
            println("Fizz")
        } else if (i % 5 == 0) {
            println("buzz")
        } else {
            println(i)
        }
    }
}

//6.
//Write a program that takes your full name as input and displays the abbreviations of the first and middle names,
// except the last name which is displayed as it is.
//For example, if your name is Robert Brett Roser, then the output should be R.B. Roser.
// Or Benjamin Dalsgaard Hughes will be B.D. Hughes

fun opgave6() {
    println("Whrite your full name here: ")

    val fullName = readLine()!!

    val names = fullName.split(" ")

    var i = 0

    while (i < names.size - 1) {
        val name = names[i]
        val firstString = name[0]
        val letter = firstString.toString().uppercase()

        print(letter)
        print(".")

        i = i + 1
    }
    val lastName = names[names.size - 1]
    println(" $lastName")
}


fun main() {
    opgave1()
    opgave2()
    opgave3()
    opgave4()
    opgave5()
    opgave6()
}