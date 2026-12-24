package com.jarvis.topper.data.repository

import com.jarvis.topper.data.local.dao.StudentDao
import com.jarvis.topper.data.local.entity.StudentEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StudentRepository @Inject constructor(private val studentDao: StudentDao) {
    suspend fun createStudent(
        name: String,
        classLevel: String,
        board: String,
        subjects: String,
        isGuest: Boolean,
        heroName: String = "",
        preferredLanguage: String = "Hindi"
    ): Long {
        val now = System.currentTimeMillis()
        return studentDao.insertStudent(
            StudentEntity(
                name = name,
                heroName = if (isGuest && heroName.isBlank()) "Rookie" else heroName,
                classLevel = classLevel,
                board = board,
                subjects = subjects,
                preferredLanguage = preferredLanguage,
                isGuest = isGuest,
                createdAt = now,
                lastActiveAt = now
            )
        )
    }

    suspend fun createGuestProfile(): Long =
        createStudent("Commander", "6", "Other", "Maths,Science,English", true, heroName = "Rookie")

    suspend fun getActiveStudent(): StudentEntity? = studentDao.getActiveStudent()

    fun observeActiveStudent(): Flow<StudentEntity?> = studentDao.observeActiveStudent()

    suspend fun addXp(studentId: Int, xpToAdd: Int) {
        require(xpToAdd >= 0) { "XP to add cannot be negative" }
        val student = studentDao.getStudentById(studentId)
            ?: throw IllegalArgumentException("Student profile $studentId does not exist")
        val updatedXp = student.totalXp + xpToAdd
        studentDao.updateXp(studentId, updatedXp, (updatedXp / 100) + 1)
    }

    suspend fun updateLastActive(studentId: Int) {
        studentDao.updateLastActive(studentId, System.currentTimeMillis())
    }

    suspend fun updateStudent(student: StudentEntity) = studentDao.updateStudent(student)
    suspend fun deleteStudent(studentId: Int) = studentDao.deleteStudentById(studentId)
    suspend fun deleteAllStudents() = studentDao.deleteAllStudents()
}
