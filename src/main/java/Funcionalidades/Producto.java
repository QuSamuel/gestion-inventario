package Funcionalidades;

public class Producto {
    private String idProducto;
    private String nombreProducto;
    private String cantidadProducto;
    private Unidades unidadDeMedida;
    private String catProducto;
    
    public Producto(String idProducto, String nombreProducto, String cantidadProducto, Unidades unidadDeMedida){
        this.idProducto = idProducto;
        this.nombreProducto = nombreProducto;
        setCantidadProducto(cantidadProducto);
        this.unidadDeMedida = unidadDeMedida;
        this.catProducto = "sin categoria";
    }
    
    public void setIdProducto(String idProducto) {
        this.idProducto = idProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public void setUnidadDeMedida(Unidades unidadDeMedida) {
        this.unidadDeMedida = unidadDeMedida;
    }
    
    
    public void setCantidadProducto(String cantidadProducto){
        if (esEntero(cantidadProducto)){
            this.cantidadProducto = cantidadProducto;
        } else {
            throw new IllegalArgumentException("Valor no entero detectado");
        }
    }

    public void setCatProducto(String catProducto) {
        this.catProducto = catProducto;
    }
    
    private boolean esEntero(String cantidad){
        try {
            Integer.parseInt(cantidad);
            return true;
        }catch (NumberFormatException e){
            return false;
        }
    }
    
    public int getCantidadProductoComoEntero(){
        return Integer.parseInt(cantidadProducto);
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

    public String getCatProducto() {
        return catProducto;
    }
    
    
}
