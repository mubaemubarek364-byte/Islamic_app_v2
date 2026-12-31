package com.example

import androidx.compose.ui.geometry.Offset
import com.example.ui.screens.MUSHAF_MAX_ZOOM
import com.example.ui.screens.MUSHAF_MIN_ZOOM
import com.example.ui.screens.clampMushafPanOffset
import com.example.ui.screens.clampMushafZoom
import com.example.ui.screens.mushafPageAssetUri
import com.example.ui.screens.nextMushafDoubleTapZoom
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class MadaniMushafAssetsTest {

    @Test
    fun mushafAssetUriMapsAndClampsPages1To604() {
        assertEquals("file:///android_asset/mushaf/001.jpg", mushafPageAssetUri(1))
        assertEquals("file:///android_asset/mushaf/050.jpg", mushafPageAssetUri(50))
        assertEquals("file:///android_asset/mushaf/282.jpg", mushafPageAssetUri(282))
        assertEquals("file:///android_asset/mushaf/450.jpg", mushafPageAssetUri(450))
        assertEquals("file:///android_asset/mushaf/604.jpg", mushafPageAssetUri(604))
        assertEquals("file:///android_asset/mushaf/001.jpg", mushafPageAssetUri(0))
        assertEquals("file:///android_asset/mushaf/604.jpg", mushafPageAssetUri(999))
    }

    @Test
    fun zoomBoundsDoubleTapCycleAndPanClampingWorkCleanly() {
        assertEquals(MUSHAF_MIN_ZOOM, clampMushafZoom(0.4f), 0.0001f)
        assertEquals(MUSHAF_MAX_ZOOM, clampMushafZoom(8.0f), 0.0001f)
        assertEquals(2.6f, clampMushafZoom(2.6f), 0.0001f)

        val z1 = nextMushafDoubleTapZoom(1.0f)
        val z2 = nextMushafDoubleTapZoom(z1)
        val z3 = nextMushafDoubleTapZoom(z2)
        assertTrue(z1 > 2.0f)
        assertTrue(z2 > z1)
        assertEquals(MUSHAF_MIN_ZOOM, z3, 0.0001f)

        // At 1x zoom, pan stays strictly centered
        assertEquals(Offset.Zero, clampMushafPanOffset(Offset(200f, -300f), 1.0f, 1000f, 1600f))
        // At 3x zoom on 1000x1600 viewport, maxX=1000, maxY=1600
        val clamped = clampMushafPanOffset(Offset(1500f, -2000f), 3.0f, 1000f, 1600f)
        assertEquals(1000f, clamped.x, 0.001f)
        assertEquals(-1600f, clamped.y, 0.001f)
    }

    @Test
    fun all604AuthenticRedAllahMadaniPagesAreBundledOfflineAsValidJpeg() {
        val candidates = listOf(
            File("src/main/assets/mushaf"),
            File("app/src/main/assets/mushaf")
        )
        val mushafDir = candidates.firstOrNull { it.exists() && it.isDirectory }
        assertTrue("Bundled mushaf assets directory missing", mushafDir != null)
        val dir = mushafDir!!

        for (page in 1..604) {
            val file = File(dir, "${page.toString().padStart(3, '0')}.jpg")
            assertTrue("Missing Mushaf page $page (${file.name})", file.exists())
            assertTrue("Empty or truncated Mushaf page $page (${file.length()} bytes)", file.length() > 50_000L)
            val header = file.inputStream().use { stream ->
                val buf = ByteArray(3)
                assertEquals("Short header on page $page", 3, stream.read(buf))
                buf
            }
            val isJpeg = header[0] == 0xFF.toByte() &&
                header[1] == 0xD8.toByte() &&
                header[2] == 0xFF.toByte()
            assertTrue("Page $page is not a valid JPEG image", isJpeg)
        }

        val attribution = File(dir, "ATTRIBUTION.txt")
        assertTrue("Attribution file missing", attribution.exists() && attribution.length() > 100L)
    }
}
