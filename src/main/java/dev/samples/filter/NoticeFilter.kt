package dev.samples.filter

data class Notice(
    val app: String,
    val category: String? = null,
    val ongoing: Boolean = false,
    val groupSummary: Boolean = false,
    val title: String = "",
    val text: String = ""
)

enum class Decision { DISABLED, BLOCKED_APP, SYSTEM_CATEGORY, ONGOING, GROUP_SUMMARY, UNSELECTED_APP, EMPTY, SHOW }

class NoticeFilter(private val selected: Set<String>, private val blocked: Set<String>) {
    fun decide(notice: Notice, enabled: Boolean, includeOtherApps: Boolean): Decision = when {
        !enabled -> Decision.DISABLED
        notice.app in blocked -> Decision.BLOCKED_APP
        notice.category in setOf("transport", "service", "sys", "progress", "status") -> Decision.SYSTEM_CATEGORY
        notice.ongoing -> Decision.ONGOING
        notice.groupSummary -> Decision.GROUP_SUMMARY
        notice.app !in selected && !includeOtherApps -> Decision.UNSELECTED_APP
        notice.title.isBlank() && notice.text.isBlank() -> Decision.EMPTY
        else -> Decision.SHOW
    }
}
