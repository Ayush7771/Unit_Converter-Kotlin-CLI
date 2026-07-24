import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)

    val massHub = listOf(
        "g", "gram", "grams",
        "kg", "kilogram", "kilograms",
        "mg", "milligram", "milligrams",
        "lb", "pound", "pounds",
        "oz", "ounce", "ounces"
    )

    val lengthHub = listOf(
        "m", "meter", "meters",
        "km", "kilometer", "kilometers",
        "cm", "centimeter", "centimeters",
        "mm", "millimeter", "millimeters",
        "mi", "mile", "miles",
        "yd", "yard", "yards",
        "ft", "foot", "feet",
        "in", "inch", "inches"
    )

    while (true) {
        print("Enter what you want to convert (or exit): ")

        val firstInput = scanner.next()
        if (firstInput == "exit") break

        val quantity = firstInput.toDouble()
        val input = scanner.next()
        val to = scanner.next()
        val output = scanner.next()
        val converter = Converter(quantity)

        println(
            when {

                lengthHub.contains(input) && massHub.contains(output) -> "Conversion from $input to $output is impossible"
                massHub.contains(input) && lengthHub.contains(output) -> "Conversion from $input to $output is impossible"
                !lengthHub.contains(input) && massHub.contains(output) -> "Conversion from ??? to $output is impossible"
                lengthHub.contains(input) && !massHub.contains(output) -> "Conversion from $input to ??? is impossible"
                !massHub.contains(input) && lengthHub.contains(output) -> "Conversion from ??? to $output is impossible"
                massHub.contains(input) && !lengthHub.contains(output) -> "Conversion from $input to ??? is impossible"

                input == "kg" && output == "g" -> "%.2f".format(converter.kg2g())

                else -> ""
            }
        )
        println()

    }
}

class Converter(var quantity: Double) {
    fun kg2g(): Double = quantity * 1000.0
    fun mg2g(): Double = quantity * 0.001
    fun p2g(): Double = quantity * 453.592


}

/*One meter equals 1 meter.

One kilometer equals 1000 meters.

One centimeter equals 0.01 meters.

One millimeter equals 0.001 meters.

One mile equals 1609.35 meters.

One yard equals 0.9144 meters.

One foot equals 0.3048 meters.

One inch equals 0.0254 meters.*/