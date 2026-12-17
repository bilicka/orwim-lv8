package com.example.animations

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf

data class Task(
    val id: Int,
    val title: String,
    val dueDate: String,
    val isDone: MutableState<Boolean> = mutableStateOf(false)
)

val allTasks = listOf(
    Task(1, "Buy groceries", "Tomorrow"),
    Task(2, "Finish lab exercise", "Friday"),
    Task(3, "Call the dentist", "Next week"),
    Task(4, "Pay electricity bill", "Monday"),
    Task(5, "Read chapter 6", "Wednesday"),
    Task(6, "Write project report", "Friday"),
    Task(7, "Clean the kitchen", "Saturday"),
    Task(8, "Book train tickets", "Next week"),
    Task(9, "Water the plants", "Today"),
    Task(10, "Reply to emails", "Today"),
    Task(11, "Renew library card", "Next week"),
    Task(12, "Prepare presentation", "Thursday"),
    Task(13, "Go to the gym", "Tuesday"),
    Task(14, "Return package", "Friday"),
    Task(15, "Update CV", "Next month"),
    Task(16, "Plan weekend trip", "Saturday"),
    Task(17, "Backup laptop", "Monday"),
    Task(18, "Buy birthday gift", "Sunday"),
    Task(19, "Study for quiz", "Thursday"),
    Task(20, "Schedule car service", "Next month")
)
