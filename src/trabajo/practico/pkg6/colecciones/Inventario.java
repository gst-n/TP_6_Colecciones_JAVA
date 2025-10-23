/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajo.practico.pkg6.colecciones;

import java.util.ArrayList;
import trabajo.practico.pkg6.colecciones.Producto;

/**
 *
 * @author gast-n
 */
public class Inventario {
    ArrayList<Producto> productos;
    
    
    public Inventario() {
        this.productos = new ArrayList<>();
    }
        
    
    public void agregarProductos(Producto producto){
        productos.add(producto);
    }
    public void listarProductos(){
        System.out.println(productos.toString());
    }
    
    
    public ArrayList<Producto> eliminarProducto(String id){
        for (Producto producto : productos) {
            if(producto.getId().equals(id)){
                productos.remove(producto);
                break;
            }
        }
        return productos;
    }
    
    
    public void actualizarStock(String id, int nuevaCantidad){
        Producto productoActualizado = obtenerProductoPorId(id);
        productoActualizado.setCantidad(nuevaCantidad);
        //productos.set(productos.indexOf(productoActualizado), productoActualizado);
        System.out.println(productoActualizado);
    }
    
    
    public void filtrarCategoria(CategoriaProducto categoria){
        ArrayList lista = new ArrayList();
        for (Producto producto : productos) {
            if(producto.getCategoria() == categoria){
                lista.add(producto);
            }
        }
        System.out.println(lista);
        
        
    }
    
    
    public int obtenerTotalStock(){       
        int totalStock=0;
        for (Producto product1 : productos) {

            totalStock += product1.getCantidad();
        }
        return totalStock;
       
    }
    
    public void obtenerTotalProductos(){
        int contador=0;
        for (Producto producto : productos) {
            contador++;
        }
        System.out.println(contador);
    }
    
    
        public Producto obtenerProductoPorId(String id){
        Producto prodEncontrado = null;
            for (Producto producto : productos) {
                if(producto.getId().equalsIgnoreCase(id)){
                    prodEncontrado = producto;
                }
            }
            System.out.println("El producto encontrado es: "+prodEncontrado);
            return prodEncontrado;
    }
    
    public Producto obtenerProductoConMayorStock() {
    Producto prodStock = null;
    
    for (Producto producto : productos) {

        if (prodStock == null || producto.getCantidad() > prodStock.getCantidad()) {
            prodStock = producto; 
        }
    }
    
    return prodStock;
    }
    
    public ArrayList<Producto> filtrarProductosPorPrecio(double min, double max){
        ArrayList productosFiltrados = new ArrayList();
        for (Producto producto : productos) {
            if(min < producto.getPrecio() && producto.getPrecio() < max)
                productosFiltrados.add(producto);
        
        }
        System.out.println(productosFiltrados);
        return productosFiltrados;
    }
    
 
}


