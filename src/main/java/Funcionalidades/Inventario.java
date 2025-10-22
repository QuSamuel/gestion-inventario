package Funcionalidades;
import java.util.ArrayList;
import java.util.List;

public class Inventario {
    private List<Producto> listadoProductos;
    
    public Inventario(){
        this.listadoProductos = new ArrayList<>();
    }
    public void agregarProducto(Producto producto){
        listadoProductos.add(producto);
    }
}
