package dev.samples.filter

import android.app.Activity
import android.os.Bundle
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val column = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            fitsSystemWindows = true
            setPadding(24, 48, 24, 24)
        }
        val enabled = CheckBox(this).apply { text = "Enable reminders"; isChecked = true }
        val all = CheckBox(this).apply { text = "Include other apps" }
        val output = TextView(this)
        column.addView(enabled)
        column.addView(all)
        column.addView(output)
        val filter = NoticeFilter(setOf("sample.calendar"), setOf(packageName))
        val fixtures = listOf(
            "Calendar event" to Notice("sample.calendar", title = "Lunch"),
            "Chat message" to Notice("sample.chat", text = "Hello"),
            "Music player" to Notice("sample.music", category = "transport", title = "Playing"),
            "Active timer" to Notice("sample.calendar", ongoing = true, title = "Timer"),
            "Grouped reminders" to Notice("sample.calendar", groupSummary = true, title = "Events"),
            "Empty reminder" to Notice("sample.calendar"),
            "Own notification" to Notice(packageName, title = "Running")
        )
        fun refresh() {
            output.text = fixtures.joinToString("\n\n") { (label, item) ->
                "$label — ${filter.decide(item, enabled.isChecked, all.isChecked)}"
            }
        }
        enabled.setOnCheckedChangeListener { _, _ -> refresh() }
        all.setOnCheckedChangeListener { _, _ -> refresh() }
        setContentView(ScrollView(this).apply { addView(column) })
        refresh()
    }
}
