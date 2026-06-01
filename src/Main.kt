import java.util.Locale
import java.util.Locale.getDefault
import java.util.Scanner

fun main() {
    val measurement = listOf("km", "kilometer", "kilometers")
    print("Enter a number and a measure: ")
    val scanner = Scanner(System.`in`)
    val input = scanner.nextInt()
    val inputMeasure = scanner.next().lowercase()

    println(
        if (measurement.contains(inputMeasure)) {
            "$input " + if (input<= 1){ "kilometer"} else {"kilometers"} + " is ${input * 1000} meters"
        } else{
            "Wrong input"
        }
    )
}