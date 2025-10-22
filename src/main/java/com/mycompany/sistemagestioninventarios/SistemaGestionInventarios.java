package com.mycompany.sistemagestioninventarios;
import Funcionalidades.*;
public class SistemaGestionInventarios {

    public static void main(String[] args) {
//        Menu.llamarMenu();
        Inventario listadoProductos = new Inventario();
        Producto producto = new Producto("1", "Codo 1/2", "3", Unidades.UNIDADES);
        Producto producto2 = new Producto("2", "Soga", "90", Unidades.METROS);
        Producto producto3 = new Producto("3", "Pan baguette", "300", Unidades.KILOGRAMOS);
        listadoProductos.agregarProducto(producto);
        listadoProductos.agregarProducto(producto2);
        listadoProductos.agregarProducto(producto3);
        
        producto.imprimirTodo();
        producto2.imprimirTodo();
        producto3.imprimirTodo();
        
        listadoProductos.mostrarProductos();
    }
}
