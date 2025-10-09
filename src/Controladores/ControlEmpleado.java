package Controladores;

import com.mysql.jdbc.PreparedStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import java.sql.SQLException;
import Inventario.DBconexion;
import Modelados.Empleado;
import java.util.List;
import java.util.ArrayList;
import Inventario.Sesion;

public class ControlEmpleado {

    Connection con;
    DBconexion conectar = new DBconexion();
    PreparedStatement ps;
    ResultSet rs;

    //Método para iniciar sesión
    public Empleado login(String usuario, String password) {
        Empleado us = new Empleado();
        String sql = "select * from empleado where usuario = ? and password = ? and estado = 1";

        try {
            con = conectar.getConnection("root", "pepegenio");
            ps = (PreparedStatement) con.prepareStatement(sql);
            ps.setString(1, usuario);
            ps.setString(2, password);
            rs = ps.executeQuery();

            if (rs.next()) {
                us.setIdempleado(rs.getInt(1));
                us.setNombre(rs.getString(2));
                us.setTelefono(rs.getString(3));
                us.setCorreo(rs.getString(4));
                us.setDireccion(rs.getString(5));
                us.setNumSS(rs.getString(6));
                us.setUsuario(rs.getString(7));
                us.setPassword(rs.getString(8));
                us.setRol(rs.getString("rol"));
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error en login: " + ex);
        }
        return us;
    }

    //Método que recoge el número segun el usuario para la recuperacion de contraseña
    public String obtenerTelefonoPorUsuario(String usuario) {
        String telefono = "";
        String sql = "select telefono from empleado where usuario = ?";

        try (Connection con = new DBconexion().getConnection("root", "pepegenio"); PreparedStatement ps = (PreparedStatement) con.prepareStatement(sql)) {
            ps.setString(1, usuario);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                telefono = rs.getString("telefono");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al obtener teléfono: " + e.getMessage());
        }
        return telefono;
    }

    //Método para insertar empleado
    public void insertarEmpleado(String nombreE, String telefonoE, String correoE, String direccionE, String numSS, String usu, String password) {
        java.sql.PreparedStatement ps;
        String sql;
        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);
            sql = "insert into empleado(nombre,telefono,correo,direccion,numSS,usuario,password) values (?,?,?,?,?,?,?);";
            ps = con.prepareStatement(sql);
            nombreE = nombreE.trim();
            telefonoE = telefonoE.trim();
            correoE = correoE.trim();
            direccionE = direccionE.trim();
            numSS = numSS.trim();
            usu = usu.trim();
            password = password.trim();
            ps.setString(1, nombreE);
            ps.setString(2, telefonoE);
            ps.setString(3, correoE);
            ps.setString(4, direccionE);
            ps.setString(5, numSS);
            ps.setString(6, usu);
            ps.setString(7, password);
            ps.execute();
            JOptionPane.showMessageDialog(null, "Se han insertado los datos correctamente.");
        } catch (SQLException e) {
            if (e.getMessage().toLowerCase().contains("command denied")) {
                JOptionPane.showMessageDialog(null, "No tiene permisos para insertar.");
            } else {
                JOptionPane.showMessageDialog(null, "Error " + e);
            }
        }
    }

    //Método para modifcar en la tabla
    public void modificarEmpleado(int idEmpleado, String nombreE, String telefonoE, String correoE, String direccionE, String numSS, String usu, String password) {
        PreparedStatement ps;
        String sql;
        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);

            sql = "update empleadoalison set nombre = ?, telefono = ?, correo = ?, direccion = ?, numSS = ?, usuario = ?, password = ? where idEmpleado = ?";
            ps = (PreparedStatement) con.prepareStatement(sql);
            ps.setString(1, nombreE);
            ps.setString(2, telefonoE);
            ps.setString(3, correoE);
            ps.setString(4, direccionE);
            ps.setString(5, numSS);
            ps.setString(6, usu);
            ps.setString(7, password);
            ps.setInt(8, idEmpleado);

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(null, "Empleado modificado correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontro un empleado con ese ID.");
            }
        } catch (SQLException e) {
            if (e.getMessage().toLowerCase().contains("command denied")) {
                JOptionPane.showMessageDialog(null, "No tiene permisos para modificar.");
            } else {
                JOptionPane.showMessageDialog(null, "Error al modificar: " + e.getMessage());
            }
        }
    }

    //Método para desactivar un empleado(cambiar a estado=0)
    public void eliminarEmpleado(int idEmpleado) {
        PreparedStatement ps;
        String sql;

        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);

            sql = "update empleado set estado = 0 where idEmpleado = ?";
            ps = (PreparedStatement) con.prepareStatement(sql);
            ps.setInt(1, idEmpleado);

            int filas = ps.executeUpdate();
            if (filas > 0) {
                JOptionPane.showMessageDialog(null, "Empleado desactivado correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró empleado con ese código.");
            }

        } catch (SQLException e) {
            if (e.getMessage().toLowerCase().contains("command denied")) {
                JOptionPane.showMessageDialog(null, "No tiene permisos para eliminar.");
            } else {
                JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.getMessage());
            }
        }
    }

    //Método para reactivar un empleado(cambiar a estado=1)
    public void regresarEmpleado(int idEmpleado) {
        PreparedStatement ps;
        String sql;

        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);
            sql = "update empleado set estado = 1 where idEmpleado = ?";
            ps = (PreparedStatement) con.prepareStatement(sql);
            ps.setInt(1, idEmpleado);

            int filas = ps.executeUpdate();
            if (filas > 0) {
                JOptionPane.showMessageDialog(null, "Empleado activado correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró empleado con ese código.");
            }

        } catch (SQLException e) {
            if (e.getMessage().toLowerCase().contains("command denied")) {
                JOptionPane.showMessageDialog(null, "No tiene permisos para reactivar");
            } else {
                JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.getMessage());
            }
        }
    }

    //Método para mostrar empleados activos(estado=1)
    public List Listar() {
        List<Empleado> lista = new ArrayList<>();
        String sql = "select * from empleado where estado=1";
        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);

            ps = (PreparedStatement) con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Empleado usu = new Empleado();
                usu.setIdempleado(rs.getInt(1));
                usu.setNombre(rs.getString(2));
                usu.setTelefono(rs.getString(3));
                usu.setCorreo(rs.getString(4));
                usu.setDireccion(rs.getString(5));
                usu.setNumSS(rs.getString(6));
                usu.setUsuario(rs.getString(7));
                usu.setPassword(rs.getString(8));
                lista.add(usu);
            }
        } catch (SQLException e) {
            if (e.getMessage().toLowerCase().contains("command denied")) {
                JOptionPane.showMessageDialog(null, "No tiene permisos para acceder a esta información.\nContacte al administrador.");
            } else {
                JOptionPane.showMessageDialog(null, "Error al cargar empleados: " + e.getMessage());
            }
        }
        return lista;
    }

    //Método para mostrar empleados desactivados(estado=0)
    public List Listareli() {
        List<Empleado> lista = new ArrayList<>();
        String sql = "Select * from empleado where estado=0";
        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);

            ps = (PreparedStatement) con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Empleado usu = new Empleado();
                usu.setIdempleado(rs.getInt(1));
                usu.setNombre(rs.getString(2));
                usu.setTelefono(rs.getString(3));
                usu.setCorreo(rs.getString(4));
                usu.setDireccion(rs.getString(5));
                usu.setNumSS(rs.getString(6));
                usu.setUsuario(rs.getString(7));
                usu.setPassword(rs.getString(8));
                lista.add(usu);
            }
        } catch (SQLException e) {
            if (e.getMessage().toLowerCase().contains("command denied")) {
                JOptionPane.showMessageDialog(null, "No tiene permisos para acceder a esta información.\nContacte al administrador.");
            } else {
                JOptionPane.showMessageDialog(null, "Error al cargar empleados: " + e.getMessage());
            }
        }
        return lista;
    }
}
