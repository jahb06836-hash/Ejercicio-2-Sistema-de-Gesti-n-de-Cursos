package edu.itvo.sistemadegestindecursos



import models.*
import logic.*
import org.junit.Test
import org.junit.Assert.*

class   TestCourse {

    @Test
    fun `no debe permitir mas de 30 estudiantes por curso`() {
        val validador = RegistrationValidator()
        val sistema = CourseSystem(validador)
        val profe = Teacher("Juan Perez", "Sistemas")
        val curso = Course("Programación", "PRG1", profe)

        // Llenamos el curso con 30 alumnos
        for (i in 1..30) {
            val alumno = Student("$i", "Alumno $i")
            sistema.inscribirEstudiante(alumno, curso)
        }

        // Intentamos inscribir al 31
        val alumno31 = Student("31", "Jorge")
        val resultado = sistema.inscribirEstudiante(alumno31, curso)

        assertFalse("El curso no debería aceptar al estudiante 31", resultado)
    }

    @Test
    fun `un estudiante no puede inscribirse dos veces al mismo curso`() {
        val validador = RegistrationValidator()
        val sistema = CourseSystem(validador)
        val curso = Course("Base de Datos", "BD1", Teacher("Ana", "TI"))
        val alumno = Student("100", "Jorge Alberto")

        // Primera inscripción
        sistema.inscribirEstudiante(alumno, curso)

        // Segunda inscripción
        val resultadoSegunda = sistema.inscribirEstudiante(alumno, curso)

        assertFalse("No se debe permitir duplicar la inscripción", resultadoSegunda)
    }

    @Test
    fun `mostrar reportes de inscritos en consola`() {
        val validador = RegistrationValidator()
        val sistema = CourseSystem(validador)

        val cursoAndroid = Course("Android", "AND1", Teacher("Profe 1", "Móviles"))
        val alumno1 = Student("1", "Jorge")
        val alumno2 = Student("2", "Luis")

        sistema.inscribirEstudiante(alumno1, cursoAndroid)
        sistema.inscribirEstudiante(alumno2, cursoAndroid)

        val inscritos = sistema.obtenerEstudiantesPorCurso(cursoAndroid)

        println("--- Estudiantes en ${cursoAndroid.nombre} ---")
        inscritos.forEach { println("Nombre: ${it.nombre} (ID: ${it.id})") }

        assertEquals(2, inscritos.size)
    }
}