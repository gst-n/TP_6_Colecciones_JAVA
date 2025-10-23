/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajo.practico.pkg6.colecciones;

import trabajo.practico.pkg6.profesor_curso.Curso;
import trabajo.practico.pkg6.profesor_curso.Profesor;
import trabajo.practico.pkg6.profesor_curso.Universidad;

/**
 *
 * @author gast-n
 */
public class principal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
//        Producto p1 = new Producto("001", "Arroz", 50,1320.0, CategoriaProducto.ALIMENTOS);
//        Producto p2 = new Producto("002", "Trapo de piso", 100, 220.0, CategoriaProducto.HOGAR);
//        Producto p3 = new Producto("003", "Campera", 20,2420.0, CategoriaProducto.ROPA);
//        Producto p4 = new Producto("004", "Carpa", 203,6220.0, CategoriaProducto.HOGAR);
//        Producto p5 = new Producto("005", "Pepsi", 205,7220.0, CategoriaProducto.ALIMENTOS);
//        
//        Inventario inventario = new Inventario();
//        
//
//        System.out.println("---------- 1. Ingreso productos-----------");
//        inventario.agregarProductos(p3);
//        inventario.agregarProductos(p2);
//        inventario.agregarProductos(p1);
//        inventario.agregarProductos(p4);
//        inventario.agregarProductos(p5);
//        
//        System.out.println("--------2. Listado de productos agregados-------------");
//        inventario.listarProductos();
//        
//        System.out.println("--------3. Buscar producto por ID -------------");
//        inventario.obtenerProductoPorId("005");
//
//        System.out.println("--------4. Filtrar productos por categoria.");
//        inventario.filtrarCategoria(CategoriaProducto.HOGAR);
//        
//        System.out.println("---------5. Eliminar producto------------");
////        inventario.eliminarProducto("001");
////        inventario.eliminarProducto("003");
//        System.out.println("---------5. Listado con producto eliminado------------");
//        inventario.listarProductos();
//        inventario.obtenerTotalProductos();
//        
//        System.out.println("--------6. Actualizar stock ---------------");
//        inventario.actualizarStock("002", 50);
//        inventario.listarProductos();
//        
//        
//        System.out.println("---------7. Total Stock");
//        inventario.obtenerTotalStock();
//        
//        System.out.println("---------8. Producto con mas Stock------------");
//        System.out.println(inventario.obtenerProductoConMayorStock());
//        System.out.println("---------9 Productos filtrados por precio------------");
//        inventario.filtrarProductosPorPrecio(1000.0, 3000.0);
//        
//        
//        System.out.println("---------DESCRIPCION CATEGORIAS------------");
//
//        String descAlimentos = CategoriaProducto.ALIMENTOS.getDescripcion();
//        System.out.println("Descripción de ALIMENTOS: " + descAlimentos);
//        String descRopa = CategoriaProducto.ROPA.getDescripcion();
//        System.out.println("Descripción de ROPA: " + descAlimentos);
//        String descHogar = CategoriaProducto.HOGAR.getDescripcion();
//        System.out.println("Descripción de HOGAR: " + descAlimentos);
//        String descElectronica = CategoriaProducto.ELECTRONICA.getDescripcion();
//        System.out.println("Descripción de ELECTRONICA: " + descAlimentos);
        
//        System.out.println("---------FIN DESCRIPCION CATEGORIAS y TAREA 1------------");
    
        System.out.println("---------INICIO RELACION CURSO-PROFESOR-UNIVERSIDAD-----");
        
        System.out.println("----1. creacion profesores y cursos---");
        Profesor profe1 = new Profesor("01", "Jorge", "Matematica");
        Profesor profe2 = new Profesor("02", "Marisa", "Biologia");
        Profesor profe3 = new Profesor("03", "Laura", "Ingles");

        Curso curso1 = new Curso("AB1", "Primero 3ra");
        Curso curso2 = new Curso("AB2", "Segundo 4ta");
        Curso curso3 = new Curso("AB3", "Tercero 1ra");
        Curso curso4 = new Curso("AB4", "Cuarto 3ra");
        Curso curso5 = new Curso("AB5", "Quinto 5ta");
        
        Universidad universidad = new Universidad("UTN");
        System.out.println("----2. Agregamos profesores y cursos a universidad---");
        universidad.agregarProfesor(profe1);
        universidad.agregarProfesor(profe2);
        universidad.agregarProfesor(profe3);
        universidad.agregarCurso(curso1);
        universidad.agregarCurso(curso2);
        universidad.agregarCurso(curso3);
        universidad.agregarCurso(curso4);
        universidad.agregarCurso(curso5);
        System.out.println("----3. Agregamos profesores a cursos con metodo especial---");
        universidad.asignarProfesorACurso("AB3", "03");
        universidad.asignarProfesorACurso("AB1", "01");
        
        System.out.println("---4. Listar cursos con su profesor y profesores con sus cursos.---");
        universidad.listarCursos();
        System.out.println("---5. Cambiar el profesor de un curso y verificar que ambos lados quedan sincronizados.---");
        universidad.asignarProfesorACurso("AB2", "03");
        universidad.asignarProfesorACurso("AB5", "02");
        universidad.asignarProfesorACurso("AB4", "02");
        universidad.listarCursos();
        System.out.println("---6. Remover un curso y confirmar que ya no aparece en la lista del profesor---");
        universidad.eliminarCurso("AB4");
        universidad.listarCursos();
        System.out.println("---7. Remover un profesor y dejar profesor = null ---");
        universidad.eliminarProfesor("03");
        universidad.listarProfesores();      
        System.out.println("---8. Mostrar un reporte: cantidad de cursos por profesor---");
        universidad.reporteUni();
       
    
    
    }
}
