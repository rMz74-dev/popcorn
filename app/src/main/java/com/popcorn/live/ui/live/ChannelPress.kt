package com.popcorn.live.ui.live

// Wait for key-up so the opening press cannot also activate the first dialog button.
internal class ChannelPress {
    enum class Action { Play, Menu }

    private var pending: Action? = null

    fun down(repeatCount: Int, longPress: Boolean) {
        if (repeatCount == 0) pending = Action.Play
        if (pending != null && (longPress || repeatCount > 0)) pending = Action.Menu
    }

    fun cancel() {
        pending = null
    }

    fun release(durationMs: Long, timeoutMs: Long, canceled: Boolean): Action? {
        val action = pending
        cancel()
        if (canceled || action == null) return null
        return if (durationMs >= timeoutMs) Action.Menu else action
    }
}
