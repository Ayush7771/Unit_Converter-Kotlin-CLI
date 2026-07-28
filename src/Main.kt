
import java.util.*

fun main(){
    val scanner = Scanner(System.`in`)
    while (true){
        print("Enter what you want to convert (or exit): ")
        val quantityOrExit = scanner.next().lowercase()


        if (quantityOrExit == "exit") break

        val quantity = quantityOrExit.toDouble()
        val inputUnit = scanner.next().lowercase()
        val to = scanner.next()
        val outputUnit = scanner.next().lowercase()

        var inputForm = Unit.DEFAULT
        var outputForm = Unit.DEFAULT

        for (i in Unit.entries){
            if (listOf(i.short, i.singular, i.plural).contains(inputUnit)) inputForm = i
            if (listOf(i.short, i.singular, i.plural).contains(outputUnit)) outputForm = i
        }

        if (inputForm != Unit.DEFAULT && outputForm != Unit.DEFAULT && inputForm.type == outputForm.type){
            val isQuantitySingular = (quantity == 1.0)
            val result = (quantity * inputForm.value) / outputForm.value
            val isResultSingular = (result == 1.0)

            println(
                "$quantity ${if (isQuantitySingular) inputForm.singular else inputForm.plural} is $result ${if (isResultSingular) outputForm.singular else outputForm.plural}\n"
            )
        } else{
            println("Conversion from ${inputForm.plural} to ${outputForm.plural} is impossible\n")
        }


    }
}

enum class Unit(val short : String, val singular : String, val plural : String, val value : Double, val type : String){
    DEFAULT("???", "???", "???", 1.0, "default"),

    //Mass Hub
    GRAM("g", "gram", "grams",1.0,"mass"),
    KILOGRAM("kg", "kilogram", "kilograms",1000.0,"mass"),
    MILLIGRAM("mg", "milligram", "milligrams",0.001,"mass"),
    POUND("lb", "pound", "pounds",453.592,"mass"),
    OUNCE("oz", "ounce", "ounces",28.3495,"mass"),

    //Length Hub
    METER("m", "meter", "meters",1.0,"length"),
    KILOMETER("km", "kilometer", "kilometers",1000.0,"length"),
    CENTIMETER("cm", "centimeter", "centimeters",0.01,"length"),
    MILLIMETER("mm", "millimeter", "millimeters",0.001,"length"),
    MILE("mi", "mile", "miles",1609.35,"length"),
    YARD("yd", "yard", "yards",0.9144,"length"),
    FOOT("ft", "foot", "feet",0.3048,"length"),
    INCH("in", "inch", "inches",0.0254,"length")
}