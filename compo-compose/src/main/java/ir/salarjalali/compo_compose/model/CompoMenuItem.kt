package ir.salarjalali.compo_compose.model

data class CompoMenuItem(
    val label: String,
    val icon: Int,
    val selectedIcon: Int? = null,
    var isSelected: Boolean = false
)
