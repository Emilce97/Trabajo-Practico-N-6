/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caso3_Universidad;

/**
 *
 * @author Emilce
 */
public class MainUniversidad {
    public static void main(String[] args) {

        Universidad uni = new Universidad("UTN");

        // ========= Crear Profesores =========
        Profesor p1 = new Profesor("P01", "Juan Torres", "Matemática");
        Profesor p2 = new Profesor("P02", "Ana Pérez", "Programación");
        Profesor p3 = new Profesor("P03", "Luis Gómez", "Física");

        uni.agregarProfesor(p1);
        uni.agregarProfesor(p2);
        uni.agregarProfesor(p3);

        // ========= Crear Cursos =========
        Curso c1 = new Curso("C101", "Álgebra");
        Curso c2 = new Curso("C102", "Análisis Matemático");
        Curso c3 = new Curso("C201", "Java");
        Curso c4 = new Curso("C202", "Base de Datos");
        Curso c5 = new Curso("C301", "Mecánica Clásica");

        uni.agregarCurso(c1);
        uni.agregarCurso(c2);
        uni.agregarCurso(c3);
        uni.agregarCurso(c4);
        uni.agregarCurso(c5);

        // ========= Asignar Profesores =========
        uni.asignarProfesorACurso("C101", "P01");
        uni.asignarProfesorACurso("C102", "P01");
        uni.asignarProfesorACurso("C201", "P02");
        uni.asignarProfesorACurso("C202", "P02");
        uni.asignarProfesorACurso("C301", "P03");

        uni.listarProfesores();
        uni.listarCursos();

        // ========= Cambiar profesor =========
        System.out.println("\n=== CAMBIO DE PROFESOR ===");
        uni.asignarProfesorACurso("C301", "P01");

        uni.listarProfesores();
        uni.listarCursos();

        // ========= Eliminar un curso =========
        System.out.println("\n=== ELIMINANDO CURSO C101 ===");
        uni.eliminarCurso("C101");
        uni.listarProfesores();
        uni.listarCursos();

        // ========= Eliminar un profesor =========
        System.out.println("\n=== ELIMINANDO PROFESOR P02 ===");
        uni.eliminarProfesor("P02");

        uni.listarProfesores();
        uni.listarCursos();

        // ========= Reporte final =========
        System.out.println("\n=== REPORTE: Cantidad de cursos por profesor ===");
        for (Profesor p : uni.profesores) {
            System.out.println(p.getNombre() + ": " + p.getCursos().size() + " cursos");
        }
    }
}