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
        System.err.println("❌ Error: Producto con ID " + idProducto + " no encontrado.");
        return false;
    }
}
