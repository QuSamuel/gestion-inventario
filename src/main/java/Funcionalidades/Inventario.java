package Funcionalidades;
import Interfaces.IGestionInventario;
import java.util.ArrayList;
import java.util.List;

public class Inventario{
    private List<Producto> listadoProductos;
    
    public Inventario(){
        this.listadoProductos = new ArrayList<>();
    }
    
    public void agregarInventario(Inventario inventario){
        
    }
    public List<Producto> getListadoProductos(){
        return listadoProductos;
    }

    public void setListadoProductos(Producto producto) {
        this.listadoProductos.add(producto);
    }
    
}
