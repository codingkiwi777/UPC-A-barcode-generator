package com.example.upc_barcode

object UPCAValidator {
    // calculation of check digit for UPC-A
    fun calculateCheckDigit(code: String): Int {
        // first 11 numbers (without the 11th one - the check number)
        val digits = code.take(11)

        var sumOdd = 0
        var sumEven = 0

        for (i in digits.indices) {
            // digitToInt bcs its char (but number - digit)
            val digit = digits[i].digitToInt()
            if (i % 2 == 0) {
                sumOdd += digit
            } else {
                sumEven += digit
            }
        }

        val total = (sumOdd * 3) + sumEven
        val checkDigit = (10 - (total % 10)) % 10

        return checkDigit
    }

    // Kontrola platnosti UPC-A kódu
    fun isValidUPCA(code: String): Boolean {
        if (code.length != 12) return false

        val calculatedCheckDigit = calculateCheckDigit(code)
        val actualCheckDigit = code[11].digitToInt()

        return calculatedCheckDigit == actualCheckDigit
    }
}
