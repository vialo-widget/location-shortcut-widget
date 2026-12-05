package com.vialo.app.data.feedback

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

/**
 * One-shot UI messages that need to survive across screen navigation —
 * "Saved Mom's place", "Deleted Café" (with Undo), etc.
 *
 * The origin screen (Add / Edit / Home tile sheet) frequently pops itself
 * off the back stack right after posting, so a screen-local Snackbar
 * would flash and disappear. Emitting through a process-wide SharedFlow
 * lets a single [androidx.compose.material3.SnackbarHost] hosted at the
 * root of [com.vialo.app.ui.VialoApp] show the message on whatever screen
 * is on top when it arrives.
 *
 * [FeedbackMessage.onAction] is optional — supply it together with an
 * [actionLabel] to turn the snackbar into an actionable one (typically
 * "Undo" on a destructive action). The lambda runs in the same scope as
 * the snackbar collector, i.e. on the app's UI-safe scope, so ViewModel-
 * scoped work should hop back to its own scope internally if needed.
 */
data class FeedbackMessage(
    val text: String,
    val actionLabel: String? = null,
    val onAction: (suspend () -> Unit)? = null,
)

class UiFeedback(private val scope: CoroutineScope) {
    // Buffer of 8: we never expect more than one or two messages queued at
    // once, but the extra slack means a burst (e.g. delete + immediate
    // add) doesn't drop anything if the collector hasn't drained yet.
    private val _messages = MutableSharedFlow<FeedbackMessage>(extraBufferCapacity = 8)
    val messages: SharedFlow<FeedbackMessage> = _messages.asSharedFlow()

    /** Fire-and-forget from any ViewModel. Emission is non-suspending from
     *  the caller's point of view — we hop through [scope] so a caller in
     *  a viewModelScope isn't tied to the collector's lifetime. */
    fun post(message: FeedbackMessage) {
        scope.launch { _messages.emit(message) }
    }
}
