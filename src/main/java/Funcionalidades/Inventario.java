package Funcionalidades;

import Interfaces.IGestionInventario;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class Inventario {

    private List<Producto> listadoProductos;
    private Map<String, List<Producto>> categorias;

    public Inventario() {
        this.listadoProductos = new ArrayList<>();
        this.categorias = new HashMap<>();
    }

    public void crearInventario(String nombreInventario) {
        if (!categorias.containsKey(nombreInventario.toUpperCase())) {
            categorias.put(nombreInventario.toUpperCase(), new ArrayList<>());
            System.out.println("Inventario: " + nombreInventario + " creado");
        } else {
            System.out.println("Este inventario ya existe");
        }
    }

    public List<Producto> getListadoProductos() {
        return listadoProductos;
    }

    public void setListadoProductos(Producto producto) {
        this.listadoProductos.add(producto);
    }

    public Map<String, List<Producto>> getCategorias() {
        return categorias;
    }

    public void setListadoProductos(List<Producto> listadoProductos) {
        this.listadoProductos = listadoProductos;
    }

    public void setCategorias(Map<String, List<Producto>> categorias) {
        this.categorias = categorias;
    }

    public Producto buscarProductoPorId(String id) {
        for (Producto p : this.listadoProductos) {
            if (p.getIdProducto().equals(id)) {
                return p;
            }
        }
        return null;
    }

    public boolean actualizarCantidad(String idProducto, int nuevaCantidad) {
        Producto producto = buscarProductoPorId(idProducto);
        if (producto != null) {
            try {
                producto.setCantidadProducto(String.valueOf(nuevaCantidad));
                System.out.println("Stock actualizado para ID " + idProducto + " a " + nuevaCantidad + " " + producto.getUnidadDeMedida());
                return true;
            } catch (IllegalArgumentException e) {
                System.err.println("Error: La nueva cantidad ingresada no es válida.");
                return false;
            }
        }
        System.err.println("Error: Producto con ID " + idProducto + " no encontrado.");
        return false;
    }

    public boolean clasificarProducto(String idProducto, String nombreCategoria) {
        String categoriaNormalizada = nombreCategoria.toUpperCase();
        Producto producto = buscarProductoPorId(idProducto);

        if (producto == null) {
            System.out.println("Producto con ID " + idProducto + " no encontrado.");
            return false;
        }

        if (categorias.containsKey(categoriaNormalizada)) {
            String catAnterior = producto.getCatProducto().toUpperCase();
            if (categorias.containsKey(catAnterior) && !catAnterior.equals(categoriaNormalizada)) {
                categorias.get(catAnterior).remove(producto);
            }

            producto.setCatProducto(nombreCategoria);

            categorias.get(categoriaNormalizada).add(producto);

            System.out.println("Producto '" + producto.getNombreProducto() + "' clasificado como '" + nombreCategoria + "'.");
            return true;
        } else {
            System.out.println("Categoría (Inventario) '" + nombreCategoria + "' no existe. Por favor, créela primero.");
            return false;
        }
    }

    public boolean desclasificarProducto(String idProducto) {
        Producto producto = buscarProductoPorId(idProducto);

        if (producto == null) {
            System.out.println("Producto con ID " + idProducto + " no encontrado.");
            return false;
        }

        String catActual = producto.getCatProducto().toUpperCase();

        if (catActual.equals("SIN CATEGORIA") || catActual.isEmpty()) {
            System.out.println("El producto ya está sin clasificar.");
            return true;
        }

        if (categorias.containsKey(catActual)) {
            categorias.get(catActual).remove(producto);
        }

        producto.setCatProducto("sin categoria");

        System.out.println("Producto '" + producto.getNombreProducto() + "' ha sido desclasificado y movido al inventario general.");
        return true;
    }

    public boolean eliminarYDesclasificarInventario(String nombreCategoria) {
        String categoriaNormalizada = nombreCategoria.toUpperCase();

        if (!categorias.containsKey(categoriaNormalizada)) {
            return false;
        }
        List<Producto> productosADesclasificar = categorias.get(categoriaNormalizada);
        for (Producto producto : productosADesclasificar) {
            producto.setCatProducto("sin categoria");
        }

        categorias.remove(categoriaNormalizada);

        System.out.println("Inventario '" + nombreCategoria + "' eliminado. Se desclasificaron " + productosADesclasificar.size() + " productos.");
        return true;
    }
}
