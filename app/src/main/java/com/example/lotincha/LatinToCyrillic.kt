package com.example.lotincha

object LatinToCyrillic {
    private val singleMap = mapOf(
        'a' to 'а', 'b' to 'б', 'd' to 'д', 'e' to 'е', 'f' to 'ф',
        'g' to 'г', 'h' to 'ҳ', 'i' to 'и', 'j' to 'ж', 'k' to 'к',
        'l' to 'л', 'm' to 'м', 'n' to 'н', 'o' to 'о', 'p' to 'п',
        'q' to 'қ', 'r' to 'р', 's' to 'с', 't' to 'т', 'u' to 'у',
        'v' to 'в', 'x' to 'х', 'y' to 'й', 'z' to 'з'
    )

    private val digraphMap = mapOf(
        "sh" to 'ш', "ch" to 'ч', "yo" to 'ё', "yu" to 'ю', "ya" to 'я',
        "o'" to 'ў', "o’" to 'ў', "g'" to 'ғ', "g’" to 'ғ'
    )

    fun convertStep(prevChar: Char?, rawInput: Char): Pair<Int, String> {
        val prevLower = prevChar?.lowercaseChar()
        val currLower = rawInput.lowercaseChar()

        if (prevLower != null) {
            val pair = "$prevLower$currLower"
            digraphMap[pair]?.let { cyr ->
                val out = if (rawInput.isUpperCase() || prevChar.isUpperCase()) cyr.uppercaseChar() else cyr
                return 1 to out.toString()
            }
        }

        val mapped = singleMap[currLower] ?: return 0 to rawInput.toString()
        val out = if (rawInput.isUpperCase()) mapped.uppercaseChar() else mapped
        return 0 to out.toString()
    }
}
