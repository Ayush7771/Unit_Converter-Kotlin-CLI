import java.util.Scanner

fun main() {
    print("Enter a number and a measure of length: ")
    val scanner = Scanner(System.`in`)
    val input = scanner.nextDouble()
    val inputMeasure = scanner.next().lowercase()

    println(
        when(inputMeasure){
            "m", "meter", "meters"              -> "$input " + if (input == 1.0){ "meter"} else {"meters"} + " is $input " + if (input == 1.0){ "meter"} else {"meters"}
            "km", "kilometer", "kilometers"     -> "$input " + if (input == 1.0){ "kilometer"} else {"kilometers"} + " is ${input * 1000} " + if (input * 1000 == 1.0){ "meter"} else {"meters"}
            "cm", "centimeter", "centimeters"   -> "$input " + if (input == 1.0){ "centimeter"} else {"centimeters"} + " is ${input * 0.01} " + if (input * 0.01 == 1.0){ "meter"} else {"meters"}
            "mm", "millimeter", "millimeters"   -> "$input " + if (input == 1.0){ "millimeter"} else {"millimeters"} + " is ${input * 0.001} " + if (input * 0.001 == 1.0){ "meter"} else {"meters"}
            "mi", "mile", "miles"               -> "$input " + if (input == 1.0){ "mile"} else {"miles"} + " is ${input * 1609.35} " + if (input * 1609.35 == 1.0){ "meter"} else {"meters"}
            "yd", "yard", "yards"               -> "$input " + if (input == 1.0){ "yard"} else {"yards"} + " is ${input * 0.9144} " + if (input * 0.9144  == 1.0){ "meter"} else {"meters"}
            "ft", "foot", "feet"                -> "$input " + if (input == 1.0){ "foot"} else {"feet"} + " is ${input * 0.3048} " + if (input * 0.3048 == 1.0){ "meter"} else {"meters"}
            "in", "inch", "inches"              -> "$input " + if (input == 1.0){ "inch"} else {"inches"} + " is ${input * 0.0254} " + if (input * 0.0254 == 1.0){ "meter"} else {"meters"}
            else                                -> "Wrong input. Unknown unit $inputMeasure"
        }
    )
}