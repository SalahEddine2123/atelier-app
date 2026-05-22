package com.example.furnitureworkshop.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "materials",
    foreignKeys = [
        ForeignKey(
            entity = Project::class,
            parentColumns = ["id"],
            childColumns = ["projectId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["projectId"])]
)
data class Material(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val projectId: Int,
    val name: String,
    val type: MaterialType,
    val quantity: Double,
    val unit: String,
    val unitPrice: Double,
    val totalPrice: Double = quantity * unitPrice,
    val supplier: String? = null,
    val purchaseDate: Long? = null
)

enum class MaterialType {
    WOOD,
    METAL,
    GLASS,
    FABRIC,
    LEATHER,
    HARDWARE,
    FINISH,
    OTHER
}
