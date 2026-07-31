//package converter
import java.util.*

fun main() {
    val scanner = Scanner(System.`in`)
    while (true) {
        try {
            print("Enter what you want to convert (or exit): ")
            val quantityOrExit = scanner.next()
            if (quantityOrExit == "exit") break

            val quantity = quantityOrExit.toDouble()


            val sat = scanner.nextLine().trim().split(" ")

            val inputUnit = if (sat.size == 3) {
                sat[0].lowercase()
            } else {
                if (sat[1].lowercase() == "to" || sat[1].lowercase() == "in") sat[0].lowercase()
                else sat[0].lowercase() + " ${sat[1].lowercase().replaceFirstChar { it.uppercase() }}"
            }

            val to = if (sat.size == 3) sat[1].lowercase() else sat[2].lowercase()

            val outputUnit = if (sat.size == 3) {
                sat[2].lowercase()
            } else if(sat.size == 4) {
                if (sat[1] == "to" || sat[1] == "in") sat[2].lowercase() + " ${sat[3].lowercase().replaceFirstChar { it.uppercase() }}"
                else sat[3].lowercase()
            } else sat[sat.lastIndex - 1].lowercase() + " ${sat.last().lowercase().replaceFirstChar { it.uppercase() }}"


            var inputForm = Unit.DEFAULT
            var outputForm = Unit.DEFAULT

            var inputTemp = Temperature.DEFAULT
            var outputTemp = Temperature.DEFAULT


            for (i in Unit.entries) {
                if (listOf(i.short, i.singular, i.plural).contains(inputUnit)) inputForm = i
                if (listOf(i.short, i.singular, i.plural).contains(outputUnit)) outputForm = i
            }


            if (inputForm != Unit.DEFAULT && outputForm != Unit.DEFAULT && inputForm.type == outputForm.type) {

                val isQuantitySingular = (quantity == 1.0)
                val isQuantityNegative = (quantity < 0)
                val result = (quantity * inputForm.value) / outputForm.value
                val isResultSingular = (result == 1.0)

                println(
                    if (isQuantityNegative && inputForm.type == "mass") {
                        "Weight shouldn't be negative"
                    } else if (isQuantityNegative && inputForm.type == "length") {
                        "Length shouldn't be negative"
                    } else {
                        "$quantity ${if (isQuantitySingular) inputForm.singular else inputForm.plural} is $result ${if (isResultSingular) outputForm.singular else outputForm.plural}\n"
                    }
                )

            }

            for (i in Temperature.entries) {
                if (listOf(i.short, i.plural, i.plurals, i.singular, i.shortForm).contains(inputUnit)) inputTemp = i
                if (listOf(i.short, i.plural, i.plurals, i.singular, i.shortForm).contains(outputUnit)) outputTemp = i
            }

            if (inputTemp != Temperature.DEFAULT && outputTemp != Temperature.DEFAULT) {
                val isQuantitySingular = (quantity == 1.0)
                println(
                    when {
                        inputTemp == Temperature.CELSIUS &&
                                outputTemp == Temperature.FAHRENHEIT -> {
                            "$quantity ${if (isQuantitySingular) inputTemp.plural else inputTemp.plurals} is " +
                                    "${outputTemp.c2f(quantity)} ${if (outputTemp.c2f(quantity) == 1.0) outputTemp.plural else outputTemp.plurals}\n"
                        }

                        inputTemp == Temperature.FAHRENHEIT &&
                                outputTemp == Temperature.CELSIUS -> {
                            "$quantity ${if (isQuantitySingular) inputTemp.plural else inputTemp.plurals} is " +
                                    "${outputTemp.f2c(quantity)} ${if (outputTemp.f2c(quantity) == 1.0) outputTemp.plural else outputTemp.plurals}\n"
                        }


                        inputTemp == Temperature.KELVINS &&
                                outputTemp == Temperature.CELSIUS -> {
                            "$quantity ${if (isQuantitySingular) inputTemp.plural else inputTemp.plurals} is " +
                                    "${outputTemp.k2c(quantity)} ${if (outputTemp.k2c(quantity) == 1.0) outputTemp.plural else outputTemp.plurals}\n"
                        }

                        inputTemp == Temperature.CELSIUS &&
                                outputTemp == Temperature.KELVINS -> {
                            "$quantity ${if (isQuantitySingular) inputTemp.plural else inputTemp.plurals} is " +
                                    "${outputTemp.c2k(quantity)} ${if (outputTemp.c2k(quantity) == 1.0) outputTemp.plural else outputTemp.plurals}\n"
                        }

                        inputTemp == Temperature.FAHRENHEIT &&
                                outputTemp == Temperature.KELVINS -> {
                            "$quantity ${if (isQuantitySingular) inputTemp.plural else inputTemp.plurals} is " +
                                    "${outputTemp.f2k(quantity)} ${if (outputTemp.f2k(quantity) == 1.0) outputTemp.plural else outputTemp.plurals}\n"
                        }

                        inputTemp == Temperature.KELVINS &&
                                outputTemp == Temperature.FAHRENHEIT -> {
                            "$quantity ${if (isQuantitySingular) inputTemp.plural else inputTemp.plurals} is " +
                                    "${outputTemp.k2f(quantity)} ${if (outputTemp.k2f(quantity) == 1.0) outputTemp.plural else outputTemp.plurals}\n"
                        }

                        inputTemp == outputTemp -> "$quantity ${if (isQuantitySingular) inputTemp.plural else inputTemp.plurals} is $quantity ${if (isQuantitySingular) outputTemp.plural else outputTemp.plurals}\n"

                        else -> ""
                    }
                )
            }


            // Conversion impossible
            if (
                !(inputForm != Unit.DEFAULT && outputForm != Unit.DEFAULT && inputForm.type == outputForm.type) &&
                !(inputTemp != Temperature.DEFAULT && outputTemp != Temperature.DEFAULT)
            ) {

                val from = when {
                    inputForm != Unit.DEFAULT -> inputForm.plural
                    inputTemp != Temperature.DEFAULT -> inputTemp.plurals
                    else -> "???"
                }

                val to = when {
                    outputForm != Unit.DEFAULT -> outputForm.plural
                    outputTemp != Temperature.DEFAULT -> outputTemp.plurals
                    else -> "???"
                }

                println("Conversion from $from to $to is impossible\n")
                continue
            }

        } catch (e: Exception) {
            println("Parse error\n")
            scanner.nextLine()
        }
    }

}

enum class Unit(val short: String, val singular: String, val plural: String, val value: Double, val type: String) {
    DEFAULT("???", "???", "???", 1.0, "default"),

    //Mass Hub
    GRAM("g", "gram", "grams", 1.0, "mass"),
    KILOGRAM("kg", "kilogram", "kilograms", 1000.0, "mass"),
    MILLIGRAM("mg", "milligram", "milligrams", 0.001, "mass"),
    POUND("lb", "pound", "pounds", 453.592, "mass"),
    OUNCE("oz", "ounce", "ounces", 28.3495, "mass"),

    //Length Hub
    METER("m", "meter", "meters", 1.0, "length"),
    KILOMETER("km", "kilometer", "kilometers", 1000.0, "length"),
    CENTIMETER("cm", "centimeter", "centimeters", 0.01, "length"),
    MILLIMETER("mm", "millimeter", "millimeters", 0.001, "length"),
    MILE("mi", "mile", "miles", 1609.35, "length"),
    YARD("yd", "yard", "yards", 0.9144, "length"),
    FOOT("ft", "foot", "feet", 0.3048, "length"),
    INCH("in", "inch", "inches", 0.0254, "length")
}

enum class Temperature(
    val plural: String,
    val plurals: String,
    val singular: String,
    val shortForm: String,
    val short: String,

    ) {
    DEFAULT("???", "???", "???", "???", "???"),
    CELSIUS("degree Celsius", "degrees Celsius", "celsius", "dc", "c"),
    FAHRENHEIT("degree Fahrenheit", "degrees Fahrenheit", "fahrenheit", "df", "f"),
    KELVINS("kelvin", "kelvins", "kelvin", "k", "k");

    fun c2f(celcius: Double): Double {
        return (celcius * 9.0 / 5.0) + 32.0
    }

    fun f2c(fahrenheit: Double): Double {
        return (fahrenheit - 32.0) * (5.0 / 9.0)
    }

    fun k2c(kelvin: Double): Double {
        return kelvin - 273.15
    }

    fun c2k(celcius: Double): Double {
        return celcius + 273.15
    }

    fun f2k(fahrenheit: Double): Double {
        return (fahrenheit + 459.67) * (5.0 / 9.0)
    }

    fun k2f(kelvin: Double): Double {
        return (kelvin * 9.0 / 5.0) - 459.67
    }
}