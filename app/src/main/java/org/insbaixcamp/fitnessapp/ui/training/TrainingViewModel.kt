package org.insbaixcamp.fitnessapp.ui.training

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import org.insbaixcamp.fitnessapp.data.Exercise
import org.insbaixcamp.fitnessapp.data.ExerciseApiClient
import org.insbaixcamp.fitnessapp.data.ExerciseResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class TrainingViewModel : ViewModel() {

    var exercises by mutableStateOf<List<Exercise>>(
        emptyList()
    )
        private set

    var isLoading by mutableStateOf(false)
        private set

    var error by mutableStateOf<String?>(null)
        private set

    var hasNextPage by mutableStateOf(false)
        private set

    private var nextCursor: String? = null
    private var currentCall: Call<ExerciseResponse>? = null

    init {
        loadExercises()
    }

    fun loadExercises() {
        nextCursor = null
        hasNextPage = false
        exercises = emptyList()
        requestExercises(null)
    }

    fun loadMore() {
        if (isLoading || !hasNextPage) return

        val cursor = nextCursor ?: return
        requestExercises(cursor)
    }

    private fun requestExercises(cursor: String?) {

        if (isLoading) return

        isLoading = true
        error = null

        val call = ExerciseApiClient.service
            .getExercises(after = cursor)

        currentCall = call

        call.enqueue(object : Callback<ExerciseResponse> {

            override fun onResponse(
                call: Call<ExerciseResponse>,
                response: Response<ExerciseResponse>
            ) {
                if (call !== currentCall) return

                isLoading = false
                currentCall = null

                val body = response.body()

                if (response.isSuccessful &&
                    body?.success == true) {

                    exercises = if (cursor == null) {
                        body.data
                    } else {
                        exercises + body.data
                    }

                    nextCursor = body.meta.nextCursor

                    hasNextPage =
                        body.meta.hasNextPage &&
                        nextCursor != null

                } else {
                    // Fallback mock exercises on HTTP error
                    loadMockExercises()
                }
            }

            override fun onFailure(
                call: Call<ExerciseResponse>,
                t: Throwable
            ) {
                if (call !== currentCall) return

                isLoading = false
                currentCall = null

                if (!call.isCanceled) {
                    // Fallback mock exercises when server is unreachable
                    loadMockExercises()
                }
            }
        })
    }

    private fun loadMockExercises() {
        exercises = listOf(
            Exercise(
                exerciseId = "1",
                name = "Flexions (Push-up)",
                gifUrl = "https://images.unsplash.com/photo-1598971861758-154f3e9c5225?w=200",
                bodyParts = listOf("Pit", "Tríceps"),
                equipments = listOf("Pes corporal"),
                targetMuscles = listOf("Pit"),
                instructions = listOf("Col·loca't en posició de planxa", "Baixa el cos", "Puja")
            ),
            Exercise(
                exerciseId = "2",
                name = "Esquat (Squat)",
                gifUrl = "https://images.unsplash.com/photo-1574680096145-d05b474e2155?w=200",
                bodyParts = listOf("Cames"),
                equipments = listOf("Pes corporal"),
                targetMuscles = listOf("Quadríceps", "Glutes"),
                instructions = listOf("Separa les cames", "Flexiona els genolls", "Puja")
            ),
            Exercise(
                exerciseId = "3",
                name = "Press d'espatlles",
                gifUrl = "https://images.unsplash.com/photo-1581009146145-b5ef050c2e1e?w=200",
                bodyParts = listOf("Espatlles"),
                equipments = listOf("Mancuernes"),
                targetMuscles = listOf("Deltoides"),
                instructions = listOf("Aixeca les mancuernes amunt", "Baixa amb control")
            )
        )
        error = null
    }

    override fun onCleared() {
        currentCall?.cancel()
        currentCall = null
        super.onCleared()
    }
}
