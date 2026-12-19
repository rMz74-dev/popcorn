package com.popcorn.live.ui.live

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ChannelPressTest {
    private val press = ChannelPress()

    @Test
    fun shortPressPlaysOnce() {
        press.down(0, false)
        assertEquals(ChannelPress.Action.Play, press.release(100, 500, false))
        assertNull(press.release(100, 500, false))
    }

    @Test
    fun remoteRepeatsOpenOneMenuEvenWithSyntheticTimestamps() {
        press.down(0, false)
        press.down(1, true)
        press.down(2, false)
        assertEquals(ChannelPress.Action.Menu, press.release(0, 500, false))
        assertNull(press.release(0, 500, false))
    }

    @Test
    fun heldWithoutRepeatsUsesDeviceTimeout() {
        press.down(0, false)
        assertEquals(ChannelPress.Action.Menu, press.release(500, 500, false))
    }

    @Test
    fun cancellationAndLostFocusIgnoreRelease() {
        press.down(0, false)
        assertNull(press.release(600, 500, true))
        press.down(0, false)
        press.cancel()
        press.down(1, true)
        assertNull(press.release(600, 500, false))
    }
}
