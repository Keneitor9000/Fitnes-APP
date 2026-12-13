package org.insbaixcamp.fitnessapp.ui.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.insbaixcamp.fitnessapp.ui.theme.FitnessAppTheme
import java.util.Locale

val PrimaryGreenColor = Color(0xFF087D58)
val LightGreenBg = Color(0xFFEAF7F0)
val OrangeColor = Color(0xFFF58232)
val TextDark = Color(0xFF101426)
val TextGray = Color(0xFF687083)
val BorderColor = Color(0xFFE8EAF0)

@Composable
fun WeightTrackingScreen(
    viewModel: WeightViewModel = viewModel(),
    onBackClick: () -> Unit = {}
) {
    var newWeightInput by remember { mutableStateOf("") }
    var selectedPeriod by remember { mutableStateOf("Tot") }
    var expandedPeriodMenu by remember { mutableStateOf(false) }

    val weights = viewModel.weights
    val currentWeight = viewModel.currentWeight
    val targetWeight = viewModel.targetWeight
    val bmi = viewModel.bmi
    val bmiStatus = viewModel.bmiStatus

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        // Cabecera
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Tornar",
                    tint = TextDark
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Seguiment del pes",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = TextDark
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // 3. Resumen del peso (3 tarjetas horizontales)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            SummaryCard(
                icon = Icons.Default.FitnessCenter,
                iconTint = PrimaryGreenColor,
                iconBg = LightGreenBg,
                label = "Pes actual",
                value = "$currentWeight kg",
                modifier = Modifier.weight(1f)
            )
            SummaryCard(
                icon = Icons.Default.Flag,
                iconTint = OrangeColor,
                iconBg = Color(0xFFFFF3E0),
                label = "Pes objectiu",
                value = "$targetWeight kg",
                modifier = Modifier.weight(1f)
            )
            SummaryCardWithStatus(
                icon = Icons.Default.BarChart,
                iconTint = PrimaryGreenColor,
                iconBg = LightGreenBg,
                label = "IMC",
                value = String.format(Locale.getDefault(), "%.1f", bmi),
                status = bmiStatus,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // 4. Registrar un nou pes
        Text(
            text = "Registrar un nou pes",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = TextDark
        )
        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = newWeightInput,
            onValueChange = { newWeightInput = it },
            label = { Text("Nou pes (kg)") },
            placeholder = { Text("Ex: 59.5") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = PrimaryGreenColor,
                unfocusedBorderColor = BorderColor
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                if (newWeightInput.isNotBlank()) {
                    viewModel.addWeight(newWeightInput)
                    newWeightInput = ""
                }
            },
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreenColor),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text(
                text = "Guardar pes",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        // 5. Evolució del pes: Gráfica
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Evolució del pes",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = TextDark
            )

            Box {
                OutlinedButton(
                    onClick = { expandedPeriodMenu = true },
                    shape = RoundedCornerShape(10.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text(selectedPeriod, fontSize = 12.sp, color = TextDark)
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(Icons.Default.ArrowDropDown, contentDescription = null, tint = TextDark)
                }
                DropdownMenu(
                    expanded = expandedPeriodMenu,
                    onDismissRequest = { expandedPeriodMenu = false }
                ) {
                    listOf("Últim mes", "Últims 3 mesos", "Últims 6 mesos", "Últim any", "Tot").forEach { period ->
                        DropdownMenuItem(
                            text = { Text(period) },
                            onClick = {
                                selectedPeriod = period
                                expandedPeriodMenu = false
                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, BorderColor),
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Text(
                    text = "Pes (kg)",
                    fontSize = 12.sp,
                    color = TextGray
                )
                Spacer(modifier = Modifier.height(8.dp))

                if (weights.isEmpty()) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Encara no hi ha dades suficients", color = TextGray)
                    }
                } else {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val sortedWeights = weights.sortedBy { it.dateMillis }
                            if (sortedWeights.isEmpty()) return@Canvas

                            val maxW = sortedWeights.maxOf { it.weight }.coerceAtLeast(targetWeight + 5f)
                            val minW = sortedWeights.minOf { it.weight }.coerceAtMost(targetWeight - 5f)
                            val rangeW = (maxW - minW).coerceAtLeast(1f)

                            val width = size.width
                            val height = size.height

                            val stepX = if (sortedWeights.size > 1) width / (sortedWeights.size - 1) else width

                            // Línea de objetivo naranja
                            val targetY = height - ((targetWeight - minW) / rangeW) * height
                            drawLine(
                                color = OrangeColor,
                                start = Offset(0f, targetY),
                                end = Offset(width, targetY),
                                strokeWidth = 3f
                            )

                            // Puntos y línea verde
                            val path = Path()
                            val points = sortedWeights.mapIndexed { index, record ->
                                val x = index * stepX
                                val y = height - ((record.weight - minW) / rangeW) * height
                                Offset(x, y)
                            }

                            points.forEachIndexed { index, offset ->
                                if (index == 0) path.moveTo(offset.x, offset.y)
                                else path.lineTo(offset.x, offset.y)
                            }

                            drawPath(
                                path = path,
                                color = PrimaryGreenColor,
                                style = Stroke(width = 4f)
                            )

                            points.forEach { offset ->
                                drawCircle(
                                    color = PrimaryGreenColor,
                                    radius = 6f,
                                    center = offset
                                )
                                drawCircle(
                                    color = Color.White,
                                    radius = 3f,
                                    center = offset
                                )
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        weights.sortedBy { it.dateMillis }.forEach { record ->
                            Text(
                                text = record.dateString.substring(0, 5),
                                fontSize = 10.sp,
                                color = TextGray
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // 6. Últims registres
        Text(
            text = "Últims registres",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = TextDark
        )
        Spacer(modifier = Modifier.height(12.dp))

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                weights.sortedByDescending { it.dateMillis }.forEachIndexed { index, record ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                shape = CircleShape,
                                color = LightGreenBg,
                                modifier = Modifier.size(36.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Default.DateRange,
                                        contentDescription = null,
                                        tint = PrimaryGreenColor,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = record.dateString,
                                fontSize = 14.sp,
                                color = TextDark,
                                fontWeight = FontWeight.Medium
                            )
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "${record.weight} kg",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextDark
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            IconButton(
                                onClick = { viewModel.deleteWeight(record.id) },
                                modifier = Modifier.size(24.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Delete,
                                    contentDescription = "Eliminar",
                                    tint = Color.Gray,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }

                    if (index < weights.size - 1) {
                        HorizontalDivider(color = BorderColor)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun SummaryCard(
    icon: ImageVector,
    iconTint: Color,
    iconBg: Color,
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor),
        modifier = modifier.height(110.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Surface(
                shape = CircleShape,
                color = iconBg,
                modifier = Modifier.size(32.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = iconTint,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
            Column {
                Text(text = label, fontSize = 11.sp, color = TextGray)
                Text(text = value, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = TextDark)
            }
        }
    }
}

@Composable
fun SummaryCardWithStatus(
    icon: ImageVector,
    iconTint: Color,
    iconBg: Color,
    label: String,
    value: String,
    status: String,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, BorderColor),
        modifier = modifier.height(110.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Surface(
                shape = CircleShape,
                color = iconBg,
                modifier = Modifier.size(32.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = iconTint,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
            Column {
                Text(text = label, fontSize = 11.sp, color = TextGray)
                Row(
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(text = value, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextDark)
                    Text(text = status, fontSize = 11.sp, color = PrimaryGreenColor, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WeightTrackingScreenPreview() {
    FitnessAppTheme {
        WeightTrackingScreen()
    }
}
