package Modelados;

public class Factura {

    // Atributos de la clase factura
    int idFactura;
    String fecha;
    float total;
    String producto;
    String empleado;

    public Factura() {
    }

    public Factura(int idFactura, String fecha, float total, String producto, String empleado) {
        this.idFactura = idFactura;
        this.fecha = fecha;
        this.total = total;
        this.producto = producto;
        this.empleado = empleado;
    }

    //Getters y setters de los atributos
    public int getIdFactura() {
        return idFactura;
    }

    public void setIdFactura(int idFactura) {
        this.idFactura = idFactura;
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

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public String getEmpleado() {
        return empleado;
    }

    public void setEmpleado(String empleado) {
        this.empleado = empleado;
    }

}
