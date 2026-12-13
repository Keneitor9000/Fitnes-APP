package org.insbaixcamp.fitnessapp.ui.screen

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import org.insbaixcamp.fitnessapp.data.WeightRecord
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class WeightViewModel : ViewModel() {

    var weights by mutableStateOf(
        listOf(
            WeightRecord(1, 61.0f, 1790985600000L, "01/10/2026"),
            WeightRecord(2, 60.5f, 1791590400000L, "08/10/2026"),
            WeightRecord(3, 60.0f, 1792195200000L, "15/10/2026"),
            WeightRecord(4, 59.5f, 1792800000000L, "22/10/2026")
        )
    )
        private set

    var targetWeight by mutableStateOf(55.0f)
        private set

    var heightCm by mutableStateOf(165.0f)
        private set

    val currentWeight: Float
        get() = weights.maxByOrNull { it.dateMillis }?.weight ?: 60.0f

    val bmi: Float
        get() {
            val heightM = heightCm / 100f
            if (heightM <= 0f) return 0f
            return currentWeight / (heightM * heightM)
        }

    val bmiStatus: String
        get() = when {
            bmi < 18.5f -> "Baix pes"
            bmi in 18.5f..24.9f -> "Normal"
            bmi in 25.0f..29.9f -> "Sobrepès"
            else -> "Obesitat"
        }

    fun addWeight(weightInput: String) {
        val w = weightInput.replace(",", ".").toFloatOrNull() ?: return
        if (w <= 0f) return

        val currentTime = System.currentTimeMillis()
        val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        val dateStr = sdf.format(Date(currentTime))

        val newRecord = WeightRecord(
            id = System.currentTimeMillis(),
            weight = w,
            dateMillis = currentTime,
            dateString = dateStr
        )

        weights = listOf(newRecord) + weights
    }

    fun deleteWeight(id: Long) {
        weights = weights.filter { it.id != id }
    }
}
