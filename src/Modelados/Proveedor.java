package Modelados;

public class Proveedor {

    //Atributos de la clase proveedor
    int idProveedor;
    String rfc;
    String correo;
    String telefono;
    String direccion;
    String nombre_proveedor;
    String nombre_contacto;
    String num_contacto;

    public Proveedor() {
    }

    public Proveedor(int idProveedor, String rfc, String correo, String telefono, String direccion, String nombre_proveedor, String nombre_contacto, String num_contacto) {
        this.idProveedor = idProveedor;
        this.rfc = rfc;
        this.correo = correo;
        this.telefono = telefono;
        this.direccion = direccion;
        this.nombre_proveedor = nombre_proveedor;
        this.nombre_contacto = nombre_contacto;
        this.num_contacto = num_contacto;
    }

    //Getters y setters de los atributos
    public int getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(int idProveedor) {
        this.idProveedor = idProveedor;
    }

    public String getRfc() {
        return rfc;
    }

    public void setRfc(String rfc) {
        this.rfc = rfc;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNombre_proveedor() {
        return nombre_proveedor;
    }

    public void setNombre_proveedor(String nombre_proveedor) {
        this.nombre_proveedor = nombre_proveedor;
    }

    public String getNombre_contacto() {
        return nombre_contacto;
    }

    public void setNombre_contacto(String nombre_contacto) {
        this.nombre_contacto = nombre_contacto;
    }

    public String getNum_contacto() {
        return num_contacto;
    }

    public void setNum_contacto(String num_contacto) {
        this.num_contacto = num_contacto;
    }

}
