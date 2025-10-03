package com.ginaf.rekomendasibubur.data.room

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "alternatives")
data class Alternative (
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Int = 0,

    @ColumnInfo(name = "name")
    val name: String,

    @ColumnInfo(name = "score_total_sales")
    val scoreTotalSales: Double,

    @ColumnInfo(name = "score_price")
    val scorePrice: Double,

    @ColumnInfo(name = "score_flavor")
    val scoreFlavor: Double,

    @ColumnInfo(name = "score_size")
    val scoreSize: Double
)