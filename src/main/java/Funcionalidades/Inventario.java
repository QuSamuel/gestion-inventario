package Funcionalidades;
import Interfaces.IGestionInventario;
import java.util.ArrayList;
import java.util.List;

public class Inventario implements IGestionInventario {
    private List<Producto> listadoProductos;
    
    public Inventario(){
        this.listadoProductos = new ArrayList<>();
    }
    @Override
    public void agregarProducto(Producto producto){
        
    }
    @Override
    public void agregarInventario(Inventario inventario){
        
    }
    public List<Producto> getListadoProductos(){
        return listadoProductos;
    }
}
