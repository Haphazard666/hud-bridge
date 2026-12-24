package one.haphazard.hudbridge

import one.haphazard.hudbridge.hud.HudDirection
import one.haphazard.hudbridge.hud.HudProtocol
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import one.haphazard.hudbridge.nav.Eta
import one.haphazard.hudbridge.nav.Keywords
import one.haphazard.hudbridge.nav.MapsText
import one.haphazard.hudbridge.nav.Distance
import java.util.Calendar

/** Expected strings were computed from the stock app's decompiled BuildHudMessage. */
class HudProtocolTest {
    private fun s(b: ByteArray) = String(b, Charsets.US_ASCII)

    @Test fun rightTurn250m() =
        assertEquals("^MTABagcBAAMA+gEAAAAD$", s(HudProtocol.direction(HudDirection.RIGHT, 250)))

    @Test fun eta25minAnd18point3km() =
        assertEquals("^MTABQQcJABkAtw==$", s(HudProtocol.eta(25 * 60, 18_300)))

    @Test fun hebrewRoadNameIsSkipped() = assertNull(HudProtocol.roadName("דרך הים"))

    // Same format as the real notifications, with a made-up street name.
    @Test fun mapsTitle() {
        val t = MapsText.parseTitle("210\u00A0m · Turn left onto Example St", null)!!
        assertEquals(210, t.distanceM)
        assertEquals("Example St", t.road)
        assertEquals(HudDirection.LEFT, Keywords.guess(t.instruction))
    }

    @Test fun mapsArrival() {
        val now = Calendar.getInstance().apply { set(2026, 10, 10, 14, 6, 0) }
        assertEquals(8 * 60, Eta.secondsUntilArrival("Arrive 14:14", now))
        assertEquals(8 * 60, Eta.secondsUntilArrival("Arrive 2:14 PM", now))
    }

    @Test fun wazeDistances() {
        assertEquals(3400, Distance.parseMeters("3.4 ק״מ"))
        assertEquals(990, Distance.parseMeters("990 מ'"))
        assertEquals(HudDirection.STRAIGHT, Keywords.guess("המשך ישר"))
    }
}
