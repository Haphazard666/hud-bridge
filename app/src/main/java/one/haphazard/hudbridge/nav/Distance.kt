package one.haphazard.hudbridge.nav

/** Parses "200 m", "1.2 km", "200 מ'", "1.2 ק"מ" into metres. */
object Distance {
    private val re = Regex("""(\d+(?:[.,]\d+)?)\s*(km|ק"מ|ק״מ|ק''מ|מטרים|מטר|m|מ'|מ׳)(?![A-Za-zא-ת])""", RegexOption.IGNORE_CASE)

    fun parseMeters(text: CharSequence?): Int? {
        val m = re.find(text ?: return null) ?: return null
        val value = m.groupValues[1].replace(',', '.').toDoubleOrNull() ?: return null
        val unit = m.groupValues[2].lowercase()
        val isKm = unit == "km" || unit.startsWith("ק")
        return Math.round(if (isKm) value * 1000 else value).toInt()
    }
}
