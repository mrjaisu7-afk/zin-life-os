package com.zinlifeos.app.domain

/** Stable identifiers for the six user-approved modules. Do not rename IDs after release. */
enum class ModuleSpec(val id: String, val title: String, val icon: String) {
    GOALS("goals", "Goals Management", "🎯"),
    HABITS("habits", "Habit Tracker", "📈"),
    TASKS("tasks", "Task Manager", "✅"),
    RAMDEV("ramdev", "Ramdev Fashion Manager", "🛍️"),
    LIFE("life", "Personal Life Tracker", "🌱"),
    LEARNING("learning", "Learning & Skill Development", "📚");

    companion object {
        fun fromId(id: String): ModuleSpec? = entries.firstOrNull { it.id == id }
    }
}
