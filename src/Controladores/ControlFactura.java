package Controladores;

import Modelados.Factura;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import Inventario.DBconexion;
import Inventario.Sesion;

public class ControlFactura {

    Connection con;
    DBconexion conectar = new DBconexion();
    PreparedStatement ps;
    ResultSet rs;

    //Método para mostrar la información de la tabla
    public List<Factura> Listar() {
        List<Factura> lista = new ArrayList<>();
        String sql = """
            select f.idFactura, f.fecha, f.total,
                   p.descripcion AS producto,
                   e.nombre AS empleado from factura f
                   join producto p on f.idProducto = p.idProducto
                   join empleado e on f.idEmpleado = e.idEmpleado """;
        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Factura f = new Factura();
                f.setIdFactura(rs.getInt("idFactura"));
                f.setFecha(rs.getString("fecha"));
                f.setTotal(rs.getFloat("total"));
                f.setProducto(rs.getString("producto"));
                f.setEmpleado(rs.getString("empleado"));
                lista.add(f);
            }
        } catch (SQLException e) {
            if (e.getMessage().toLowerCase().contains("command denied")) {
                JOptionPane.showMessageDialog(null, "No tiene permisos para acceder a esta información.\nContacte al administrador.");
            } else {
                JOptionPane.showMessageDialog(null, "Error al cargar factura: " + e.getMessage());
            }
        }
        return lista;
    }
}
