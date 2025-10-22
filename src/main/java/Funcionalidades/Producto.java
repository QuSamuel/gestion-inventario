package Funcionalidades;

public class Producto {
    private String idProducto;
    private String nombreProducto;
    private String cantidadProducto;
    private Unidades unidadDeMedida;
    
    public Producto(String idProducto, String nombreProducto, String cantidadProducto, Unidades unidadDeMedida){
        this.idProducto = idProducto;
        this.nombreProducto = nombreProducto;
        setCantidadProducto(cantidadProducto);
        this.unidadDeMedida = unidadDeMedida;
    }
    public void setCantidadProducto(String cantidadProducto){
        if (esEntero(cantidadProducto)){
            this.cantidadProducto = cantidadProducto;
        } else {
            throw new IllegalArgumentException("Valor no entero detectado");
        }
    }
    private boolean esEntero(String cantidad){
        try {
            Double.parseDouble(cantidad);
            return true;
        }catch (NumberFormatException e){
            return false;
        }
    }
    
    public double getCantidadProductoComoEntero(){
        return Double.parseDouble(cantidadProducto);
    }
    
    public void imprimirTodo(){
        System.out.println("ID"+ " " +"|Nombre|"+ " " +"|Cantidad|"+ " " +"|Magnitud|");
        System.out.println(idProducto + " " + nombreProducto+ " " + cantidadProducto+ " " + unidadDeMedida);
    }
    
    public String getIdProducto() {
        return idProducto;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public String getCantidadProducto() {
        return cantidadProducto;
    }

    public Unidades getUnidadDeMedida() {
        return unidadDeMedida;
    }
}
