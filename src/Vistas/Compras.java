package Vistas;

import Controladores.ControlCompras;
import Modelados.Compra;
import com.mysql.jdbc.Connection;
import com.mysql.jdbc.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import Inventario.DBconexion;
import Inventario.Sesion;

public class Compras extends javax.swing.JPanel {

    DefaultTableModel modeloCompra = new DefaultTableModel();
    ControlCompras co = new ControlCompras();

    public Compras() {
        initComponents();
        cargarProductos();
        cargarClientes();
        cargarEmpleados();
        limpiartabla();
        listarProducto();
    }

    // Llena la tabla con los datos de los productos obtenidos desde la base de datos
    private void listarProducto() {
        List<Compra> lista = co.Listar();
        modeloCompra = (DefaultTableModel) tblcompra.getModel();
        Object[] ob = new Object[7];

        for (int i = 0; i < lista.size(); i++) {
            ob[0] = lista.get(i).getIdCompra();
            ob[1] = lista.get(i).getFecha();
            ob[2] = lista.get(i).getCantidad();
            ob[3] = lista.get(i).getTotal();
            ob[4] = lista.get(i).getIdProducto();
            ob[5] = lista.get(i).getIdCliente();
            ob[6] = lista.get(i).getIdEmpleado();
            modeloCompra.addRow(ob);
        }
        tblcompra.setModel(modeloCompra);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblcompra = new javax.swing.JTable();
        btnAgregar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtid = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtfecha = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtcantidad = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txttotal = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        comboProducto = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        comboCliente = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        comboEmpleado = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(204, 204, 204));
        setPreferredSize(new java.awt.Dimension(933, 569));

        tblcompra.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Fecha", "Cantidad", "Total", "Producto", "Cliente", "Empleado"
            }
        ));
        tblcompra.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        tblcompra.setColumnSelectionAllowed(false);
        jScrollPane1.setViewportView(tblcompra);

        btnAgregar.setBackground(new java.awt.Color(14, 48, 124));
        btnAgregar.setFont(new java.awt.Font("Sans Serif Collection", 1, 14)); // NOI18N
        btnAgregar.setForeground(new java.awt.Color(255, 255, 255));
        btnAgregar.setText("Agregar");
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });

        btnModificar.setBackground(new java.awt.Color(14, 48, 124));
        btnModificar.setFont(new java.awt.Font("Sans Serif Collection", 1, 14)); // NOI18N
        btnModificar.setForeground(new java.awt.Color(255, 255, 255));
        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel1.setText("Código");

        jLabel3.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel3.setText("Fecha(yyyy-mm-dd)");

        jLabel4.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel4.setText("Cantidad");

        jLabel5.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel5.setText("Total");

        jLabel6.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel6.setText("Código Producto");

        comboProducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboProductoActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel7.setText("Código Cliente");

        jLabel8.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel8.setText("Codigo Empleado");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(comboProducto, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(jLabel1)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 47, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtid)
                            .addComponent(txtfecha)
                            .addComponent(txtcantidad)
                            .addComponent(txttotal, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(64, 64, 64))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(jLabel7)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(comboCliente, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(comboEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtid, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtfecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtcantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txttotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(comboProducto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(comboCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(comboEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel2.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel2.setText("Registro Compra");

        jLabel9.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel9.setText("Informacion de las Compras");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 506, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(81, 81, 81)
                .addComponent(btnModificar)
                .addGap(115, 115, 115))
            .addGroup(layout.createSequentialGroup()
                .addGap(125, 125, 125)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel9)
                .addGap(159, 159, 159))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 396, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(jLabel2)
                        .addGap(30, 30, 30)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(59, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        boolean agregar = true;
        String mensaje = "";

        String sid = txtid.getText().trim();
        String sfecha = txtfecha.getText().trim();
        String scantidad = txtcantidad.getText().trim();
        String stotal = txttotal.getText().trim();

        if (sid.isEmpty()) {

        } else {
            agregar = false;
            mensaje += "El cuadro de id debe estar vacio\n";
        }

        if (sfecha.isEmpty()) {
            agregar = false;
            mensaje += "Ingrese la fecha.\n";
        }
        if (scantidad.isEmpty() || !scantidad.matches("\\d+")) {
            agregar = false;
            mensaje += "Ingrese la cantidad.\n";
        }
        if (stotal.isEmpty() || !stotal.matches("\\d+")) {
            agregar = false;
            mensaje += "Ingrese el total.\n";
        }
        if (comboProducto.getSelectedItem() == null) {
            agregar = false;
            mensaje += "Seleccione un producto.\n";
        }
        if (comboCliente.getSelectedItem() == null) {
            agregar = false;
            mensaje += "Seleccione un cliente.\n";
        }
        if (comboEmpleado.getSelectedItem() == null) {
            agregar = false;
            mensaje += "Seleccione un empleado.\n";
        }

        if (agregar) {
            try {
                int cantidad = Integer.parseInt(scantidad);
                float total = Float.parseFloat(stotal);

                int idProducto = Integer.parseInt(comboProducto.getSelectedItem().toString().split(" - ")[0]);
                int idCliente = Integer.parseInt(comboCliente.getSelectedItem().toString().split(" - ")[0]);
                int idEmpleado = Integer.parseInt(comboEmpleado.getSelectedItem().toString().split(" - ")[0]);

                ControlCompras control = new ControlCompras();
                control.salida(sfecha, cantidad, total, idProducto, idCliente, idEmpleado);
                txtfecha.setText("");
                txtcantidad.setText("");
                txttotal.setText("");
                //Llamada a los metodos para actualizar la tabla
                limpiartabla();
                listarProducto();
                //Llamada a los metodos para llenar las combo box
                cargarProductos();
                cargarClientes();
                cargarEmpleados();
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: cantidad o total con formato incorrecto.");
            }
        } else {
            JOptionPane.showMessageDialog(null, mensaje);
        }
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed

        String sidCompra = txtid.getText().trim();
        String sfecha = txtfecha.getText().trim();
        String scantidad = txtcantidad.getText().trim();
        String stotal = txttotal.getText().trim();

        String mensaje = "";
        boolean modificar = true;

        if (sidCompra.isEmpty() || !sidCompra.matches("\\d+")) {
            modificar = false;
            mensaje += "El ID de la compra es obligatorio.\n";
        }
        if (sfecha.isEmpty()) {
            modificar = false;
            mensaje += "Ingrese la fecha.\n";
        }
        if (scantidad.isEmpty() || !scantidad.matches("\\d+")) {
            modificar = false;
            mensaje += "Ingrese la cantidad.\n";
        }
        if (stotal.isEmpty() || !stotal.matches("\\d+")) {
            modificar = false;
            mensaje += "Ingrese el total.\n";
        }

        if (!modificar) {
            JOptionPane.showMessageDialog(null, mensaje);
            return;
        }

        try {
            int idCompra = Integer.parseInt(sidCompra);
            int cantidad = Integer.parseInt(scantidad);
            float total = Float.parseFloat(stotal);
            String fecha = sfecha;

            int idProducto = Integer.parseInt(comboProducto.getSelectedItem().toString().split(" - ")[0]);
            int idCliente = Integer.parseInt(comboCliente.getSelectedItem().toString().split(" - ")[0]);
            int idEmpleado = Integer.parseInt(comboEmpleado.getSelectedItem().toString().split(" - ")[0]);

            ControlCompras control = new ControlCompras();
            control.modificarSalida(idCompra, fecha, cantidad, total, idProducto, idCliente, idEmpleado);

            txtid.setText("");
            txtfecha.setText("");
            txtcantidad.setText("");
            txttotal.setText("");
            //Llamada a los metodos para actualizar la tabla
            limpiartabla();
            listarProducto();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: verifica que los campos numéricos tengan el formato correcto.\n" + e.getMessage());
        }
    }//GEN-LAST:event_btnModificarActionPerformed

    private void comboProductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboProductoActionPerformed

    }//GEN-LAST:event_comboProductoActionPerformed

    //Metodo que carga los datos de productos en la combo box
    private void cargarProductos() {
        try {
            Connection con = (Connection) new DBconexion().getConnection(Sesion.dbUser, Sesion.dbPass);
            String sql = "SELECT idProducto, descripcion,preciov,stock FROM producto where estado=1 and stock>0";
            PreparedStatement ps = (PreparedStatement) con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            comboProducto.removeAllItems();

            while (rs.next()) {
                int idProducto = rs.getInt("idProducto");
                String descripcion = rs.getString("descripcion");
                Float preciov = rs.getFloat("preciov");
                int stock = rs.getInt("stock");
                comboProducto.addItem(idProducto + " - " + descripcion + " - Precio: $" + preciov + " - Stock: " + stock);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar productos: " + e.getMessage());
        }
    }

    //Metodo que carga los datos de clientes en la combo box
    private void cargarClientes() {
        try {
            Connection con = (Connection) new DBconexion().getConnection(Sesion.dbUser, Sesion.dbPass);
            String sql = "SELECT idCliente, nombre FROM cliente";
            PreparedStatement ps = (PreparedStatement) con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            comboCliente.removeAllItems();

            while (rs.next()) {
                int id = rs.getInt("idCliente");
                String nombre = rs.getString("nombre");
                comboCliente.addItem(id + " - " + nombre);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar productos: " + e.getMessage());
        }
    }

    //Metodo que carga los datos de empleados en la combo box
    private void cargarEmpleados() {
        try {
            Connection con = (Connection) new DBconexion().getConnection(Sesion.dbUser, Sesion.dbPass);
            String sql = "select * from inventario.vista_empleado_ligera";
            PreparedStatement ps = (PreparedStatement) con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            comboEmpleado.removeAllItems();

            while (rs.next()) {
                int id = rs.getInt("idEmpleado");
                String nombre = rs.getString("nombre");
                comboEmpleado.addItem(id + " - " + nombre);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar productos: " + e.getMessage());
        }
    }

    //Método para borrar las filas de la tabla
    final void limpiartabla() {
        int filas = modeloCompra.getRowCount();
        for (int i = filas - 1; i >= 0; i--) {
            modeloCompra.removeRow(i);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JComboBox<String> comboCliente;
    private javax.swing.JComboBox<String> comboEmpleado;
    private javax.swing.JComboBox<String> comboProducto;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblcompra;
    private javax.swing.JTextField txtcantidad;
    private javax.swing.JTextField txtfecha;
    private javax.swing.JTextField txtid;
    private javax.swing.JTextField txttotal;
    // End of variables declaration//GEN-END:variables
}
