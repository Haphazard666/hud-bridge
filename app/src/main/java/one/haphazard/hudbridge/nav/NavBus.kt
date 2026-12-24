package one.haphazard.hudbridge.nav

import kotlinx.coroutines.flow.MutableStateFlow

/**
 * Single in-process meeting point between the notification listener and the HUD service.
 * Both live in the same process, so there is no IPC link that can go stale.
 */
object NavBus {
    /** Latest navigation state, or null when no navigation is running. */
    val current = MutableStateFlow<NavUpdate?>(null)
}
