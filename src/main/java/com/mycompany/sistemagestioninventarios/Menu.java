package com.mycompany.sistemagestioninventarios;
import java.util.Scanner;

public class Menu {
    public static void llamarMenu(){
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
        System.out.println("=== MENU PRINCIPAL ===");
        System.out.println("1. Listar Productos"); // cofran
        System.out.println("2. Agregar Inventario"); // samu
        System.out.println("3. Disminuir Inventario"); // santi
        System.out.println("4. Actualizar inventario"); // santi
        System.out.println("5. Agregar Productos"); // samu
        System.out.println("6. Actualizar Productos"); // santi
        System.out.println("7. Disminuir productos"); // santi
        System.out.println("8. Eliminar Producto"); // cofran
        System.out.println("9. Eliminar inventario"); // cofran
        System.out.println("9. Salir");
        System.out.print("Seleccione una opcion: ");
        opcion = sc.nextInt();

        switch (opcion){
        case 1: verInventario(); break;
        case 2: agregarInventario(); break;
        case 3: disminuirInventario(); break;
        case 4: verProductos(); break;
        case 5: agregarProducto(); break;
        case 6: eliminarProducto(); break;
        case 7: salirMenu(); break;
        default: System.out.println("Opcion invalida. Intente otra");
        }
    } while (opcion != 7);
    }
    
    public static void verInventario(){
        
    }
    public static void agregarInventario(){
        
    }
    public static void disminuirInventario(){
        
    }
    public static void verProductos(){
        
    }
    public static void agregarProducto(){
        
    }
    public static void eliminarProducto(){
        
    }
    public static void salirMenu(){
        System.out.println("Chau");
    }
}
