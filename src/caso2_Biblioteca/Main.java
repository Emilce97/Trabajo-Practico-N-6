/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caso2_Biblioteca;

/**
 *
 * @author Emilce
 */
public class Main {
    public static void main(String[] args) {

        // 1. Crear biblioteca
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central");

        // 2. Crear tres autores
        Autor a1 = new Autor("A001", "Jorge Luis Borges", "Argentina");
        Autor a2 = new Autor("A002", "Gabriel García Márquez", "Colombia");
        Autor a3 = new Autor("A003", "Julio Verne", "Francia");

        // 3. Agregar 5 libros
        biblioteca.agregarLibro("ISBN001", "El Aleph", 1949, a1);
        biblioteca.agregarLibro("ISBN002", "Ficciones", 1944, a1);
        biblioteca.agregarLibro("ISBN003", "Cien Años de Soledad", 1967, a2);
        biblioteca.agregarLibro("ISBN004", "El Principito", 1943, a3);
        biblioteca.agregarLibro("ISBN005", "Viaje al Centro de la Tierra", 1864, a3);

        // 4. Listar libros
        System.out.println("📚 LISTADO COMPLETO:");
        biblioteca.listarLibros();

        // 5. Buscar libro por ISBN
        System.out.println("🔍 BUSCANDO ISBN003:");
        Libro encontrado = biblioteca.buscarLibroPorIsbn("ISBN003");
        if (encontrado != null) encontrado.mostrarInfo();

        // 6. Filtrar por año
        biblioteca.filtrarLibrosPorAnio(1944);

        // 7. Eliminar un libro
        biblioteca.eliminarLibro("ISBN004");

        // 8. Cantidad total
        System.out.println("\nTotal de libros: " + biblioteca.obtenerCantidadLibros());

        // 9. Listar autores
        biblioteca.mostrarAutoresDisponibles();
    }
}