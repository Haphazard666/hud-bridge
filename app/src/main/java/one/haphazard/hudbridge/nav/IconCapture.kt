package one.haphazard.hudbridge.nav

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.drawable.Icon
import android.util.Log
import one.haphazard.hudbridge.hud.HudDirection
import java.io.File

/**
 * Waze and Google Maps both put the turn arrow in the notification's large icon, as a bitmap.
 * This turns that bitmap into a small fingerprint, looks it up in [IconTable], and while we are
 * still learning, saves every new arrow as a PNG so it can be labelled.
 *
 * Saved to: Android/data/one.haphazard.hudbridge/files/icons/<source>_<hash>.png
 * plus index.tsv with the text that was on screen when each arrow first appeared.
 */
object IconCapture {
    private const val TAG = "HudIcon"
    private const val N = 16
    private val seen = HashSet<String>()

    /** 16x16 "is this pixel part of the arrow" bitmap, as 64 hex chars. Null when there is no icon. */
    fun fingerprint(context: Context, icon: Icon?): Pair<String, Bitmap>? {
        val d = runCatching { icon?.loadDrawable(context) }.getOrNull() ?: return null
        val full = Bitmap.createBitmap(64, 64, Bitmap.Config.ARGB_8888)
        d.setBounds(0, 0, 64, 64); d.draw(Canvas(full))
        val small = Bitmap.createScaledBitmap(full, N, N, true)
        // Arrow pixels are whatever differs from the corner (background) pixel.
        val bg = small.getPixel(0, 0)
        val sb = StringBuilder(N * N / 4)
        var nibble = 0; var bits = 0
        for (y in 0 until N) for (x in 0 until N) {
            val p = small.getPixel(x, y)
            val diff = kotlin.math.abs(Color.alpha(p) - Color.alpha(bg)) +
                kotlin.math.abs(luma(p) - luma(bg))
            nibble = (nibble shl 1) or (if (diff > 96) 1 else 0)
            if (++bits == 4) { sb.append(Integer.toHexString(nibble)); nibble = 0; bits = 0 }
        }
        return sb.toString() to full
    }

    private fun luma(p: Int) = (Color.red(p) * 3 + Color.green(p) * 6 + Color.blue(p)) / 10

    /** Look the arrow up; remember unknown ones on disk. Returns null when we cannot tell. */
    fun classify(context: Context, source: String, icon: Icon?, label: String): HudDirection? {
        val (hash, bmp) = fingerprint(context, icon) ?: return null
        val hit = IconTable.lookup(source, hash)
        if (seen.add("$source/$hash")) save(context, source, hash, bmp, label, hit)
        return hit
    }

    private fun save(ctx: Context, source: String, hash: String, bmp: Bitmap, label: String, hit: HudDirection?) {
        runCatching {
            val dir = File(ctx.getExternalFilesDir(null), "icons").apply { mkdirs() }
            val png = File(dir, "${source}_$hash.png")
            if (!png.exists()) png.outputStream().use { bmp.compress(Bitmap.CompressFormat.PNG, 100, it) }
            File(dir, "index.tsv").appendText(
                "${System.currentTimeMillis()}\t$source\t$hash\t${hit ?: "UNKNOWN"}\t${label.replace('\t', ' ').replace('\n', ' ')}\n",
            )
        }.onFailure { Log.w(TAG, "icon save failed", it) }
    }

    fun hamming(a: String, b: String): Int {
        if (a.length != b.length) return Int.MAX_VALUE
        var n = 0
        for (i in a.indices) n += Integer.bitCount(a[i].digitToInt(16) xor b[i].digitToInt(16))
        return n
    }
}

/**
 * Fingerprint -> arrow. Starts empty on purpose: it gets filled from the PNGs collected
 * on real drives. Matching tolerates small rendering differences.
 */
object IconTable {
    private const val MAX_DISTANCE = 20 // of 256 bits

    private val waze: Map<String, HudDirection> = mapOf(
        // "hash" to HudDirection.RIGHT,
    )
    private val maps: Map<String, HudDirection> = mapOf(
        // First labelled arrow, from the bench test: "Turn left onto Example St".
        "0000000004000e001c003ff07ffc380c1c060e06000600060006000600000000" to HudDirection.LEFT,
    )

    fun lookup(source: String, hash: String): HudDirection? {
        val table = if (source == "waze") waze else maps
        table[hash]?.let { return it }
        return table.entries
            .map { IconCapture.hamming(it.key, hash) to it.value }
            .filter { it.first <= MAX_DISTANCE }
            .minByOrNull { it.first }?.second
    }
}
