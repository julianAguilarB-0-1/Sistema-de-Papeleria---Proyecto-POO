package Controladores;

import com.mysql.jdbc.PreparedStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import java.sql.SQLException;
import Inventario.DBconexion;
import Modelados.Proveedor;
import java.util.List;
import java.util.ArrayList;
import Inventario.Sesion;

public class ControlProveedor {

    Connection con;
    DBconexion conectar = new DBconexion();
    com.mysql.jdbc.PreparedStatement ps;
    ResultSet rs;

    //Método para insertar en la tabla
    public void insertarProveedor(String rfc, String correo, String telefono, String direccion, String nombre_proveedor, String nombre_contacto, String num_contacto) {
        PreparedStatement ps;
        String sql;

        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);
            sql = "insert into proveedor(rfc, correo, telefono, direccion, nombre, nombreContacto, telefonoContacto) values (?,?,?,?,?,?,?)";
            ps = (PreparedStatement) con.prepareStatement(sql);
            ps.setString(1, rfc);
            ps.setString(2, correo);
            ps.setString(3, telefono);
            ps.setString(4, direccion);
            ps.setString(5, nombre_proveedor);
            ps.setString(6, nombre_contacto);
            ps.setString(7, num_contacto);
            ps.execute();
            JOptionPane.showMessageDialog(null, "Se han insertado los datos.");
        } catch (SQLException e) {
            if (e.getMessage().toLowerCase().contains("command denied")) {
                JOptionPane.showMessageDialog(null, "No tiene permisos para insertar.\nContacte al administrador.");
            } else {
                JOptionPane.showMessageDialog(null, "Error " + e);
            }
        }
    }

    //Método para actualizar en la tabla
    public boolean modificarProveedor(int idProveedor, String rfc, String correo, String telefono, String direccion, String nombre_proveedor, String nombre_contacto, String num_contacto) {
        PreparedStatement ps;
        String sql;
        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);

            sql = "update proveedor set rfc = ?, correo = ?, telefono = ?, direccion = ?, nombre = ?, nombreContacto = ?, telefonoContacto = ? where idProveedor = ?";
            ps = (PreparedStatement) con.prepareStatement(sql);
            ps.setString(1, rfc);
            ps.setString(2, correo);
            ps.setString(3, telefono);
            ps.setString(4, direccion);
            ps.setString(5, nombre_proveedor);
            ps.setString(6, nombre_contacto);
            ps.setString(7, num_contacto);
            ps.setInt(8, idProveedor);

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            if (e.getMessage().toLowerCase().contains("command denied")) {
                JOptionPane.showMessageDialog(null, "No tiene permisos para modificar.\nContacte al administrador.");
            } else {
                JOptionPane.showMessageDialog(null, "Error al modificar: " + e.getMessage());
            }
            return false;
        }
    }

    //Método para desactivar un proveedor(cambiar a estado=0)
    public void eliminarProveedor(int idProveedor) {
        PreparedStatement ps;
        String sql;
        Proveedor pr = new Proveedor();
        pr.setIdProveedor(idProveedor);
        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);

            sql = "update proveedor set estado = 0 where idProveedor = ?";
            ps = (PreparedStatement) con.prepareStatement(sql);
            ps.setInt(1, pr.getIdProveedor());
            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(null, "Se ha desactivado el proveedor.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró el proveedor con ese ID.");
            }
        } catch (SQLException e) {
            if (e.getMessage().toLowerCase().contains("command denied")) {
                JOptionPane.showMessageDialog(null, "No tiene permiso para eliminar.\nContacte al administrador.");
            } else {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }
        }
    }

    //Método para mostrar información de los proveedores activos(estado=1)
    public List Listar() {
        List<Proveedor> lista = new ArrayList<>();
        String sql = "select * from proveedor where estado=1";
        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);

            ps = (PreparedStatement) con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Proveedor pr = new Proveedor();
                pr.setIdProveedor(rs.getInt(1));
                pr.setNombre_proveedor(rs.getString(2));
                pr.setRfc(rs.getString(3));
                pr.setCorreo(rs.getString(4));
                pr.setTelefono(rs.getString(5));
                pr.setDireccion(rs.getString(6));
                pr.setNombre_contacto(rs.getString(7));
                pr.setNum_contacto(rs.getString(8));

                lista.add(pr);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e);
        }
        return lista;
    }

    //Método para mostrar informacion de los proveedores desactivados(estado=0)
    public List Listareli() {
        List<Proveedor> listaeli = new ArrayList<>();
        String sql = "select * from proveedor where estado=0";
        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);

            ps = (PreparedStatement) con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Proveedor pr = new Proveedor();
                pr.setIdProveedor(rs.getInt(1));
                pr.setRfc(rs.getString(2));
                pr.setCorreo(rs.getString(3));
                pr.setTelefono(rs.getString(4));
                pr.setDireccion(rs.getString(5));
                pr.setNombre_proveedor(rs.getString(6));
                pr.setNombre_contacto(rs.getString(7));
                pr.setNum_contacto(rs.getString(8));

                listaeli.add(pr);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e);
        }
        return listaeli;
    }

    //Método para reactivar un proveedor(cambiar a estado=1)
    public void regresarProveedor(int idProveedor) {
        PreparedStatement pss;
        String sql;
        Proveedor pr = new Proveedor();
        pr.setIdProveedor(idProveedor);
        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);

            sql = "update proveedor set estado = 1 where idProveedor = ?";
            pss = (PreparedStatement) con.prepareStatement(sql);
            pss.setInt(1, pr.getIdProveedor());
            int filasAfectadas = pss.executeUpdate();
            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(null, "Se ha activado el proveedor.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró el proveedor con ese ID.");
            }
        } catch (SQLException e) {
            if (e.getMessage().toLowerCase().contains("command denied")) {
                JOptionPane.showMessageDialog(null, "No tiene permiso para reactivar proveedor.\nContacte al administrador.");
            } else {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }
        }
    }
}
