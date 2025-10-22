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
    
    public void mostrarProductos(){
        if (listadoProductos.isEmpty()){
            System.out.println("No existen elementos dentro del inventario");
        } else {
            for (Producto productos : listadoProductos){
                System.out.println(productos.getIdProducto() + "-" + 
                        productos.getNombreProducto() + "-" +
                        productos.getCantidadProducto() + "-" +
                        productos.getUnidadDeMedida());
            }
        }
    }
}
