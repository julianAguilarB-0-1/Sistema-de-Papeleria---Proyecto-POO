package Modelados;

public class Empleado {

    //Atributos de la clase empleados
    int idempleado;
    String nombre;
    String telefono;
    String correo;
    String direccion;
    String numSS;
    String usuario;
    String password;
    String rol;

    public Empleado() {
    }

    
    public Empleado(int idempleado, String nombre, String telefono, String correo, String direccion, String numSS, String usuario, String password, String rol) {
        this.idempleado = idempleado;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.numSS = numSS;
        this.usuario = usuario;
        this.password = password;
        this.rol = rol;
    }

    //Getters y setters de los atributos
    public int getIdempleado() {
        return idempleado;
    }

    public void setIdempleado(int idempleado) {
        this.idempleado = idempleado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNumSS() {
        return numSS;
    }

    public void setNumSS(String numSS) {
        this.numSS = numSS;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

}
