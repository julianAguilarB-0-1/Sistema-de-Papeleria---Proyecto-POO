package Modelados;

public class Compra {

    //Atributos de la clase compra
    int idCompra;
    String fecha;
    int cantidad;
    float total;
    int idProducto;
    int idCliente;
    int idEmpleado;

    public Compra() {
    }

    public Compra(int idCompra, String fecha, int cantidad, float total, int idProducto, int idCliente, int idEmpleado) {
        this.idCompra = idCompra;
        this.fecha = fecha;
        this.cantidad = cantidad;
        this.total = total;
        this.idProducto = idProducto;
        this.idCliente = idCliente;
        this.idEmpleado = idEmpleado;
    }

    //Getters y setters de los atributos
    public int getIdCompra() {
        return idCompra;
    }

    public void setIdCompra(int idCompra) {
        this.idCompra = idCompra;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public float getTotal() {
        return total;
    }

    public void setTotal(float total) {
        this.total = total;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

}