package Controladores;

import Modelados.Compra;
import com.mysql.jdbc.PreparedStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import Inventario.DBconexion;
import Inventario.Sesion;

public class ControlCompras {

    Connection con;
    DBconexion conectar = new DBconexion();
    com.mysql.jdbc.PreparedStatement ps;
    ResultSet rs;

    //Método para insertar una compra
    public void salida(String fecha, int cantidad, float total, int idProducto, int idCliente, int idEmpleado) {
        PreparedStatement ps;
        String sql;

        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);
            sql = "insert into compra(fecha,cantidad,total,idProducto,idCliente,idEmpleado) values (?,?,?,?,?,?);";
            ps = (PreparedStatement) con.prepareStatement(sql);
            ps.setString(1, fecha);
            ps.setInt(2, cantidad);
            ps.setFloat(3, total);
            ps.setInt(4, idProducto);
            ps.setInt(5, idCliente);
            ps.setInt(6, idEmpleado);
            ps.execute();
            JOptionPane.showMessageDialog(null, "Se han insertado los datos correctamente.");

        } catch (SQLException e) {
            if (e.getMessage().toLowerCase().contains("command denied")) {
                JOptionPane.showMessageDialog(null, "No tiene permisos para insertar.");
            } else if (e.getMessage().toLowerCase().contains("incorrect date")) {
                JOptionPane.showMessageDialog(null, "Error: Formato de fecha incorrecto. Use el formato yyyy-MM-dd.");
            } else {
                JOptionPane.showMessageDialog(null, "Error " + e);
            }
        }
    }

    //Método para modificar una compra
    public void modificarSalida(int idCompra, String fecha, int cantidad, float total, int idProducto, int idCliente, int idEmpleado) {
        PreparedStatement ps;
        String sql;

        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);

            sql = "update compra  set fecha = ?, cantidad = ?, total= ?, idProducto =?,idCliente =?,idEmpleado =? where idCompra = ? ;";
            ps = (PreparedStatement) con.prepareStatement(sql);
            ps.setString(1, fecha);
            ps.setInt(2, cantidad);
            ps.setFloat(3, total);
            ps.setInt(4, idProducto);
            ps.setInt(5, idCliente);
            ps.setInt(6, idEmpleado);
            ps.setInt(7, idCompra);

            int filas = ps.executeUpdate();
            if (filas > 0) {
                JOptionPane.showMessageDialog(null, "Compra modificado correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró un producto con ese código.");
            }

        } catch (SQLException e) {
            if (e.getMessage().toLowerCase().contains("command denied")) {
                JOptionPane.showMessageDialog(null, "No tiene permisos para modificar.");
            } else if (e.getMessage().toLowerCase().contains("incorrect date")) {
                JOptionPane.showMessageDialog(null, "Error: Formato de fecha incorrecto. Use el formato yyyy-MM-dd.");
            } else {
                JOptionPane.showMessageDialog(null, "Error al modificar: " + e);
            }
        }
    }

    //Método para mostrar la información de la tabla
    public List<Compra> Listar() {
        List<Compra> lista = new ArrayList<>();
        String sql = "select * from compra";

        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);

            ps = (PreparedStatement) con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Compra com = new Compra();
                com.setIdCompra(rs.getInt("idCompra"));
                com.setFecha(rs.getString("fecha"));
                com.setCantidad(rs.getInt("cantidad"));
                com.setTotal(rs.getFloat("total"));
                com.setIdProducto(rs.getInt("idProducto"));
                com.setIdCliente(rs.getInt("idCliente"));
                com.setIdEmpleado(rs.getInt("idEmpleado"));

                lista.add(com);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al listar productos: " + e.getMessage());
        }
        return lista;
    }
}
