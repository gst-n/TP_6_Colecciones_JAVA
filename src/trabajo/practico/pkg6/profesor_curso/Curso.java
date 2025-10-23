/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajo.practico.pkg6.profesor_curso;

/**
 *
 * @author gast-n
 */
import java.util.Objects;

public class Curso {
    private String codigo; // Usamos 'codigo' para identificar el curso, más apropiado que 'curso'.
    private String nombre;
    private Profesor profesor; // Exactamente un Profesor responsable

    public Curso(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.profesor = null; // Inicialmente sin profesor
    }

    // Getters
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public Profesor getProfesor() { return profesor; }

    // ------------------- Métodos -------------------

    /**
     * Asigna/cambia el profesor sincronizando ambos lados:
     * - Si tenía profesor previo, se quita de su lista.
     * - Agrega el curso a la lista del nuevo profesor (si no es null).
     * @param nuevoProfesor El profesor a asignar (puede ser null para desasignar).
     */
    public void setProfesor(Profesor nuevoProfesor) {
        // 1. Quitar la relación del profesor previo (si existe y no es el mismo que el nuevo)
        if (this.profesor != null && !Objects.equals(this.profesor, nuevoProfesor)) {
            // Se usa this.profesor.getCursos().remove(this) para evitar un ciclo de llamadas
            // con profesor.eliminarCurso(this).
            this.profesor.getCursos().remove(this); 
        }

        // 2. Establecer el nuevo profesor
        this.profesor = nuevoProfesor;

        // 3. Agregar la relación al nuevo profesor (si existe y el curso no está ya en su lista)
        if (this.profesor != null && !this.profesor.getCursos().contains(this)) {
            // Se usa this.profesor.getCursos().add(this) para evitar un ciclo de llamadas
            // con profesor.agregarCurso(this).
            this.profesor.getCursos().add(this);
        }
    }

    /** Muestra código, nombre y nombre del profesor (si tiene). */
    public void mostrarInfo() {
        String nombreProfesor = (profesor != null) ? profesor.getNombre() : "Sin asignar";
        System.out.println("--- Información del Curso ---");
        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Profesor: " + nombreProfesor);
        System.out.println("-----------------------------");
    }
    
    // Para la correcta manipulación en colecciones como List.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Curso curso = (Curso) o;
        return Objects.equals(codigo, curso.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }
}