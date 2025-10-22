package com.example.upc_barcode

object UPCAEncoder {
    // UPC-A L patterns (left part)
    val Lp = intArrayOf(
        0x0D, // 0001101
        0x19, // 0011001
        0x13, // 0010011
        0x3D, // 0111101
        0x23, // 0100011
        0x31, // 0110001
        0x2F, // 0101111
        0x3B, // 0111011
        0x37, // 0110111
        0x0B  // 0001011
    )

    // UPC-A R patterns (right part)
    val Rp = intArrayOf(
        0x72, // 1110010
        0x66, // 1100110
        0x6C, // 1101100
        0x42, // 1000010
        0x5C, // 1011100
        0x4E, // 1001110
        0x50, // 1010000
        0x44, // 1000100
        0x48, // 1001000
        0x74  // 1110100
    )

    // get bit from pattern on given position
    fun getBit(pattern: Int, bitPosition: Int): Int {
        return (pattern shr bitPosition) and 1 // shr = shift right
    }
}
