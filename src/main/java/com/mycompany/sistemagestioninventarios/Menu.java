package com.mycompany.sistemagestioninventarios;
import Funcionalidades.*;
import java.util.HashSet;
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
        crearProducto();
    }
    
    public static void crearProducto(){
        Inventario listadoGeneral = new Inventario();
        Scanner sc = new Scanner(System.in);
        Unidades[] unidades = Unidades.values();
//        Producto prod = new Producto();
        
        System.out.println("Creando producto");
        System.out.println("Ingrese ID del producto:");
//        prod.setIdProducto(sc.nextLine());
        String idProducto = sc.nextLine();
        System.out.println("Ingrese nombre del producto: ");
//        prod.setNombreProducto(sc.nextLine());
        String nombreProducto = sc.nextLine();
        System.out.println("Ingrese cantidad del producto:");
//        prod.setCantidadProducto(sc.nextLine());
        String cantidadProducto = sc.nextLine();
        System.out.println("Ingrese la medida que utiliza el producto");
        for (int i = 0; i < unidades.length; i++){
            System.out.println(i+1 + " - " + unidades[i]);
        }
        int eleccionMedida = -1;
        while (eleccionMedida < 1 || eleccionMedida > unidades.length){
            System.out.println("Ingrese una de las opciones para proceder");
            try {
                eleccionMedida = Integer.parseInt(sc.nextLine());
            } catch(NumberFormatException e){
                System.out.println("Opcion fuera de rango. Pruebe nuevamente.");
            }
        }
//        prod.setUnidadDeMedida(unidades[eleccionMedida-1]);
        Unidades selUnidad = unidades[eleccionMedida-1];
        System.out.println("Producto creado");
        Producto prod = new Producto(idProducto, nombreProducto, cantidadProducto, selUnidad);
        listadoGeneral.setListadoProductos(prod);
        
        prod.imprimirTodo();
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
