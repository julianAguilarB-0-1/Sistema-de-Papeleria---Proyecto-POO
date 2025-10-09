package Controladores;

import com.mysql.jdbc.PreparedStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import java.sql.SQLException;
import Inventario.DBconexion;
import Modelados.Producto;
import java.util.List;
import java.util.ArrayList;
import Inventario.Sesion;
import com.mysql.jdbc.CallableStatement;

public class ControlProductos {

    Connection con;
    DBconexion conectar = new DBconexion();
    com.mysql.jdbc.PreparedStatement ps;
    ResultSet rs;

    //Método para insertar un producto
    public void entrada(String descripcion, float preciop, float preciov, int stock, String fecha, int idProveedor) {
        PreparedStatement ps;
        String sql;

        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);
            sql = "insert into producto(descripcion,preciop,preciov,stock,fecha,idProveedor) values (?,?,?,?,?,?);";
            ps = (PreparedStatement) con.prepareStatement(sql);
            ps.setString(1, descripcion);
            ps.setFloat(2, preciop);
            ps.setFloat(3, preciov);
            ps.setInt(4, stock);
            ps.setString(5, fecha);
            ps.setInt(6, idProveedor);
            ps.execute();
            JOptionPane.showMessageDialog(null, "Se han insertado los datos correctamente.");
        } catch (SQLException e) {
            if (e.getMessage().toLowerCase().contains("incorrect date")) {
                JOptionPane.showMessageDialog(null, "Error: Formato de fecha incorrecto. Use el formato yyyy-MM-dd.");
            } else if (e.getMessage().toLowerCase().contains("command denied")) {
                JOptionPane.showMessageDialog(null, "No tiene permisos para insertar.");
            } else {
                JOptionPane.showMessageDialog(null, "Error " + e);
            }
        }
    }

    //Método para modificar en la tabla
    public void modificarEntrada(int idProducto, String descripcion, float preciop, float preciov, int stock, String fecha, int idProveedor) {
        PreparedStatement ps;
        String sql;

        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);
            sql = "update producto set descripcion = ?, preciop = ?, preciov = ?, stock = ?, fecha = ?, idProveedor = ? WHERE idProducto = ?";
            ps = (PreparedStatement) con.prepareStatement(sql);
            ps.setString(1, descripcion);
            ps.setFloat(2, preciop);
            ps.setFloat(3, preciov);
            ps.setInt(4, stock);
            ps.setString(5, fecha);
            ps.setInt(6, idProveedor);
            ps.setInt(7, idProducto);
            int filas = ps.executeUpdate();
            if (filas > 0) {
                JOptionPane.showMessageDialog(null, "Producto modificado correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró un producto con ese código.");
            }

        } catch (SQLException e) {
            if (e.getMessage().toLowerCase().contains("incorrect date")) {
                JOptionPane.showMessageDialog(null, "Error: Formato de fecha incorrecto. Use el formato yyyy-MM-dd.");
            } else if (e.getMessage().toLowerCase().contains("command denied")) {
                JOptionPane.showMessageDialog(null, "No tiene permisos para modificar.");
            } else {
                JOptionPane.showMessageDialog(null, "Error al modificar: " + e);
            }
        }
    }

    //Método para desactivar un producto(cambiar a estado=0)
    public void eliminarProducto(int codigop) {
        PreparedStatement ps;
        ResultSet rs;
        String sqlConsulta = "select stock from producto where idProducto = ?";
        String sqlEliminar = "update producto set estado = 0 where idProducto = ?";

        try (Connection con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass)) {

            ps = (PreparedStatement) con.prepareStatement(sqlConsulta);
            ps.setInt(1, codigop);
            rs = ps.executeQuery();

            if (rs.next()) {
                int stock = rs.getInt("stock");
                if (stock == 0) {
                    ps = (PreparedStatement) con.prepareStatement(sqlEliminar);
                    ps.setInt(1, codigop);
                    int filas = ps.executeUpdate();

                    if (filas > 0) {
                        JOptionPane.showMessageDialog(null, "Producto desactivado correctamente.");
                    } else {
                        JOptionPane.showMessageDialog(null, "No se encontró producto con ese código.");
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "No se puede eliminar. El producto aún tiene stock de " + stock + ".");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Producto no encontrado.");
            }
        } catch (SQLException e) {
            if (e.getMessage().toLowerCase().contains("command denied")) {
                JOptionPane.showMessageDialog(null, "No tiene permisos para eliminar.");
            } else {
                JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.getMessage());
            }
        }
    }

    //Método para mostrar productos activos(estado=1)
    public List<Producto> Listar() {
        List<Producto> lista = new ArrayList<>();
        String sql = "select * from producto where estado = 1";

        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);
            ps = (PreparedStatement) con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Producto pr = new Producto();
                pr.setIdProducto(rs.getInt("idProducto"));
                pr.setDescripcion(rs.getString("descripcion"));
                pr.setPreciop(rs.getFloat("preciop"));
                pr.setPreciov(rs.getFloat("preciov"));
                pr.setStock(rs.getInt("stock"));
                pr.setFecha(rs.getString("fecha"));
                pr.setIdProveedor(rs.getInt("idProveedor"));

                lista.add(pr);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al listar productos: " + e.getMessage());
        }

        return lista;
    }

    //Método para mostrar productos inactivos(estado=0)
    public List<Producto> Listareli() {
        List<Producto> listaeli = new ArrayList<>();
        String sql = "select * from producto where estado = 0";

        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);
            ps = (PreparedStatement) con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Producto pr = new Producto();
                pr.setIdProducto(rs.getInt("idProducto"));
                pr.setDescripcion(rs.getString("descripcion"));
                pr.setPreciop(rs.getFloat("preciop"));
                pr.setPreciov(rs.getFloat("preciov"));
                pr.setStock(rs.getInt("stock"));
                pr.setFecha(rs.getString("fecha"));
                pr.setIdProveedor(rs.getInt("idProveedor"));

                listaeli.add(pr);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al listar productos eliminados: " + e.getMessage());
        }

        return listaeli;
    }

    //Método que manda a llamar el procedimiento almacenado para agregar stock
    public void actualizarStock(int n_stock, int id_producto) {
        CallableStatement cs;
        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass); // Tu conexión normal

            cs = (CallableStatement) con.prepareCall("{call actualizarStock(?, ?)}");
            cs.setInt(1, n_stock);
            cs.setInt(2, id_producto);

            cs.execute();
            JOptionPane.showMessageDialog(null, "Stock actualizado con procedimiento.");
        } catch (SQLException e) {
            if (e.getMessage().toLowerCase().contains("command denied")) {
                JOptionPane.showMessageDialog(null, "No tiene permisos para actualizar stock.");
            } else {
                JOptionPane.showMessageDialog(null, "Error al ejecutar procedimiento: " + e.getMessage());
            }
        }
    }

    //Método para dar stock al reactivar un producto
    public void regresarProductoConStock(int idProducto, int nuevoStock) {
        PreparedStatement ps;
        String sql = "update producto set estado = 1, stock = ? where idProducto = ?";

        try (Connection con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass)) {
            ps = (PreparedStatement) con.prepareStatement(sql);
            ps.setInt(1, nuevoStock);
            ps.setInt(2, idProducto);

            int filas = ps.executeUpdate();
            if (filas > 0) {
                JOptionPane.showMessageDialog(null, "Producto reactivado y stock actualizado correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró producto con ese código.");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al reactivar producto: " + e.getMessage());
        }
    }
}
