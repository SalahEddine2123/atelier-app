package com.example.furnitureworkshop.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "projects")
data class Project(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val clientName: String,
    val description: String,
    val status: ProjectStatus = ProjectStatus.PLANNING,
    val startDate: Long = System.currentTimeMillis(),
    val estimatedEndDate: Long? = null,
    val actualEndDate: Long? = null,
    val budget: Double = 0.0,
    val actualCost: Double = 0.0
)

enum class ProjectStatus {
    PLANNING,
    IN_PROGRESS,
    COMPLETED,
    ON_HOLD,
    CANCELLED
}
