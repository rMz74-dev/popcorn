package com.popcorn.live.ui.player

import android.os.Build
import androidx.annotation.LayoutRes
import com.popcorn.live.R

// On Fire TV AFTKA, TextureView produced blue skin tones on the TV.
@LayoutRes
internal fun playerViewLayout(model: String = Build.MODEL): Int =
    if (model == "AFTKA") R.layout.popcorn_surface_player_view else R.layout.popcorn_player_view
