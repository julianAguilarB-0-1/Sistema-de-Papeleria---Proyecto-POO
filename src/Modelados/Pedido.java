package Modelados;

public class Pedido {

    //Atributos de la clase pedidos
    int idPedido;
    String descripcion;
    String fecha;
    int cantidad;
    int idEmpleado;
    int idProducto;
    int idProveedor;

    public Pedido() {
    }

    public Pedido(int idPedido, String descripcion, String fecha, int cantidad, int idEmpleado, int idProducto, int idProveedor) {
        this.idPedido = idPedido;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.cantidad = cantidad;
        this.idEmpleado = idEmpleado;
        this.idProducto = idProducto;
        this.idProveedor = idProveedor;
    }

    //Getters y setters de los atributos
    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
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

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public int getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(int idProveedor) {
        this.idProveedor = idProveedor;
    }

}