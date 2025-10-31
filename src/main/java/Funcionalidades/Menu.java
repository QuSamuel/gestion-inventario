package Funcionalidades;
import Funcionalidades.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;

public class Menu {
    private static Inventario inventarioGlobal = new Inventario();
    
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
        case 1: listarProducto(); break;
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
    
    ///Cofran
    public static void listarProducto(){
        System.out.println("=== LISTA DE PRODUCTOS ===");
    // Si el inventario está vacío
    if (inventarioGlobal.getListadoProductos().isEmpty()) {
        System.out.println("No hay productos registrados en el inventario.");
        return;
    }
    // Encabezado de la tabla
    System.out.printf("%-10s %-20s %-10s %-15s %-15s%n", 
                      "ID", "Nombre", "Cantidad", "Unidad", "Categoria");
    System.out.println("---------------------------------------------------------------");
    // Mostrar cada producto
    for (Producto prod : inventarioGlobal.getListadoProductos()) {
        System.out.printf("%-10s %-20s %-10s %-15s %-15s%n",
                          prod.getIdProducto(),
                          prod.getNombreProducto(),
                          prod.getCantidadProducto(),
                          prod.getUnidadDeMedida(),
                          prod.getCatProducto());
    }
    System.out.println("---------------------------------------------------------------");
    }
    
    // Samu
    public static void agregarInventario(){
        crearInventario();
    }
    
    public static void crearInventario(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el nombre para el nuevo inventario");
        String nombreInventario = sc.nextLine().trim();
        
        inventarioGlobal.crearInventario(nombreInventario);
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
        Scanner sc = new Scanner(System.in);
        Unidades[] unidades = Unidades.values();
        
        System.out.println("Creando producto");
        System.out.println("Ingrese ID del producto:");
        String idProducto = sc.nextLine();
        System.out.println("Ingrese nombre del producto: ");
        String nombreProducto = sc.nextLine();
        System.out.println("Ingrese cantidad del producto:");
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
        Unidades selUnidad = unidades[eleccionMedida-1];
        System.out.println("Producto creado");
        Producto prod = new Producto(idProducto, nombreProducto, cantidadProducto, selUnidad);
        inventarioGlobal.setListadoProductos(prod);
        
    }
    
    public static void actualizarProducto(){
        
    }
    public static void disminuirProducto(){
        
    }
    
    public static void eliminarProducto(){
    Scanner sc = new Scanner(System.in);
    System.out.println("=== ELIMINAR PRODUCTO ===");
    // Si el inventario está vacío
    if (inventarioGlobal.getListadoProductos().isEmpty()) {
        System.out.println("No hay productos para eliminar.");
        return;
    }
    // Mostrar todos los productos antes de eliminar
    listarProducto();
    System.out.print("Ingrese el ID del producto que desea eliminar: ");
    String idEliminar = sc.nextLine().trim();
    boolean encontrado = false;
    List<Producto> productos = inventarioGlobal.getListadoProductos();
    // Buscar producto por ID
    for (int i = 0; i < productos.size(); i++) {
        Producto prod = productos.get(i);
        if (prod.getIdProducto().equalsIgnoreCase(idEliminar)) {
            System.out.println("Se encontro el producto:");
            System.out.printf("→ %s (%s %s %s)%n",
                    prod.getNombreProducto(),
                    prod.getCantidadProducto(),
                    prod.getUnidadDeMedida(),
                    prod.getCatProducto());

            System.out.print("¿Seguro que desea eliminarlo? (S/N): ");
            String confirm = sc.nextLine().trim();

            if (confirm.equalsIgnoreCase("S")) {
                productos.remove(i);
                System.out.println("Producto eliminado correctamente.");
            } else {
                System.out.println("Operacion cancelada.");
            }
            encontrado = true;
            break;
        }
    }
    if (!encontrado) {
        System.out.println("No se encontro ningun producto con ese ID.");
    }
    }
    
    public static void eliminarInventario(){
         Scanner sc = new Scanner(System.in);

    System.out.println("=== ELIMINAR INVENTARIO ===");
    // Si no hay categorías
    if (inventarioGlobal.getCategorias().isEmpty()) {
        System.out.println("No existen inventarios para eliminar.");
        return;
    }
    // Mostrar todas las categorías existentes
    System.out.println("Inventarios disponibles:");
    for (String nombreInv : inventarioGlobal.getCategorias().keySet()) {
        System.out.println(" - " + nombreInv);
    }
    System.out.print("Ingrese el nombre del inventario que desea eliminar: ");
    String nombreEliminar = sc.nextLine().trim().toUpperCase();
    // Verificar si existe
    if (!inventarioGlobal.getCategorias().containsKey(nombreEliminar)) {
        System.out.println("No se encontro ningun inventario con ese nombre.");
        return;
    }
    // Confirmar eliminación
    System.out.print("¿Esta seguro que desea eliminar '" + nombreEliminar + "'? (S/N): ");
    String confirm = sc.nextLine().trim();

    if (confirm.equalsIgnoreCase("S")) {
        inventarioGlobal.getCategorias().remove(nombreEliminar);
        System.out.println("Inventario '" + nombreEliminar + "' eliminado correctamente.");
    } else {
        System.out.println("Operacion cancelada.");
    }
    }
    
    public static void salirMenu(){
        System.out.println("Chau");
    }
}
