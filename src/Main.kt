import java.lang.classfile.constantpool.DoubleEntry
import java.util.Scanner
import kotlin.concurrent.fixedRateTimer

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
        val input = scanner.next().lowercase()
        val to = scanner.next()
        val output = scanner.next().lowercase()
        val converter = Converter(quantity)
        var inputform = "???"
        var outputform = "???"

        when {
            massHub[0].contains(input) -> {
                converter.g2g(); inputform = if (quantity == 1.0) massHub[0][1] else massHub[0][2]
            }

            massHub[1].contains(input) -> {
                converter.kg2g(); inputform = if (quantity == 1.0) massHub[1][1] else massHub[1][2]
            }

            massHub[2].contains(input) -> {
                converter.mg2g(); inputform = if (quantity == 1.0) massHub[2][1] else massHub[2][2]
            }

            massHub[3].contains(input) -> {
                converter.p2g(); inputform = if (quantity == 1.0) massHub[3][1] else massHub[3][2]
            }

            massHub[4].contains(input) -> {
                converter.o2g(); inputform = if (quantity == 1.0) massHub[4][1] else massHub[4][2]
            }
        }
        when {
            massHub[0].contains(output) -> {
                outputform = if (converter.grams == 1.0) massHub[0][1] else massHub[0][2]
            }

            massHub[1].contains(output) -> {
                converter.g2kg(); outputform = if (converter.grams == 1.0) massHub[1][1] else massHub[1][2]
            }

            massHub[2].contains(output) -> {
                converter.g2mg(); outputform = if (converter.grams == 1.0) massHub[2][1] else massHub[2][2]
            }

            massHub[3].contains(output) -> {
                converter.g2p(); outputform = if (converter.grams == 1.0) massHub[3][1] else massHub[3][2]
            }

            massHub[4].contains(output) -> {
                converter.g2o(); outputform = if (converter.grams == 1.0) massHub[4][1] else massHub[4][2]
            }
        }
        println(
            if (inputform == "???" || outputform == "???") {
                "Conversion from $inputform to $outputform is impossible"
            } else "$quantity $inputform is ${converter.grams} $outputform"
        )
        println()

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
        meters *= (1 / 1000)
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

/*One meter equals 1 meter.

One kilometer equals 1000 meters.

One centimeter equals 0.01 meters.

One millimeter equals 0.001 meters.

One mile equals 1609.35 meters.

One yard equals 0.9144 meters.

One foot equals 0.3048 meters.

One inch equals 0.0254 meters.*/