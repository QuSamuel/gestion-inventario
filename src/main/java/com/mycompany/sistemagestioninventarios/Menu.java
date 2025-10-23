package com.mycompany.sistemagestioninventarios;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Menu {
    static List<Producto> inventario = new ArrayList<>();
    public static void llamarMenu(){
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
        System.out.println("=== MENU PRINCIPAL ===");
        System.out.println("1. Listar Productos"); // cofran
        System.out.println("2. Agregar Inventario"); // samu
        System.out.println("3. Disminuir Inventario"); // santi
        System.out.println("4. Actualizar inventario"); // santi
        System.out.println("5. Agregar Producto"); // samu
        System.out.println("6. Actualizar Productos"); // santi
        System.out.println("7. Disminuir producto"); // santi
        System.out.println("8. Eliminar Producto"); // cofran
        System.out.println("9. Eliminar inventario"); // cofran
        System.out.println("10. Salir");
        System.out.print("Seleccione una opcion: ");
        opcion = sc.nextInt();

        switch (opcion){
        case 1: listarInventario(); break;
        case 2: agregarInventario(); break;
        case 3: disminuirInventario(); break;
        case 4: actualizarInventario(); break;
        case 5: agregarProducto(); break;
        case 6: actualizarProducto(); break;
        case 7: disminuirProducto(); break;
        case 8: eliminarProducto(); break;
        case 9: eliminarInventario(); break;
        case 10: salirMenu(); break;
        default: System.out.println("Opcion invalida. Intente otra");
        }
    } while (opcion != 10);
    }
    
    public static void listarInventario(){
        if(inventario.isEmpty()){
        System.out.println("No hay productos en el inventario.");
        }
        else{
            System.out.println("=== LISTA DE PRODUCTOS ===");
            for(Producto p : inventario ){
            System.out.println("ID: " + p.getId() + " | Nombre: " + p.getNombre() + " | Cantidad: " + p.getCantidad());
            }
        }
    }
    public static void agregarInventario(){
        
    }
    public static void disminuirInventario(){
        
    }
    public static void actualizarInventario(){
        
    }
    public static void agregarProducto(){
        
    }
    public static void actualizarProducto(){
        
    }
    public static void disminuirProducto(){
        
    }
    public static void eliminarProducto(){
        Scanner sc = new Scanner(System.in);
        int id =sc.nextInt();
        boolean eliminar= false;
        for (int i = 0; i < inventario.size(); i++) {
            if (inventario.get(i).getId() == id) {
                inventario.remove(i);
                eliminar = true;
                System.out.println("Producto eliminado correctamente.");
                break;
            }
        }
        if (!eliminar) {
            System.out.println("No se encontró un producto con ese ID.");
        }      
    }
    public static void eliminarInventario(){
         Scanner sc = new Scanner(System.in);
        int idinventario =sc.nextInt();
        boolean eliminar= false;
        for (int i = 0; i < inventario.size(); i++) {
            if (inventario.get(i).getId() == idinventario) {
                inventario.remove(i);
                eliminar = true;
                System.out.println("inventario eliminado correctamente.");
                break;
            }
        }
        if (!eliminar) {
            System.out.println("No se encontró un inventario con ese ID de inventario ingresado.");
        } 
        
        
        
    }
    public static void salirMenu(){
        System.out.println("Chau");
    }


static class Producto {
        private int id;
        private String nombre;
        private int cantidad;

        public Producto(int id, String nombre, int cantidad) {
            this.id = id;
            this.nombre = nombre;
            this.cantidad = cantidad;
        }

        public int getId() {
            return id;
        }

        public String getNombre() {
            return nombre;
        }

        public int getCantidad() {
            return cantidad;
        }
    }

}