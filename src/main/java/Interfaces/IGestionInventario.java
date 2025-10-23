package Interfaces;

import Funcionalidades.Inventario;
import Funcionalidades.Producto;


public interface IGestionInventario {
    void agregarProducto(Producto producto);
    void agregarInventario(Inventario inventario);
}
