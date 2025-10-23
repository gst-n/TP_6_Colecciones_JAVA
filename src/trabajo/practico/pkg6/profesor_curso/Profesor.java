    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajo.practico.pkg6.profesor_curso;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Profesor {
    private String id;
    private String nombre;
    private String especialidad;
    private List<Curso> cursos; // List of Courses taught

    public Profesor(String id, String nombre, String especialidad) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.cursos = new ArrayList<>();
    }

    // Getters
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEspecialidad() { return especialidad; }
    public List<Curso> getCursos() { return cursos; }

    // ------------------- Métodos -------------------

    /**
     * Agrega el curso a su lista si no está y sincroniza el lado del curso.
     * @param c El curso a agregar.
     */
    public void agregarCurso(Curso c) {
        if (c != null && !this.cursos.contains(c)) {
            this.cursos.add(c);
            // Sincronizar el lado del Curso: 
            // Esto llamará a setProfesor del Curso, que gestiona su lado de la relación.
            c.setProfesor(this);
        }
    }

    /**
     * Quita el curso de la lista y sincroniza el lado del curso (dejar profesor en null si corresponde).
     * @param c El curso a eliminar.
     */
    public void eliminarCurso(Curso c) {
        if (c != null && this.cursos.remove(c)) {
            // Sincronizar el lado del Curso: Si el profesor actual es este, lo remueve.
            if (Objects.equals(c.getProfesor(), this)) {
                c.setProfesor(null); // Esto rompe el ciclo de llamadas
            }
        }
    }

    /** Muestra la lista de cursos que dicta. */
    public void listarCursos() {
        System.out.println("Cursos dictados por " + nombre + ":");
        if (cursos.isEmpty()) {
            System.out.println("  - Actualmente no dicta cursos.");
            return;
        }
        for (Curso curso : cursos) {
            System.out.println("  - [" + curso.getCodigo() + "] " + curso.getNombre());
        }
    }

    /** Muestra la información básica del profesor. */
    public void mostrarInfo() {
        System.out.println("--- Información del Profesor ---");
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Cursos a cargo: " + cursos.size());
        System.out.println("-------------------------------");
    }

    // Para la correcta manipulación en colecciones como List.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Profesor profesor = (Profesor) o;
        return Objects.equals(id, profesor.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
