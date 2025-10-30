package Funcionalidades;
import Interfaces.IGestionInventario;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class Inventario{
    private List<Producto> listadoProductos;
    private Map<String, List<Producto>> categorias;
    
    public Inventario(){
        this.listadoProductos = new ArrayList<>();
        this.categorias = new HashMap<>();
    }
    
    public void crearInventario(String nombreInventario){
        if (!categorias.containsKey(nombreInventario.toUpperCase())){
            categorias.put(nombreInventario.toUpperCase(), new ArrayList<>());
            System.out.println("Inventario: " + nombreInventario + " creado");
        } else {
            System.out.println("Este inventario ya existe");
        }
    }
    
    public List<Producto> getListadoProductos(){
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
}
