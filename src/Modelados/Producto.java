package Modelados;

public class Producto {

    //Atributos de la clase producto
    int idProducto;
    String descripcion;
    float preciop;
    float preciov;
    int stock;
    String fecha;
    float total;
    int idProveedor;

    public Producto() {
    }

    public Producto(int idProducto, String descripcion, float preciop, float preciov, int stock, String fecha, float total, int idProveedor) {
        this.idProducto = idProducto;
        this.descripcion = descripcion;
        this.preciop = preciop;
        this.preciov = preciov;
        this.stock = stock;
        this.fecha = fecha;
        this.total = total;
        this.idProveedor = idProveedor;
    }

    //Getters y setters de los atributos
    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public float getPreciop() {
        return preciop;
    }

    public void setPreciop(float preciop) {
        this.preciop = preciop;
    }

    public float getPreciov() {
        return preciov;
    }

    public void setPreciov(float preciov) {
        this.preciov = preciov;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public float getTotal() {
        return total;
    }

    public void setTotal(float total) {
        this.total = total;
    }

    public int getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(int idProveedor) {
        this.idProveedor = idProveedor;
    }

}
