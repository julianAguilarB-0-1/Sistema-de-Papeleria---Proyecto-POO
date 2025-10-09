package Controladores;

import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import Inventario.DBconexion;
import java.sql.ResultSet;
import Modelados.Pedido;
import java.util.ArrayList;
import java.util.List;
import Inventario.Sesion;

public class ControlPedidos {

    Connection con;
    DBconexion conectar = new DBconexion();
    com.mysql.jdbc.PreparedStatement ps;
    ResultSet rs;

    //Método para insertar un pedido
    public void pedido(String descripcion, String fecha, int cantidad, int idEmpleado, int idProducto, int idProveedor) {
        PreparedStatement ps;
        String sql;
        Pedido ped = new Pedido();

        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);
            sql = "insert into pedido(descripcion,fecha,cantidad,idEmpleado,idProveedor,idProducto) values(?,?,?,?,?,?)";
            ps = con.prepareStatement(sql);
            ps.setString(1, descripcion);
            ps.setString(2, fecha);
            ps.setInt(3, cantidad);
            ps.setInt(4, idEmpleado);
            ps.setInt(5, idProducto);
            ps.setInt(6, idProveedor);
            ps.execute();
            JOptionPane.showMessageDialog(null, "Se han insertado los datos correctamente.");

        } catch (SQLException e) {
            if (e.getMessage().toLowerCase().contains("command denied")) {
                JOptionPane.showMessageDialog(null, "No tiene permisos para insertar.\nContacte al administrador.");
            } else if (e.getMessage().toLowerCase().contains("incorrect date")) {
                JOptionPane.showMessageDialog(null, "Error: Formato de fecha incorrecto. Use el formato yyyy-MM-dd.");
            } else {
                JOptionPane.showMessageDialog(null, "Error " + e);
            }
        }
    }

    //Método para modificar en la tabla pedido
    public void modificarPedido(int idPedido, String descripcion, String fecha, int cantidad, int idEmpleado, int idProducto, int idProveedor) {
        PreparedStatement ps;
        String sql;

        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);
            sql = "UPDATE pedido SET descripcion = ?, fecha = ?, cantidad = ?, idEmpleado = ?, idProducto = ?, idProveedor = ? WHERE idPedido = ?";
            ps = con.prepareStatement(sql);
            ps.setString(1, descripcion);
            ps.setString(2, fecha);
            ps.setInt(3, cantidad);
            ps.setInt(4, idEmpleado);
            ps.setInt(5, idProducto);
            ps.setInt(6, idProveedor);
            ps.setInt(7, idPedido);

            int filas = ps.executeUpdate();
            if (filas > 0) {
                JOptionPane.showMessageDialog(null, "Pedido modificado correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró un pedido con ese ID.");
            }

        } catch (SQLException e) {
            if (e.getMessage().toLowerCase().contains("command denied")) {
                JOptionPane.showMessageDialog(null, "No tiene permisos para modificar.\nContacte al administrador.");
            } else if (e.getMessage().toLowerCase().contains("incorrect date")) {
                JOptionPane.showMessageDialog(null, "Error: Formato de fecha incorrecto. Use el formato yyyy-MM-dd.");
            } else {
                JOptionPane.showMessageDialog(null, "Error al modificar: " + e);
            }
        }
    }

    //Método para borrar los pedidos de la tabla(cambiar estado a 0)
    public void limpiar() {
        PreparedStatement ps;
        String sql;
        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);
            sql = "update pedido set estado=0;";
            ps = con.prepareStatement(sql);
            ps.execute();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error " + e);
        }
    }

    //Método para mostrar los pedidos(estado=1)
    public List<Pedido> Listar() {
        List<Pedido> lista = new ArrayList<>();
        String sql = "select * from pedido where estado=1";

        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);

            ps = (com.mysql.jdbc.PreparedStatement) con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Pedido ped = new Pedido();
                ped.setIdPedido(rs.getInt("idPedido"));
                ped.setDescripcion(rs.getString("descripcion"));
                ped.setFecha(rs.getString("fecha"));
                ped.setCantidad(rs.getInt("cantidad"));
                ped.setIdEmpleado(rs.getInt("idEmpleado"));
                ped.setIdProveedor(rs.getInt("idProveedor"));
                ped.setIdProducto(rs.getInt("idProducto"));

                lista.add(ped);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al listar productos: " + e.getMessage());
        }
        return lista;
    }

    //Método para mostrar el historial de pedidos(estado=0)
    public List<Pedido> Listareli() {
        List<Pedido> lista = new ArrayList<>();
        String sql = "select * from pedido where estado=0";

        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);

            ps = (com.mysql.jdbc.PreparedStatement) con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Pedido ped = new Pedido();
                ped.setIdPedido(rs.getInt("idPedido"));
                ped.setDescripcion(rs.getString("descripcion"));
                ped.setFecha(rs.getString("fecha"));
                ped.setCantidad(rs.getInt("cantidad"));
                ped.setIdEmpleado(rs.getInt("idEmpleado"));
                ped.setIdProveedor(rs.getInt("idProveedor"));
                ped.setIdProducto(rs.getInt("idProducto"));

                lista.add(ped);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al listar productos: " + e.getMessage());
        }

        return lista;
    }
}
