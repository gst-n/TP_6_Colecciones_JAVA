/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajo.practico.pkg6.profesor_curso;

/**
 *
 * @author gast-n
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Universidad {
    private String nombre;
    private List<Profesor> profesores;
    private List<Curso> cursos;

    public Universidad(String nombre) {
        this.nombre = nombre;
        this.profesores = new ArrayList<>();
        this.cursos = new ArrayList<>();
    }

    // ------------------- Métodos de Administración -------------------

    /** Agrega un profesor a la lista si su ID no existe. */
    public void agregarProfesor(Profesor p) {
        if (p != null && buscarProfesorPorId(p.getId()) == null) {
            profesores.add(p);
            System.out.println(" Profesor " + p.getNombre() + " agregado.");
        } else {
            System.out.println(" Profesor no agregado. ID duplicado o nulo.");
        }
    }

    /** Agrega un curso a la lista si su código no existe. */
    public void agregarCurso(Curso c) {
        if (c != null && buscarCursoPorCodigo(c.getCodigo()) == null) {
            cursos.add(c);
            System.out.println("Curso " + c.getNombre() + " agregado.");
        } else {
            System.out.println("Curso no agregado. Código duplicado o nulo.");
        }
    }

    /** Asigna un profesor a un curso usando sus identificadores. */
    public void asignarProfesorACurso(String codigoCurso, String idProfesor) {
        Curso curso = buscarCursoPorCodigo(codigoCurso);
        Profesor profesor = buscarProfesorPorId(idProfesor);

        if (curso == null) {
            System.out.println("Curso con código " + codigoCurso + " no encontrado.");
            return;
        }

        if (profesor == null) {
            System.out.println(" Profesor con ID " + idProfesor + " no encontrado.");
            return;
        }

        // Usa setProfesor del curso, que maneja toda la lógica de sincronización.
        curso.setProfesor(profesor);
        System.out.println("🔄 Profesor " + profesor.getNombre() + " asignado al curso " + curso.getNombre() + ".");
    }

    /** Busca un profesor por su ID. */
    public Profesor buscarProfesorPorId(String id) {
        for (Profesor p : profesores) {
            if (Objects.equals(p.getId(), id)) {
                return p;
            }
        }
        return null;
    }

    /** Busca un curso por su código. */
    public Curso buscarCursoPorCodigo(String codigo) {
        for (Curso c : cursos) {
            if (Objects.equals(c.getCodigo(), codigo)) {
                return c;
            }
        }
        return null;
    }

    /** Lista todos los profesores registrados. */
    public void listarProfesores() {
        System.out.println("\n Lista de Profesores (" + profesores.size() + ") ");
        if (profesores.isEmpty()) {
            System.out.println("No hay profesores registrados.");
            return;
        }
        for (Profesor p : profesores) {
            System.out.println("-> [" + p.getId() + "] " + p.getNombre() + " (" + p.getEspecialidad() + ")");
        }
    }

    /** Lista todos los cursos registrados. */
    public void listarCursos() {
        System.out.println("\nListado de Cursos (" + cursos.size() + ")");
        if (cursos.isEmpty()) {
            System.out.println("No hay cursos registrados.");
            return;
        }
        for (Curso c : cursos) {
            String prof = c.getProfesor() != null ? c.getProfesor().getNombre() : "SIN ASIGNAR";
            System.out.println("-> [" + c.getCodigo() + "] " + c.getNombre() + " - Profesor: " + prof);
        }
    }

    /**
     * Elimina un curso por su código y rompe la relación con su profesor.
     */
    public boolean eliminarCurso(String codigo) {
        Curso curso = buscarCursoPorCodigo(codigo);
        if (curso != null) {
            // 1. Romper la relación con el profesor (si existe)
            if (curso.getProfesor() != null) {
                // setProfesor(null) se encarga de quitar el curso de la lista del profesor
                curso.setProfesor(null); 
            }
            // 2. Eliminar el curso de la lista de la universidad
            cursos.remove(curso);
            System.out.println("Curso " + curso.getNombre() + " eliminado exitosamente.");
            return true;
        }
        System.out.println(" Curso con código " + codigo + " no encontrado para eliminar.");
        return false;
    }

    /**
     * Elimina un profesor por su ID. Antes de remover, deja en null los cursos que dictaba.
     */
    public boolean eliminarProfesor(String id) {
        Profesor profesor = buscarProfesorPorId(id);
        if (profesor != null) {
            // 1. Antes de remover, dejar null los cursos que dictaba.
            // Se debe iterar sobre una copia de la lista ya que la modificación 
            // de las relaciones (curso.setProfesor(null)) modifica la lista original.
            List<Curso> cursosDictados = new ArrayList<>(profesor.getCursos());
            for (Curso c : cursosDictados) {
                // setProfesor(null) se encarga de quitar el curso de la lista del profesor
                // (rompiendo el ciclo de llamadas) y desasignarlo.
                c.setProfesor(null); 
            }
            
            // 2. Eliminar el profesor de la lista de la universidad
            profesores.remove(profesor);
            System.out.println("️ Profesor " + profesor.getNombre() + " eliminado exitosamente.");
            return true;
        }
        System.out.println(" Profesor con ID " + id + " no encontrado para eliminar.");
        return false;
    }
    
    public void reporteUni(){
        System.out.println("\nREPORTE: Cantidad de Cursos por Profesor");
    
    if (profesores.isEmpty()) {
        System.out.println("No hay profesores registrados para generar el reporte.");
        return;
    }
    
    // Iterar sobre la lista de profesores de la Universidad
    for (Profesor profesor : profesores) {
        // Acceder a la lista de cursos del profesor y obtener su tamaño
        int cantidadCursos = profesor.getCursos().size();
        
        // Imprimir el resultado para cada profesor
        System.out.printf("  -> %s (ID: %s): %d curso(s) \n", 
                          profesor.getNombre(), 
                          profesor.getId(), 
                          cantidadCursos);
    }
    System.out.println("**************************************************");
    }
}