package com.example.upc_barcode

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color

@Composable
fun BarcodeCanvas(
    code: String,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val rectWidth = size.width
        val rectHeight = size.height

        // white background
        drawRect(
            color = Color.White,
            topLeft = Offset(0f, 0f),
            size = androidx.compose.ui.geometry.Size(rectWidth, rectHeight)
        )

        // width of one module (lines and spaces)
        val moduleWidth = rectWidth / 95f  // UPC-A has 95 modules

        var currentX = 0f

        // helper function for drawing one bit
        fun drawBit(bit: Int) {
            if (bit == 1) {
                // black line
                drawRect(
                    color = Color.Black,
                    topLeft = Offset(currentX, 0f),
                    size = androidx.compose.ui.geometry.Size(moduleWidth, rectHeight)
                )
            }
            // if 0, no drawing
            currentX += moduleWidth
        }

        // START guard: 101
        drawBit(1)
        drawBit(0)
        drawBit(1)

        // left part: first 6 numbers coded by L-patterns
        for (i in 0 until 6) {
            val digit = code[i].digitToInt()
            val pattern = UPCAEncoder.Lp[digit]

            // go through 7 bits (highest to lowers)
            for (bitPosition in 6 downTo 0) {
                val bit = UPCAEncoder.getBit(pattern, bitPosition)
                drawBit(bit)
            }
        }

        // MIDDLE guard: 01010
        drawBit(0)
        drawBit(1)
        drawBit(0)
        drawBit(1)
        drawBit(0)

        // right part: last 6 numbers coded by R-patterns
        for (i in 6 until 12) {
            val digit = code[i].digitToInt()
            val pattern = UPCAEncoder.Rp[digit]

            // go through 7 bits (highest to lowers)
            for (bitPosition in 6 downTo 0) {
                val bit = UPCAEncoder.getBit(pattern, bitPosition)
                drawBit(bit)
            }
        }

        // END guard: 101
        drawBit(1)
        drawBit(0)
        drawBit(1)
    }
}
