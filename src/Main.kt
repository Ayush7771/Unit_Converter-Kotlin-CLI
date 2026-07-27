import java.util.*

fun main() {
    val scanner = Scanner(System.`in`)

    val massHub = listOf(
        listOf("g", "gram", "grams"),
        listOf("kg", "kilogram", "kilograms"),
        listOf("mg", "milligram", "milligrams"),
        listOf("lb", "pound", "pounds"),
        listOf("oz", "ounce", "ounces")
    )

    val lengthHub = listOf(
        listOf("m", "meter", "meters"),
        listOf("km", "kilometer", "kilometers"),
        listOf("cm", "centimeter", "centimeters"),
        listOf("mm", "millimeter", "millimeters"),
        listOf("mi", "mile", "miles"),
        listOf("yd", "yard", "yards"),
        listOf("ft", "foot", "feet"),
        listOf("in", "inch", "inches")
    )

    while (true) {
        print("Enter what you want to convert (or exit): ")
        try {


            val firstInput = scanner.next()
            if (firstInput == "exit") break

            val quantity = firstInput.toDouble()
            val input = scanner.next().lowercase()
            val to = scanner.next()
            val output = scanner.next().lowercase()
            val converter = Converter(quantity)
            var inputform = "???"
            var outputform = "???"
            var inputFormPluralVersion = "???"
            var outputFormPluralVersion = "???"

            when {
                massHub[0].contains(input) -> {
                    converter.g2g();
                    inputform = if (quantity == 1.0) massHub[0][1] else massHub[0][2];
                    inputFormPluralVersion = massHub[0][2]
                }

                massHub[1].contains(input) -> {
                    converter.kg2g(); inputform = if (quantity == 1.0) massHub[1][1] else massHub[1][2]
                    inputFormPluralVersion = massHub[1][2]
                }

                massHub[2].contains(input) -> {
                    converter.mg2g(); inputform = if (quantity == 1.0) massHub[2][1] else massHub[2][2]
                    inputFormPluralVersion = massHub[2][2]
                }

                massHub[3].contains(input) -> {
                    converter.p2g(); inputform = if (quantity == 1.0) massHub[3][1] else massHub[3][2]
                    inputFormPluralVersion = massHub[3][2]
                }

                massHub[4].contains(input) -> {
                    converter.o2g(); inputform = if (quantity == 1.0) massHub[4][1] else massHub[4][2]
                    inputFormPluralVersion = massHub[4][2]
                }

                lengthHub[0].contains(input) -> {
                    converter.m2m(); inputform = if (quantity == 1.0) lengthHub[0][1] else lengthHub[0][2]
                    inputFormPluralVersion = lengthHub[0][2]
                }

                lengthHub[1].contains(input) -> {
                    converter.km2m(); inputform = if (quantity == 1.0) lengthHub[1][1] else lengthHub[1][2]
                    inputFormPluralVersion = lengthHub[1][2]
                }

                lengthHub[2].contains(input) -> {
                    converter.cm2m(); inputform = if (quantity == 1.0) lengthHub[2][1] else lengthHub[2][2]
                    inputFormPluralVersion = lengthHub[2][2]
                }

                lengthHub[3].contains(input) -> {
                    converter.mm2m(); inputform = if (quantity == 1.0) lengthHub[3][1] else lengthHub[3][2]
                    inputFormPluralVersion = lengthHub[3][2]

                }


                lengthHub[4].contains(input) -> {
                    converter.mile2m(); inputform = if (quantity == 1.0) lengthHub[4][1] else lengthHub[4][2]
                    inputFormPluralVersion = lengthHub[4][2]
                }

                lengthHub[5].contains(input) -> {
                    converter.y2m(); inputform = if (quantity == 1.0) lengthHub[5][1] else lengthHub[5][2]
                    inputFormPluralVersion = lengthHub[5][2]
                }

                lengthHub[6].contains(input) -> {
                    converter.f2m(); inputform = if (quantity == 1.0) lengthHub[6][1] else lengthHub[6][2]
                    inputFormPluralVersion = lengthHub[6][2]
                }

                lengthHub[7].contains(input) -> {
                    converter.i2m(); inputform = if (quantity == 1.0) lengthHub[7][1] else lengthHub[7][2]
                    inputFormPluralVersion = lengthHub[7][2]
                }
            }

            when {
                massHub[0].contains(output) -> {
                    outputform = if (converter.grams == 1.0) massHub[0][1] else massHub[0][2]
                    outputFormPluralVersion = massHub[0][2]
                }

                massHub[1].contains(output) -> {
                    converter.g2kg(); outputform = if (converter.grams == 1.0) massHub[1][1] else massHub[1][2]
                    outputFormPluralVersion = massHub[1][2]
                }

                massHub[2].contains(output) -> {
                    converter.g2mg(); outputform = if (converter.grams == 1.0) massHub[2][1] else massHub[2][2]
                    outputFormPluralVersion = massHub[2][2]
                }

                massHub[3].contains(output) -> {
                    converter.g2p(); outputform = if (converter.grams == 1.0) massHub[3][1] else massHub[3][2]
                    outputFormPluralVersion = massHub[3][2]
                }

                massHub[4].contains(output) -> {
                    converter.g2o(); outputform = if (converter.grams == 1.0) massHub[4][1] else massHub[4][2]
                    outputFormPluralVersion = massHub[4][2]
                }

                lengthHub[0].contains(output) -> {
                    outputform = if (converter.meters == 1.0) lengthHub[0][1] else lengthHub[0][2]
                    outputFormPluralVersion = lengthHub[0][2]
                }

                lengthHub[1].contains(output) -> {
                    converter.m2km(); outputform = if (converter.meters == 1.0) lengthHub[1][1] else lengthHub[1][2]
                    outputFormPluralVersion = lengthHub[1][2]
                }

                lengthHub[2].contains(output) -> {
                    converter.m2cm(); outputform = if (converter.meters == 1.0) lengthHub[2][1] else lengthHub[2][2]
                     outputFormPluralVersion = lengthHub[2][2]
                }

                lengthHub[3].contains(output) -> {
                    converter.m2mm(); outputform = if (converter.meters == 1.0) lengthHub[3][1] else lengthHub[3][2]
                     outputFormPluralVersion = lengthHub[3][2]
                }

                lengthHub[4].contains(output) -> {
                    converter.m2mile(); outputform = if (converter.meters == 1.0) lengthHub[4][1] else lengthHub[4][2]
                     outputFormPluralVersion = lengthHub[4][2]
                }

                lengthHub[5].contains(output) -> {
                    converter.m2y(); outputform = if (converter.meters == 1.0) lengthHub[5][1] else lengthHub[5][2]
                     outputFormPluralVersion = lengthHub[5][2]
                }

                lengthHub[6].contains(output) -> {
                    converter.m2f(); outputform = if (converter.meters == 1.0) lengthHub[6][1] else lengthHub[6][2]
                     outputFormPluralVersion = lengthHub[6][2]
                }

                lengthHub[7].contains(output) -> {
                    converter.m2i(); outputform = if (converter.meters == 1.0) lengthHub[7][1] else lengthHub[7][2]
                     outputFormPluralVersion = lengthHub[7][2]
                }

            }

            println(
                when {

                    massHub.flatten().contains(input) && massHub.flatten()
                        .contains(output) -> "$quantity $inputform is ${converter.grams} $outputform"

                    lengthHub.flatten().contains(input) && lengthHub.flatten()
                        .contains(output) -> "$quantity $inputform is ${converter.meters} $outputform"


                    else -> "Conversion from $inputFormPluralVersion to $outputFormPluralVersion is impossible"
                }
            )
            println()

        } catch (e: Exception) {
            println("Conversion from ??? to ??? is impossible")
            println()
        }
    }
}

class Converter(val quantity: Double) {
    var grams = Double.MIN_VALUE

    var meters = Double.MIN_VALUE

    //Mass Hub
    //Mass units to Grams

    fun g2g(): Double {
        grams = quantity
        return grams
    }

    fun kg2g(): Double {
        grams = quantity * 1000.0
        return grams
    }

    fun mg2g(): Double {
        grams = quantity * 0.001
        return grams
    }

    fun p2g(): Double {
        grams = quantity * 453.592
        return grams
    }

    fun o2g(): Double {
        grams = quantity * 28.3495
        return grams
    }

    //Grams to Mass Units

    fun g2kg(): Double {
        grams *= (1 / 1000.0)
        return grams
    }

    fun g2mg(): Double {
        grams *= (1 / 0.001)
        return grams
    }

    fun g2p(): Double {
        grams *= (1 / 453.592)
        return grams
    }

    fun g2o(): Double {
        grams *= (1 / 28.3495)
        return grams
    }


    //Length Hub
    //Length units to Meters

    fun m2m(): Double {
        meters = quantity
        return meters
    }

    fun km2m(): Double {
        meters = quantity * 1000.0
        return meters
    }

    fun cm2m(): Double {
        meters = quantity * 0.01
        return meters
    }

    fun mm2m(): Double {
        meters = quantity * 0.001
        return meters
    }

    fun mile2m(): Double {
        meters = quantity * 1609.35
        return meters
    }

    fun y2m(): Double {
        meters = quantity * 0.9144
        return meters
    }

    fun f2m(): Double {
        meters = quantity * 0.3048
        return meters
    }

    fun i2m(): Double {
        meters = quantity * 0.0254
        return meters
    }

    //Meters to Length Units

    fun m2km(): Double {
        meters *= 0.001
        return meters
    }

    fun m2cm(): Double {
        meters *= (1 / 0.01)
        return meters
    }

    fun m2mm(): Double {
        meters *= (1 / 0.001)
        return meters
    }

    fun m2mile(): Double {
        meters *= (1 / 1609.35)
        return meters
    }

    fun m2y(): Double {
        meters *= (1 / 0.9144)
        return meters
    }

    fun m2f(): Double {
        meters *= (1 / 0.3048)
        return meters
    }

    fun m2i(): Double {
        meters *= (1 / 0.0254)
        return meters
    }
}

