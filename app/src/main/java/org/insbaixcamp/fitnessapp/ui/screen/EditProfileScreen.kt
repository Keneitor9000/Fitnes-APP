package org.insbaixcamp.fitnessapp.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.insbaixcamp.fitnessapp.ui.Components.DropdownTextField
import org.insbaixcamp.fitnessapp.ui.Components.OutlinedDatePickerField
import org.insbaixcamp.fitnessapp.ui.theme.FitnessAppTheme

@Composable
fun EditProfileScreen(
    onBackClick: () -> Unit = {}
) {
    var nombre by rememberSaveable { mutableStateOf("Laia Soler") }
    var correo by rememberSaveable { mutableStateOf("laia.soler@exemple.com") }
    var dataNaixementMillis by rememberSaveable { mutableStateOf<Long?>(null) }
    var genere by rememberSaveable { mutableStateOf("Dona") }

    var alcada by rememberSaveable { mutableStateOf("165") }
    var pes by rememberSaveable { mutableStateOf("60") }
    var objectiuPes by rememberSaveable { mutableStateOf("55") }

    var objectiuPrincipal by rememberSaveable { mutableStateOf("Guanyar massa muscular") }
    var nivellActivitat by rememberSaveable { mutableStateOf("Moderat") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Tornar",
                    tint = Color.DarkGray
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Editar perfil",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = Color.DarkGray
            )
        }

        Spacer(modifier = Modifier.height(20.dp))


        Text(
            text = "Foto de perfil",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.DarkGray
        )
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(125.dp)
                    .clip(CircleShape)
                    .background(Color.LightGray)
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = { },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE8F5E9)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.CameraAlt,
                        contentDescription = null,
                        tint = PrimaryGreen,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Canviar foto",
                        color = PrimaryGreen,
                        fontWeight = FontWeight.Medium
                    )
                }

                Button(
                    onClick = { },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFEBEE)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = null,
                        tint = Color(0xFFD32F2F),
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Eliminar foto",
                        color = Color(0xFFD32F2F),
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))


        Text(
            text = "Dades personals",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.DarkGray
        )
        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nom complet") },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = correo,
            onValueChange = { correo = it },
            label = { Text("Correu electrònic") },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedDatePickerField(
            label = "Data de naixement",
            selectedDateMillis = dataNaixementMillis,
            onDateSelected = { dataNaixementMillis = it },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        DropdownTextField(
            label = "Gènere",
            opcions = listOf("Dona", "Home", "Altre"),
            valorSeleccionat = genere,
            onValorSeleccionat = { genere = it },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))


        Text(
            text = "Dades físiques",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.DarkGray
        )
        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = alcada,
                onValueChange = { alcada = it },
                label = { Text("Alçada (cm)") },
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = pes,
                onValueChange = { pes = it },
                label = { Text("Pes (kg)") },
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = objectiuPes,
                onValueChange = { objectiuPes = it },
                label = { Text("Obj. pes (kg)") },
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))


        Text(
            text = "Objectiu principal",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.DarkGray
        )
        Spacer(modifier = Modifier.height(12.dp))

        DropdownTextField(
            label = "Objectiu principal",
            opcions = listOf(
                "Guanyar massa muscular",
                "Millorar la salut",
                "Mantenir el pes"
            ),
            valorSeleccionat = objectiuPrincipal,
            onValorSeleccionat = { objectiuPrincipal = it },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))


        Text(
            text = "Nivell d’activitat",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.DarkGray
        )
        Spacer(modifier = Modifier.height(12.dp))

        DropdownTextField(
            label = "Nivell d’activitat",
            opcions = listOf(
                "Sedentari",
                "Lleuger",
                "Moderat",
                "Actiu",
                "Molt actiu"
            ),
            valorSeleccionat = nivellActivitat,
            onValorSeleccionat = { nivellActivitat = it },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun EditProfileScreenPreview() {
    FitnessAppTheme {
        EditProfileScreen()
    }
}
