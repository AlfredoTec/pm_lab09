package com.navarro.semanacrud_basico.repository

import com.navarro.semanacrud_basico.data.dao.InstructorDao
import com.navarro.semanacrud_basico.data.model.Instructor
import kotlinx.coroutines.flow.Flow

class InstructorRepository(private val dao: InstructorDao) {

    suspend fun insert(instructor: Instructor): Long{
        return dao.insert(instructor)
    }

    suspend fun deleteInstructor(instructor: Instructor) {
        dao.deleteInstructor(instructor)
    }

    fun getAll(): Flow<List<Instructor>> = dao.getAllInstrcutors()
}