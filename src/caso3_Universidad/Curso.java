/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caso3_Universidad;

/**
 *
 * @author Emilce
 */
public class Curso {
    private final String codigo;
    private final String nombre;
    private Profesor profesor;

    public Curso(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public Profesor getProfesor() { return profesor; }

    // ============================
    // SET PROFESOR (Bidireccional)
    // ============================
    public void setProfesor(Profesor p) {

        // Si ya tenía profesor, se borra correctamente
        if (this.profesor != null && this.profesor != p) {
            this.profesor.getCursos().remove(this);
        }

        this.profesor = p;

        // Asignar este curso al nuevo profesor
        if (p != null && !p.getCursos().contains(this)) {
            p.getCursos().add(this);
        }
    }

    public void mostrarInfo() {
        System.out.println("Curso: " + codigo + " | " + nombre +
                " | Profesor: " + (profesor != null ? profesor.getNombre() : "Sin asignar"));
    }
}