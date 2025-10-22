package com.navarro.semanacrud_basico.presentation.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import com.navarro.semanacrud_basico.data.model.Instructor
import com.navarro.semanacrud_basico.viewmodel.InstructorViewModel

@Composable
fun InstructorListScreen(viewModel: InstructorViewModel) {
    val instructorState = viewModel.instructors.collectAsState()

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {

        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = "Lista de Instructores",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn {
                items(instructorState.value){ instructor ->
                    InstructorRow(instructor, viewModel)
                    Divider(modifier = Modifier.padding(vertical = 4.dp))
                }
            }
        }
    }
}

@Composable
fun InstructorRow(instructor: Instructor, viewModel: InstructorViewModel) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Text(
            text = "${instructor.apellido}, ${instructor.nombre}",
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Horas dictadas: ${instructor.horasDictadas}",
            style = MaterialTheme.typography.bodyMedium
        )
        Text(
            text = "Pago por hora: S/. ${instructor.pagoPorHora}"
        )
        Spacer(modifier = Modifier.height(4.dp))
        Button(
            onClick = { viewModel.deleteInstructor(instructor) }
        ) {
            Text("Eliminar")
        }
    }
}