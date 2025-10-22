package com.mycompany.sistemagestioninventarios;
import Funcionalidades.*;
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
        
    }
    // Samu
    public static void agregarInventario(){
        
    }
    public static void disminuirInventario(){
        
    }
    public static void actualizarInventario(){
        
    }
    // Samu
    public static void agregarProducto(){
        
    }
    public static void actualizarProducto(){
        
    }
    public static void disminuirProducto(){
        
    }
    public static void eliminarProducto(){
        
    }
    public static void eliminarInventario(){
        
    }
    public static void salirMenu(){
        System.out.println("Chau");
    }
}
