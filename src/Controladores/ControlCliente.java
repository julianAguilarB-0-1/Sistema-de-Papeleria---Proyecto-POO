package Controladores;

import Inventario.DBconexion;
import Inventario.Sesion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import Modelados.Cliente;

//Clase con los métodos de la tabla cliente
public class ControlCliente {

    Connection con;
    DBconexion conectar = new DBconexion();
    PreparedStatement ps;
    ResultSet rs;

    //Método para insertar en la tabla de cliente
    public void insertarCliente(String nombre) {
        String sql = "insert into cliente(nombre) VALUES (?)";

        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);
            ps = con.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.execute();
            JOptionPane.showMessageDialog(null, "Se han insertado los datos.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e);
        }
    }

    //metodo para modificar algo en la tabla
    public void modificarCliente(int idCliente, String nombre) {
        String sql = "update cliente set nombre = ? where idCliente = ?";
        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);
            ps = con.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setInt(2, idCliente);
            int filas = ps.executeUpdate();

            if (filas > 0) {
                JOptionPane.showMessageDialog(null, "Cliente modificado correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró el cliente.");
            }
        } catch (SQLException e) {
            if (e.getMessage().toLowerCase().contains("command denied")) {
                JOptionPane.showMessageDialog(null, "No tiene permisos para insertar.");
            } else {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }
        }
    }

    //Método para mostrar la informacion de la tabla
    public List<Cliente> Listar() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM cliente";

        try {
            con = conectar.getConnection(Sesion.dbUser, Sesion.dbPass);
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Cliente c = new Cliente();
                c.setIdCliente(rs.getInt(1));
                c.setNombre(rs.getString(2));
                lista.add(c);
            }
        } catch (SQLException e) {
            if (e.getMessage().toLowerCase().contains("command denied")) {
                JOptionPane.showMessageDialog(null, "No tiene permisos para acceder a esta información.\nContacte al administrador.");
            } else {
                JOptionPane.showMessageDialog(null, "Error al cargar clientes: " + e.getMessage());
            }
        }
        //comentario
        return lista;
    }
}
