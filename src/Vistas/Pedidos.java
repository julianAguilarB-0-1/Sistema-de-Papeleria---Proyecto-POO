package Vistas;

import Controladores.ControlPedidos;
import Modelados.Pedido;
import javax.swing.JOptionPane;
import com.mysql.jdbc.Connection;
import com.mysql.jdbc.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import Inventario.DBconexion;
import Inventario.Sesion;
import javax.swing.JPanel;

public class Pedidos extends javax.swing.JPanel {
    MenuPrincipal meme;
    JPanel panel;

    DefaultTableModel modeloPedido = new DefaultTableModel();
    ControlPedidos co = new ControlPedidos();
    

    public Pedidos(MenuPrincipal menu) {
        this.meme = menu;
        this.panel = meme.getContenedor();
        initComponents();
        cargarProductos();
        cargarEmpleados();
        cargarProveedores();
        limpiartabla();
        listarPedido();
    }

    // Llena la tabla con los datos de los pedidos obtenidos desde la base de datos
    private void listarPedido() {
        List<Pedido> lista = co.Listar();
        modeloPedido = (DefaultTableModel) tblPedidos.getModel();
        Object[] ob = new Object[7];
        for (int i = 0; i < lista.size(); i++) {
            ob[0] = lista.get(i).getIdPedido();
            ob[1] = lista.get(i).getDescripcion();
            ob[2] = lista.get(i).getFecha();
            ob[3] = lista.get(i).getCantidad();
            ob[4] = lista.get(i).getIdEmpleado();
            ob[5] = lista.get(i).getIdProveedor();
            ob[6] = lista.get(i).getIdProducto();
            modeloPedido.addRow(ob);
        }
        tblPedidos.setModel(modeloPedido);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnAgregar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPedidos = new javax.swing.JTable();
        jLabel8 = new javax.swing.JLabel();
        btnModificar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        comboProveedor = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        comboEmpleado = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        txtidpedido = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtdesc = new javax.swing.JTextField();
        comboProducto = new javax.swing.JComboBox<>();
        txtfecha = new javax.swing.JTextField();
        txtcantidad = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        btnHistorial = new javax.swing.JButton();

        setBackground(new java.awt.Color(204, 204, 204));
        setPreferredSize(new java.awt.Dimension(933, 569));

        btnAgregar.setBackground(new java.awt.Color(14, 48, 124));
        btnAgregar.setFont(new java.awt.Font("Sans Serif Collection", 1, 14)); // NOI18N
        btnAgregar.setForeground(new java.awt.Color(255, 255, 255));
        btnAgregar.setText("Agregar");
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });

        tblPedidos.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        tblPedidos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Descripción", "Fecha", "Cantidad", "Empleado", "Proveedor", "Producto"
            }
        ));
        jScrollPane1.setViewportView(tblPedidos);

        jLabel8.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel8.setText("Registro Pedido");

        btnModificar.setBackground(new java.awt.Color(14, 48, 124));
        btnModificar.setFont(new java.awt.Font("Sans Serif Collection", 1, 14)); // NOI18N
        btnModificar.setForeground(new java.awt.Color(255, 255, 255));
        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });

        btnLimpiar.setBackground(new java.awt.Color(14, 48, 124));
        btnLimpiar.setFont(new java.awt.Font("Sans Serif Collection", 1, 14)); // NOI18N
        btnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel2.setText("Fecha (yyyy-mm-dd)");

        jLabel6.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel6.setText("Código Proveedor");

        jLabel1.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel1.setText("Código");

        jLabel4.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel4.setText("Cantidad");

        jLabel7.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel7.setText("Código Producto");

        jLabel5.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel5.setText("Código Empleado");

        jLabel3.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel3.setText("Descripción");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(comboProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 358, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(comboProveedor, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel2)
                                .addComponent(jLabel4))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtcantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtdesc, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtfecha, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtidpedido, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(comboEmpleado, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtidpedido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtfecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtdesc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtcantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(comboEmpleado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(comboProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(comboProducto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel9.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel9.setText("Informacion de Pedidos");

        btnHistorial.setText("Historial");
        btnHistorial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHistorialActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(110, 110, 110)
                                .addComponent(jLabel8))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(25, 25, 25)
                                .addComponent(btnHistorial)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(btnAgregar)
                                .addGap(76, 76, 76)
                                .addComponent(btnModificar)
                                .addGap(79, 79, 79)
                                .addComponent(btnLimpiar)
                                .addGap(84, 84, 84))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel9)
                                .addGap(232, 232, 232))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 507, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(19, 19, 19))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jLabel9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnHistorial)))
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        boolean agregar = true;
        String mensaje = "";
        
        String sid=txtidpedido.getText().trim();
        String fecha=txtfecha.getText().trim();
        String desc=txtdesc.getText().trim();
        String scantidad = txtcantidad.getText().trim();
            
        if (sid.isEmpty()) {

        } else {
            agregar = false;
            mensaje += "El cuadro de id debe estar vacio\n";
        }
        if (fecha.length() == 0) {
            agregar = false;
            mensaje += "Ingrese la fecha.\n";
        }
        if (desc.length() == 0) {
            agregar = false;
            mensaje += "Ingrese la descripción.\n";
        }
        if (scantidad.length() == 0 || !scantidad.matches("\\d+")) {
            agregar = false;
            mensaje += "La cantidad debe ser un valor númerico.\n";
        }
        
        if (!agregar) {
            JOptionPane.showMessageDialog(null, mensaje);
            return;
        }

        if(agregar){
            try{
            int cantidad= Integer.parseInt(scantidad);
            int idProducto = Integer.parseInt(comboProducto.getSelectedItem().toString().split(" - ")[0]);
            int idProveedor = Integer.parseInt(comboProveedor.getSelectedItem().toString().split(" - ")[0]);
            int idEmpleado = Integer.parseInt(comboEmpleado.getSelectedItem().toString().split(" - ")[0]);
            
            co.pedido(desc, fecha, cantidad, idEmpleado, idProducto, idProveedor);
            txtdesc.setText("");
            txtfecha.setText("");
            txtcantidad.setText("");
            //Llamada a los metodos para actualizar la tabla
            limpiartabla();
            listarPedido();
            //Llamada a los metodos para cargar las combo box
            cargarProductos();
            cargarProveedores();
            cargarEmpleados();}
            catch(NumberFormatException e){
           JOptionPane.showMessageDialog(null, "Error de formato en uno de los campos");
            }
        }
        
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnHistorialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHistorialActionPerformed
        Pedidos_historial p = new Pedidos_historial();
        p.setSize(933, 569);
        p.setLocation(0, 0);

        panel.removeAll();
        panel.add(p);
        panel.revalidate();
        panel.repaint();
    }//GEN-LAST:event_btnHistorialActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        co.limpiar();
        JOptionPane.showMessageDialog(null, "Completado");
        //Llamada a los metodos para actualizar la tabla
        limpiartabla();
        listarPedido();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        boolean modificar = true;
        String mensaje = "";

        String sidPedido = txtidpedido.getText().trim();
        String fecha = txtfecha.getText().trim();
        String desc = txtdesc.getText().trim();
        String scantidad = txtcantidad.getText().trim();

        if (sidPedido.isEmpty()) {
            modificar = false;
            mensaje += "El ID del pedido es obligatorio.\n";
        }
        if (fecha.length() == 0) {
            modificar = false;
            mensaje += "Ingrese la fecha.\n";
        }
        if (desc.length() == 0) {
            modificar = false;
            mensaje += "Ingrese la descripción.\n";
        }
        if (scantidad.length() == 0) {
            modificar = false;
            mensaje += "Ingrese la cantidad.\n";
        }

        if (!modificar) {
            JOptionPane.showMessageDialog(null, mensaje);
            return;
        }

        try {
            int idPedido = Integer.parseInt(sidPedido);
            int cantidad = Integer.parseInt(scantidad);
            int idProducto = Integer.parseInt(comboProducto.getSelectedItem().toString().split(" - ")[0]);
            int idProveedor = Integer.parseInt(comboProveedor.getSelectedItem().toString().split(" - ")[0]);
            int idEmpleado = Integer.parseInt(comboEmpleado.getSelectedItem().toString().split(" - ")[0]);

            co.modificarPedido(idPedido, desc, fecha, cantidad, idEmpleado, idProducto, idProveedor);

            txtidpedido.setText("");
            txtdesc.setText("");
            txtfecha.setText("");
            txtcantidad.setText("");
            //Llamada a los metodos para actualizar la tabla
            limpiartabla();
            listarPedido();
            //Llamada a los metodos para cargar las combo box
            cargarProductos();
            cargarProveedores();
            cargarEmpleados();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El ID y la cantidad deben ser números válidos.");
        }
    }//GEN-LAST:event_btnModificarActionPerformed

    //Método para cargar la combobox con los productos
    private void cargarProductos() {
        try {
            Connection con = (Connection) new DBconexion().getConnection(Sesion.dbUser, Sesion.dbPass);
            String sql = "select idProducto, descripcion,stock,idProveedor from producto where estado=1";
            PreparedStatement ps = (PreparedStatement) con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            comboProducto.removeAllItems();

            while (rs.next()) {
                int id = rs.getInt("idProducto");
                String descripcion = rs.getString("descripcion");
                int stock = rs.getInt("stock");
                int idProveedor = rs.getInt("idProveedor");
                comboProducto.addItem(id + " - " + descripcion + " - Stock: " + stock + " - Proveedor: " + idProveedor);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar productos: " + e.getMessage());
        }
    }

    //Método para cargar la combobox con los empleados
    private void cargarEmpleados() {
        try {
            Connection con = (Connection) new DBconexion().getConnection(Sesion.dbUser, Sesion.dbPass);
            String sql = "select * from inventario.vista_empleado_ligera;";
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

    //Método para cargar la combobox con los proveedores
    private void cargarProveedores() {
        try {
            Connection con = (Connection) new DBconexion().getConnection(Sesion.dbUser, Sesion.dbPass);
            String sql = "select idProveedor, nombre from proveedor where estado = 1";
            PreparedStatement ps = (PreparedStatement) con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            comboProveedor.removeAllItems();

            while (rs.next()) {
                int id = rs.getInt("idProveedor");
                String nombre = rs.getString("nombre");
                comboProveedor.addItem(id + " - " + nombre);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar proveedores: " + e.getMessage());
        }
    }

    //Método para borrar las filas de la tabla
    final void limpiartabla() {
        int filas = modeloPedido.getRowCount();
        for (int i = filas - 1; i >= 0; i--) {
            modeloPedido.removeRow(i);
        }
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnHistorial;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JComboBox<String> comboEmpleado;
    private javax.swing.JComboBox<String> comboProducto;
    private javax.swing.JComboBox<String> comboProveedor;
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
    private javax.swing.JTable tblPedidos;
    private javax.swing.JTextField txtcantidad;
    private javax.swing.JTextField txtdesc;
    private javax.swing.JTextField txtfecha;
    private javax.swing.JTextField txtidpedido;
    // End of variables declaration//GEN-END:variables
}
