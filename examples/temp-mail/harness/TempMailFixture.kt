// Not part of the app: scripts/build-example.sh copies this file into
// android/app/src/test/kotlin/ai/m3ecanvas/ inside a scratch copy of android/, builds there, and
// throws the copy away. The app tree in this repository is never modified.
package ai.m3ecanvas

import ai.m3ecanvas.core.Action
import ai.m3ecanvas.core.CONTENT_W
import ai.m3ecanvas.core.Doc
import ai.m3ecanvas.core.EventKind
import ai.m3ecanvas.core.FRAME_GAP
import ai.m3ecanvas.core.Frame
import ai.m3ecanvas.core.Group
import ai.m3ecanvas.core.Item
import ai.m3ecanvas.core.Kind
import ai.m3ecanvas.core.Lang
import ai.m3ecanvas.core.NavTab
import ai.m3ecanvas.core.PHONE_H
import ai.m3ecanvas.core.PHONE_MARGIN
import ai.m3ecanvas.core.PHONE_W
import ai.m3ecanvas.core.ShapeAxis
import ai.m3ecanvas.core.Strings
import ai.m3ecanvas.core.ThemeDoc
import ai.m3ecanvas.core.Transition
import ai.m3ecanvas.core.Variant
import ai.m3ecanvas.core.makeItem
import ai.m3ecanvas.core.stringsOf

/**
 * A disposable-mailbox app, built as a design so Bannaa Studio's own builder can assemble it.
 *
 * Three screens: the inbox with a live address card, one message, and the address screen where the
 * expiry counts down. The screens carry sample data because the exported runtime draws a design and
 * follows its arrows; it does not make network calls. See examples/temp-mail/README.md for what that
 * means.
 */
object TempMailFixture {

    const val ADDRESS = "k7f2@tempmail.dev"
    const val TIMER = "09:41"
    const val PACKAGE = "ai.m3ecanvas.tempmail"
    const val APP_NAME = "Temp Mail"

    private const val BACK_TARGET = "back"

    /* ids that repeat from run to run, so the exported design diffs cleanly instead of changing
       every time the app makes a new one */
    private var seq = 0
    private fun nid(prefix: String) = prefix + "-" + (++seq).toString().padStart(2, '0')

    private class Screen(val frame: Frame, val groups: MutableList<Group>) {
        val left get() = frame.x + PHONE_MARGIN
        val top get() = frame.y
        fun add(item: Item, x: Int = left, y: Int) {
            groups += Group(nid("g"), x, y, ShapeAxis.X, listOf(item))
        }
        fun run(items: List<Item>, x: Int = left, y: Int, axis: ShapeAxis = ShapeAxis.X) {
            groups += Group(nid("g"), x, y, axis, items)
        }
    }

    fun design(lang: Lang = Lang.En): Doc {
        seq = 0
        val s = stringsOf(lang)
        val groups = mutableListOf<Group>()
        val frames = mutableListOf<Frame>()

        fun screen(index: Int, name: String) = Screen(
            Frame(nid("f"), name, index * (PHONE_W + FRAME_GAP), 0), groups,
        )

        fun item(kind: Kind, block: (Item) -> Item = { it }): Item = block(makeItem(kind, s).copy(id = nid("i")))

        fun text(label: String, size: Int, y: Int, x: Int? = null, bold: Boolean = false) = Item(
            id = nid("t"), kind = Kind.Text, label = label, size = size, bold = bold,
        ).let { groups += Group(nid("g"), x ?: 0, y, ShapeAxis.X, listOf(it)) }

        val inbox = screen(0, "Inbox")
        val message = screen(1, "Message")
        val address = screen(2, "Address")
        frames += inbox.frame; frames += message.frame; frames += address.frame

        /* ---------------- Inbox ---------------- */
        inbox.add(
            item(Kind.TopAppBar) {
                it.copy(label = APP_NAME, icon = "menu", icon2 = "refresh", size = PHONE_W, size2 = 64,
                    actions = mapOf("icon2" to Action(address.frame.id, Transition.Fade)))
            }, x = inbox.frame.x, y = inbox.top,
        )
        inbox.add(
            item(Kind.Card) {
                it.copy(label = ADDRESS, supporting = "Expires in $TIMER · tap to manage", icon = "schedule",
                    size = CONTENT_W, size2 = 124, variant = Variant.Tonal, noImage = true, action = Action(address.frame.id))
            }, y = inbox.top + 88,
        )
        text("Inbox", 22, inbox.top + 264, x = inbox.left, bold = true)
        inbox.run(
            listOf(
                item(Kind.ListItem) {
                    it.copy(label = "no-reply@github.com", supporting = "Your verification code is 481 902",
                        icon = "chat_bubble", size = CONTENT_W, action = Action(message.frame.id, Transition.SlideLeft))
                },
                item(Kind.ListItem) {
                    it.copy(label = "team@figma.com", supporting = "Weekly digest · 3 files shared with you",
                        icon = "chat_bubble", size = CONTENT_W, action = Action(message.frame.id, Transition.SlideLeft))
                },
                item(Kind.ListItem) {
                    it.copy(label = "billing@cloud.dev", supporting = "Invoice #2041 paid · 12.00 USD",
                        icon = "chat_bubble", size = CONTENT_W, action = Action(message.frame.id, Transition.SlideLeft))
                },
            ), axis = ShapeAxis.Y, y = inbox.top + 316,
        )
        inbox.add(
            item(Kind.ExtendedFab) {
                it.copy(label = "New address", icon = "refresh", size2 = 56, variant = Variant.Filled,
                    action = Action(address.frame.id, Transition.SlideUp))
            }, x = inbox.frame.x + PHONE_W - PHONE_MARGIN - 176, y = inbox.top + PHONE_H - 104 - 72,
        )
        inbox.add(
            item(Kind.BottomNav) {
                it.copy(size = PHONE_W, selected = 0, tabs = listOf(
                    NavTab("chat_bubble", "Inbox"), NavTab("schedule", "Address"), NavTab("info", "How it works"),
                ), actions = mapOf(
                    "tab:1" to Action(address.frame.id), "tab:2" to Action(address.frame.id),
                    "tab:0" to Action(BACK_TARGET),
                ))
            }, x = inbox.frame.x, y = inbox.top + PHONE_H - 104,
        )

        /* ---------------- Message ---------------- */
        message.add(
            item(Kind.TopAppBar) {
                it.copy(label = "Verification code", icon = "arrow_back", icon2 = "delete", size = PHONE_W, size2 = 64,
                    action = Action(BACK_TARGET, Transition.SlideLeft),
                    actions = mapOf(
                        "icon" to Action(BACK_TARGET, Transition.SlideLeft),
                        "icon2" to Action(kind = EventKind.Message, message = "Message deleted · it never left the device"),
                    ))
            }, x = message.frame.x, y = message.top,
        )
        message.add(
            item(Kind.ListItem) {
                it.copy(label = "GitHub", supporting = "no-reply@github.com · 2 min ago", icon = "chat_bubble",
                    size = CONTENT_W)
            }, y = message.top + 88,
        )
        message.add(
            item(Kind.Card) {
                it.copy(label = "Use 481 902 to finish signing in. The code expires in ten minutes.",
                    supporting = "", variant = Variant.Outlined, noImage = true, size = CONTENT_W, size2 = 148)
            }, y = message.top + 176,
        )
        message.add(
            item(Kind.Card) {
                it.copy(label = "481 902", supporting = "expires in 10 minutes", size = CONTENT_W, size2 = 112,
                    variant = Variant.Filled, noImage = true, contentAlign = "center")
            }, y = message.top + 356,
        )
        message.run(
            listOf(
                item(Kind.Button) {
                    it.copy(label = "Back to inbox", icon = "arrow_back", variant = Variant.Outlined, size = CONTENT_W,
                        action = Action(inbox.frame.id, Transition.SlideLeft))
                },
            ), y = message.top + PHONE_H - 104 - 72,
        )

        /* ---------------- Address ---------------- */
        address.add(
            item(Kind.TopAppBar) {
                it.copy(label = "Your address", icon = "arrow_back", size = PHONE_W, size2 = 64,
                    action = Action(BACK_TARGET, Transition.SlideLeft),
                    actions = mapOf("icon" to Action(BACK_TARGET, Transition.SlideLeft)))
            }, x = address.frame.x, y = address.top,
        )
        address.add(
            item(Kind.TextField) { it.copy(label = ADDRESS, supporting = "Temporary", icon = "content_copy", size = CONTENT_W) },
            y = address.top + 88,
        )
        text("Expires", 22, address.top + 176, x = address.left)
        text(TIMER, 45, address.top + 208, x = address.frame.x + 148, bold = true)
        address.run(
            listOf(
                item(Kind.IconButton) { it.copy(icon = "pause", variant = Variant.Tonal, size = 64) },
                item(Kind.IconButton) { it.copy(icon = "refresh", variant = Variant.Outlined, size = 64) },
            ), x = address.frame.x + PHONE_W / 2 - 72, y = address.top + 288,
        )
        address.add(
            item(Kind.Button) {
                it.copy(label = "Show the address", icon = "content_copy", variant = Variant.Filled, size = CONTENT_W,
                    action = Action(kind = EventKind.Message, message = ADDRESS))
            }, y = address.top + 376,
        )
        text("How it works", 22, address.top + 432, x = address.left, bold = true)
        address.run(
            listOf(
                item(Kind.ListItem) { it.copy(label = "No sign-up, no password", icon = "check_circle", size = CONTENT_W, supporting = null) },
                item(Kind.ListItem) { it.copy(label = "Messages vanish with the timer", icon = "check_circle", size = CONTENT_W, supporting = null) },
                item(Kind.ListItem) { it.copy(label = "Nothing is kept after you leave", icon = "check_circle", size = CONTENT_W, supporting = null) },
            ), axis = ShapeAxis.Y, y = address.top + 470,
        )
        address.run(
            listOf(
                item(Kind.Button) {
                    it.copy(label = "Back to inbox", icon = "arrow_back", variant = Variant.Tonal, size = CONTENT_W,
                        action = Action(inbox.frame.id, Transition.SlideLeft))
                },
            ), y = address.top + PHONE_H - 104 - 72,
        )

        return Doc(
            groups = groups, frames = frames, paletteKey = "teal", title = APP_NAME, theme = ThemeDoc(),
        )
    }
}
