package com.zinlifeos.app.ui

data class AppModule(val id: String, val title: String, val subtitle: String, val icon: String)

val appModules = listOf(
    AppModule("goals", "Goals Management", "Goals, sub-goals aur progress", "🎯"),
    AppModule("habits", "Habit Tracker", "Good habits aur bad habits", "📈"),
    AppModule("tasks", "Task Manager", "Daily, one-time aur recurring tasks", "✅"),
    AppModule("ramdev", "Ramdev Fashion Manager", "Shop daily work aur customer orders", "🛍️"),
    AppModule("life", "Personal Life Tracker", "Routine, fitness aur self-improvement", "🌱"),
    AppModule("learning", "Learning & Skill Development", "Skills, practice aur learning resources", "📚")
)
