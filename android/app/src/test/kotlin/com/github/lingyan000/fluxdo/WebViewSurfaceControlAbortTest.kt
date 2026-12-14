package com.github.lingyan000.fluxdo

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WebViewSurfaceControlAbortTest {
    private val markers = listOf(
        "nullptr passed as aSurfaceControl argument",
        "ASurfaceTransactionStats_getPreviousReleaseFenceFd",
        "libwebviewchromium.so",
    )

    @Test
    fun matchesAcrossBinaryFieldsWithoutGpuVendor() {
        assertTrue(isWebViewSurfaceControlAbort(markers.joinToString("\u0000\u00ff")))
    }

    @Test
    fun rejectsPartialSignatures() {
        for (missing in markers) {
            val trace = (markers - missing).joinToString("\u0000")
            assertFalse(isWebViewSurfaceControlAbort(trace))
        }
        assertFalse(isWebViewSurfaceControlAbort(""))
    }
}
