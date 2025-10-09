package Inventario;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class DBconexion {

    // Driver para la conectividad
    private static String DRIVER = "com.mysql.jdbc.Driver";
    //conexión a la base de datos inventario
    private static String URL = "jdbc:mysql://localhost:3306/inventario?useSSL=false&noAccessToProcedureBodies=true";

    static {
        try {
            // carga el driver
            Class.forName(DRIVER);
        } catch (Exception e) {
            //Mensaje si falla la conexión
            JOptionPane.showMessageDialog(null, "Error en el driver: " + e);
        }
    }

    //Método para retornar la conexion a la bd con el usuario y contraseña
    public Connection getConnection(String usuario, String password) {
        Connection con = null;
        try {
            con = DriverManager.getConnection(URL, usuario, password);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error de conexión: " + e);
        }
        return con;
    }
}
