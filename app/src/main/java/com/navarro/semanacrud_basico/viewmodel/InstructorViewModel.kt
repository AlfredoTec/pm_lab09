package com.navarro.semanacrud_basico.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.navarro.semanacrud_basico.data.db.AppDatabase
import com.navarro.semanacrud_basico.data.model.Instructor
import com.navarro.semanacrud_basico.repository.InstructorRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class InstructorViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: InstructorRepository

    val instructors: StateFlow<List<Instructor>>

    init {
        val dao = AppDatabase.getInstance(application).instructorDao()
        repository = InstructorRepository(dao)

        instructors = repository.getAll()
            .map { it }
            .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
    }

    fun deleteInstructor(instructor: Instructor) {
        viewModelScope.launch { repository.deleteInstructor((instructor)) }
    }

    fun insertInstructor(apellido: String, nombre: String, horas: Int, pagoHora: Double) {
        val inst = Instructor(
            apellido = apellido,
            nombre = nombre,
            horasDictadas = horas,
            pagoPorHora = pagoHora
        )

        viewModelScope.launch { repository.insert(inst) }
    }
}