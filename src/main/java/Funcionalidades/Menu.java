package Funcionalidades;

import Funcionalidades.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;

public class Menu {

    private static Inventario inventarioGlobal = new Inventario();

    public static void llamarMenu() {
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

            switch (opcion) {
                case 1:
                    listarProducto();
                    break;
                case 2:
                    agregarInventario();
                    break;
                case 3:
                    disminuirInventario();
                    break;
                case 4:
                    actualizarInventario();
                    break;
                case 5:
                    agregarProducto();
                    break;
                case 6:
                    actualizarProducto();
                    break;
                case 7:
                    disminuirProducto();
                    break;
                case 8:
                    eliminarProducto();
                    break;
                case 9:
                    eliminarInventario();
                    break;
                case 10:
                    salirMenu();
                    break;
                default:
                    System.out.println("Opcion invalida. Intente otra");
            }
        } while (opcion != 10);
    }

    public static void listarProducto() {
        System.out.println("=== LISTA DE PRODUCTOS ===");
        if (inventarioGlobal.getListadoProductos().isEmpty()) {
            System.out.println("No hay productos registrados en el inventario.");
            return;
        }
        // Encabezado de la tabla
        System.out.printf("%-10s %-20s %-10s %-15s %-15s%n",
                "ID", "Nombre", "Cantidad", "Unidad", "Categoria");
        System.out.println("---------------------------------------------------------------");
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

    public static void agregarInventario() {
        crearInventario();
    }

    public static void crearInventario() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el nombre para el nuevo inventario");
        String nombreInventario = sc.nextLine().trim();

        inventarioGlobal.crearInventario(nombreInventario);
    }

    public static void disminuirInventario() {
        Scanner sc = new Scanner(System.in);
        System.out.println("===DISMINUIR INVENTARIO (DESCLASIFICAR / ELIMINAR CATEGORÍA)===");

        if (inventarioGlobal.getCategorias().isEmpty()) {
            System.out.println("No hay inventarios/categorías para gestionar.");
            return;
        }

        System.out.println("\nInventarios/Categorías disponibles:");
        for (String nombreInv : inventarioGlobal.getCategorias().keySet()) {
            System.out.println(" - " + nombreInv + " (" + inventarioGlobal.getCategorias().get(nombreInv).size() + " productos)");
        }

        System.out.println("\n¿Qué acción desea realizar?");
        System.out.println("1. Desclasificar un Producto (mover a 'sin categoria').");
        System.out.println("2. Eliminar una Categoría/Inventario (y desclasificar sus productos).");
        System.out.print("Opción: ");

        try {
            String opcionStr = sc.nextLine().trim();
            int opcion = Integer.parseInt(opcionStr);

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el ID del producto a DESCLASIFICAR: ");
                    String idDesclasificar = sc.nextLine().trim();
                    inventarioGlobal.desclasificarProducto(idDesclasificar);
                    break;
                case 2:
                    System.out.print("Ingrese el nombre de la CATEGORÍA (Inventario) a ELIMINAR: ");
                    String nombreEliminar = sc.nextLine().trim();
                    System.out.print("¿Está seguro de eliminar el inventario '" + nombreEliminar + "'? Los productos se DESCLASIFICARÁN (S/N): ");
                    String confirm = sc.nextLine().trim();

                    if (confirm.equalsIgnoreCase("S")) {
                        if (!inventarioGlobal.eliminarYDesclasificarInventario(nombreEliminar)) {
                            System.out.println("Error: La categoría '" + nombreEliminar + "' no se encontró.");
                        }
                    } else {
                        System.out.println("Operación cancelada.");
                    }
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida. Por favor, ingrese un número entero.");
        }
    }

    public static void actualizarInventario() {
        Scanner sc = new Scanner(System.in);
        System.out.println("===ACTUALIZAR INVENTARIO (CLASIFICAR PRODUCTO)===");

        if (inventarioGlobal.getListadoProductos().isEmpty()) {
            System.out.println("No hay productos para clasificar. Use la Opción 5 para agregar.");
            return;
        }

        if (inventarioGlobal.getCategorias().isEmpty()) {
            System.out.println("No hay categorías disponibles. Use la Opción 2 para crear un Inventario.");
            return;
        }

        System.out.println("\nCategorías disponibles:");
        for (String nombreInv : inventarioGlobal.getCategorias().keySet()) {
            System.out.println(" - " + nombreInv);
        }

        System.out.print("\nIngrese el ID del producto a CLASIFICAR: ");
        String idProducto = sc.nextLine().trim();

        Producto producto = inventarioGlobal.buscarProductoPorId(idProducto);

        if (producto != null) {
            System.out.println("Producto actual: **" + producto.getNombreProducto() + "** | Clasificación actual: " + producto.getCatProducto());

            System.out.print("Ingrese el nombre de la Categoría (Inventario) a asignar: ");
            String nombreCategoria = sc.nextLine().trim();

            inventarioGlobal.clasificarProducto(idProducto, nombreCategoria);

        } else {
            System.out.println("Producto con ID " + idProducto + " no encontrado.");
        }
    }

    public static void agregarProducto() {
        crearProducto();
    }

    public static void crearProducto() {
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
        for (int i = 0; i < unidades.length; i++) {
            System.out.println(i + 1 + " - " + unidades[i]);
        }
        int eleccionMedida = -1;
        while (eleccionMedida < 1 || eleccionMedida > unidades.length) {
            System.out.println("Ingrese una de las opciones para proceder");
            try {
                eleccionMedida = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opcion fuera de rango. Pruebe nuevamente.");
            }
        }
        Unidades selUnidad = unidades[eleccionMedida - 1];
        System.out.println("Producto creado");
        Producto prod = new Producto(idProducto, nombreProducto, cantidadProducto, selUnidad);
        inventarioGlobal.setListadoProductos(prod);

    }

    public static void actualizarProducto() {
        Scanner sc = new Scanner(System.in);
        System.out.println("ACTUALIZAR PRODUCTOS");

        System.out.print("Ingrese el ID del producto a modificar: ");
        String idABuscar = sc.nextLine();

        Producto producto = inventarioGlobal.buscarProductoPorId(idABuscar);

        if (producto != null) {
            System.out.println("\nProducto encontrado: **" + producto.getNombreProducto() + "**");
            System.out.println("Stock actual: " + producto.getCantidadProducto() + " " + producto.getUnidadDeMedida());
            System.out.println("\n¿Qué desea actualizar?");
            System.out.println("1. Nombre del Producto");
            System.out.println("2. Unidad de Medida");
            System.out.println("3. Cantidad/Stock Total (Reemplazar valor)");
            System.out.print("Seleccione una opción: ");

            try {
                int opcion = sc.nextInt();
                sc.nextLine();

                switch (opcion) {
                    case 1:
                        System.out.print("Ingrese el NUEVO nombre: ");
                        String nuevoNombre = sc.nextLine();
                        producto.setNombreProducto(nuevoNombre);
                        System.out.println("Nombre actualizado a: " + nuevoNombre);
                        break;
                    case 2:
                        Unidades[] unidades = Unidades.values();
                        System.out.println("--- Seleccione la NUEVA medida ---");
                        for (int i = 0; i < unidades.length; i++) {
                            System.out.println((i + 1) + " - " + unidades[i]);
                        }
                        System.out.print("Opción de medida: ");
                        int eleccion = sc.nextInt();
                        sc.nextLine();
                        if (eleccion >= 1 && eleccion <= unidades.length) {
                            producto.setUnidadDeMedida(unidades[eleccion - 1]);
                            System.out.println("Unidad de medida actualizada a: " + unidades[eleccion - 1]);
                        } else {
                            System.err.println("Opción de medida inválida.");
                        }
                        break;
                    case 3:
                        System.out.print("Ingrese la NUEVA cantidad/stock TOTAL para reemplazar: ");
                        int nuevaCantidad = sc.nextInt();
                        sc.nextLine();
                        if (nuevaCantidad >= 0) {
                            inventarioGlobal.actualizarCantidad(idABuscar, nuevaCantidad);
                        } else {
                            System.err.println("La cantidad no puede ser negativa.");
                        }
                        break;
                    default:
                        System.out.println("Opción inválida.");
                }
            } catch (java.util.InputMismatchException e) {
                System.err.println("Error de entrada: Se esperaba un número entero en la opción o cantidad.");
                sc.nextLine();
            } catch (Exception e) {
                System.err.println("Error en el proceso de actualización. Intente de nuevo.");
                sc.nextLine();
            }

        } else {
            System.err.println("Producto con ID " + idABuscar + " no encontrado.");
        }
    }

    public static void disminuirProducto() {
        Scanner sc = new Scanner(System.in);
        System.out.println("DISMINUIR CANTIDAD DE PRODUCTO");

        System.out.print("Ingrese el ID del producto a disminuir: ");
        String idABuscar = sc.nextLine();

        Producto producto = inventarioGlobal.buscarProductoPorId(idABuscar);

        if (producto != null) {
            try {
                int cantidadActual = producto.getCantidadProductoComoEntero();
                System.out.println("Producto: " + producto.getNombreProducto() + " | Stock actual: " + cantidadActual);

                System.out.print("Ingrese la cantidad a disminuir: ");
                int cantidadADisminuir = sc.nextInt();
                sc.nextLine();

                if (cantidadADisminuir < 0) {
                    System.err.println("ERROR: La cantidad a disminuir debe ser un número positivo.");
                } else if (cantidadADisminuir > cantidadActual) {
                    System.err.println("ERROR: No puedes disminuir " + cantidadADisminuir + " si solo tienes " + cantidadActual + " en stock.");
                } else {
                    int nuevaCantidad = cantidadActual - cantidadADisminuir;
                    inventarioGlobal.actualizarCantidad(idABuscar, nuevaCantidad);
                }
            } catch (java.util.InputMismatchException e) {
                System.err.println("Entrada inválida. Por favor, ingrese un número entero para la cantidad.");
                sc.nextLine();
            }

        } else {
            System.out.println("Producto con ID " + idABuscar + " no encontrado.");
        }
    }

    public static void eliminarProducto() {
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

    public static void eliminarInventario() {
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

    public static void salirMenu() {
        System.out.println("Chau");
    }
}
