package org.insbaixcamp.fitnessapp.data

data class WeightRecord(
    val id: Long,
    val weight: Float,
    val dateMillis: Long,
    val dateString: String
)
