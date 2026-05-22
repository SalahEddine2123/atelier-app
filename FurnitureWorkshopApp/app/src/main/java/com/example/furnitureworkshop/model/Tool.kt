package com.example.furnitureworkshop.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tools")
data class Tool(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val category: ToolCategory,
    val serialNumber: String? = null,
    val purchaseDate: Long? = null,
    val condition: ToolCondition = ToolCondition.GOOD,
    val isAvailable: Boolean = true,
    val location: String? = null,
    val notes: String? = null
)

enum class ToolCategory {
    POWER_TOOLS,
    HAND_TOOLS,
    CUTTING_TOOLS,
    SANDING_TOOLS,
    CLAMPS,
    MEASURING_TOOLS,
    SAFETY_EQUIPMENT,
    OTHER
}

enum class ToolCondition {
    EXCELLENT,
    GOOD,
    FAIR,
    POOR,
    NEEDS_REPAIR
}
