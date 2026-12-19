package com.popcorn.live.ui.player

import com.popcorn.live.R
import org.junit.Assert.assertEquals
import org.junit.Test

class PlayerViewLayoutTest {
    @Test
    fun usesNativeSurfaceOnAffectedFireTv() {
        assertEquals(R.layout.popcorn_surface_player_view, playerViewLayout("AFTKA"))
    }

    @Test
    fun preservesTextureOnOtherDevices() {
        assertEquals(R.layout.popcorn_player_view, playerViewLayout("AFTMM"))
        assertEquals(R.layout.popcorn_player_view, playerViewLayout("Android TV"))
    }
}
