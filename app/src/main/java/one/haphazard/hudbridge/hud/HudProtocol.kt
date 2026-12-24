package one.haphazard.hudbridge.hud

import java.util.Base64

/**
 * WiiYii HUD wire format. See docs/protocol.md.
 *
 * Raw frame:  31 30 | CK_HI CK_LO | 07 | PARAM | PAYLOAD
 * Checksum:   sum of every other byte in the frame (16 bit, big endian)
 * On the wire: "^" + Base64(frame) + "$" as ASCII text
 */
object HudProtocol {
    private const val H0 = 0x31
    private const val H1 = 0x30
    private const val LEN_MARK = 0x07

    const val MSG_DIRECTION = 1
    const val MSG_CAMERA = 3
    const val MSG_LANES = 4
    const val MSG_ROAD_NAME = 6
    const val MSG_ETA = 9

    fun frame(param: Int, payload: ByteArray): ByteArray {
        val sum = (H0 + H1 + LEN_MARK + param + payload.sumOf { it.toInt() and 0xFF }) and 0xFFFF
        val raw = byteArrayOf(
            H0.toByte(), H1.toByte(),
            (sum shr 8).toByte(), sum.toByte(),
            LEN_MARK.toByte(), param.toByte(),
        ) + payload
        return ("^" + Base64.getEncoder().encodeToString(raw) + "$").toByteArray(Charsets.US_ASCII)
    }

    /** Next turn. [distanceM] in metres. [second] defaults to the same icon, as the stock app does. */
    fun direction(dir: HudDirection, distanceM: Int, second: HudDirection? = null): ByteArray {
        val d = dir.code
        val d2 = (second ?: dir).code
        val dist = distanceM.coerceAtLeast(0)
        return frame(
            MSG_DIRECTION,
            byteArrayOf(
                (d shr 8).toByte(), d.toByte(),
                (dist shr 8).toByte(), dist.toByte(),      // low 16 bits
                0x01,
                (dist shr 24).toByte(), (dist shr 16).toByte(), // high 16 bits
                (d2 shr 8).toByte(), d2.toByte(),
            ),
        )
    }

    /** Remaining trip time and distance. HUD shows distance in 100 m units. */
    fun eta(remainingSeconds: Int, remainingMeters: Int): ByteArray {
        val minutes = Math.round(remainingSeconds / 60.0).toInt().coerceIn(0, 15359)
        val hundredM = Math.round(remainingMeters / 100.0).toInt().coerceIn(0, 65535)
        return frame(
            MSG_ETA,
            byteArrayOf(
                (minutes / 60).toByte(), (minutes % 60).toByte(),
                (hundredM shr 8).toByte(), hundredM.toByte(),
            ),
        )
    }

    /**
     * Road name. The HUD font is GB2312: Latin and Chinese only.
     * Hebrew cannot be encoded, so we return null and skip the frame.
     */
    fun roadName(name: String): ByteArray? {
        val text = name.trim()
        if (text.isEmpty()) return null
        val gb = charset("GB2312")
        if (!gb.newEncoder().canEncode(text)) return null
        val bytes = text.toByteArray(gb)
        if (bytes.size > 255) return null
        return frame(MSG_ROAD_NAME, byteArrayOf(bytes.size.toByte()) + bytes)
    }

    /** Speed camera ahead. Pass null or 0 to clear it. */
    fun camera(distanceM: Int?): ByteArray {
        val d = (distanceM ?: 0).coerceIn(0, 65535)
        return if (d == 0) frame(MSG_CAMERA, byteArrayOf(0, 0, 0))
        else frame(MSG_CAMERA, byteArrayOf(1, (d shr 8).toByte(), d.toByte()))
    }
}
