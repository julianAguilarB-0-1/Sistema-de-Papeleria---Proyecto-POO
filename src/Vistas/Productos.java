package Vistas;

import Controladores.ControlProductos;
import java.util.List;
import Modelados.Producto;
import java.sql.ResultSet;
import com.mysql.jdbc.Connection;
import java.sql.SQLException;
import com.mysql.jdbc.PreparedStatement;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;
import Inventario.DBconexion;
import Inventario.Sesion;

public class Productos extends javax.swing.JPanel {

    MenuPrincipal meme;
    JPanel panel;
    DefaultTableModel modeloProducto = new DefaultTableModel();
    ControlProductos co = new ControlProductos();

    public Productos(MenuPrincipal menu) {
        initComponents();
        limpiartabla();
        this.meme = menu;
        this.panel = meme.getContenedor();
        cargarProveedores();
        listarProducto();
    }

    // Llena la tabla con los datos de los productos obtenidos desde la base de datos
    private void listarProducto() {
        List<Producto> lista = co.Listar();
        modeloProducto = (DefaultTableModel) tblproductos.getModel();
        Object[] ob = new Object[7];
        for (int i = 0; i < lista.size(); i++) {
            ob[0] = lista.get(i).getIdProducto();
            ob[1] = lista.get(i).getDescripcion();
            ob[2] = lista.get(i).getPreciop();
            ob[3] = lista.get(i).getPreciov();
            ob[4] = lista.get(i).getStock();
            ob[5] = lista.get(i).getFecha();
            ob[6] = lista.get(i).getIdProveedor();
            modeloProducto.addRow(ob);
        }
        tblproductos.setModel(modeloProducto);
    }

    private void cargarProveedores() {
        try {
            Connection con = (Connection) new DBconexion().getConnection(Sesion.dbUser, Sesion.dbPass);
            String sql = "SELECT idProveedor, nombre FROM proveedor WHERE estado = 1";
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

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnAgregar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblproductos = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        btnEliminados = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        idProducto = new javax.swing.JLabel();
        txtidproducto = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtdesc = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtpreciop = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtpreciov = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtstock = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtfecha = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        comboProveedor = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        btnStock = new javax.swing.JButton();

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

        btnModificar.setBackground(new java.awt.Color(14, 48, 124));
        btnModificar.setFont(new java.awt.Font("Sans Serif Collection", 1, 14)); // NOI18N
        btnModificar.setForeground(new java.awt.Color(255, 255, 255));
        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });

        btnEliminar.setBackground(new java.awt.Color(14, 48, 124));
        btnEliminar.setFont(new java.awt.Font("Sans Serif Collection", 1, 14)); // NOI18N
        btnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        tblproductos.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        tblproductos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Descripción", "Precio Proveedor", "Precio Venta", "Stock", "Fecha", "Proveedor"
            }
        ));
        tblproductos.setColumnSelectionAllowed(true);
        tblproductos.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(tblproductos);
        tblproductos.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        jLabel7.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel7.setText("Información de Productos");

        btnEliminados.setText("Productos dados de baja");
        btnEliminados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminadosActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        idProducto.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        idProducto.setText("Código");

        txtidproducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtidproductoActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel4.setText("Descripción");

        jLabel2.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel2.setText("Precio Proveedor");

        jLabel3.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel3.setText("Precio Venta");

        jLabel5.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel5.setText("Stock");

        jLabel8.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel8.setText("Fecha (yyyy-mm-dd)");

        txtfecha.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtfechaActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel6.setText("Código Proveedor");

        comboProveedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboProveedorActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(comboProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 7, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(1, 1, 1)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(txtidproducto, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel3)
                                            .addComponent(jLabel2)
                                            .addComponent(jLabel5)
                                            .addComponent(jLabel8)
                                            .addComponent(jLabel6))
                                        .addGap(18, 18, 18)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtstock, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtfecha, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtpreciov, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtpreciop, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtdesc, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                            .addComponent(jLabel4)
                            .addComponent(idProducto))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(idProducto)
                    .addComponent(txtidproducto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtdesc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(17, 17, 17)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtpreciop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtpreciov, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtstock, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtfecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(comboProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
        );

        jLabel9.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel9.setText("Registro Producto");

        btnStock.setText("Actualizar Stock");
        btnStock.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnStockActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(544, Short.MAX_VALUE)
                .addComponent(jLabel7)
                .addGap(196, 196, 196))
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnEliminados)
                            .addComponent(btnStock))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnAgregar)
                        .addGap(73, 73, 73)
                        .addComponent(btnModificar)
                        .addGap(85, 85, 85)
                        .addComponent(btnEliminar)
                        .addGap(91, 91, 91))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1)
                        .addGap(17, 17, 17))))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(92, 92, 92)
                    .addComponent(jLabel9)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel7)
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                        .addGap(39, 39, 39))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnStock)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEliminados)
                        .addGap(28, 28, 28))))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(jLabel9)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed

        boolean agregar = true;
        String mensaje = "";

        String sidproducto = txtidproducto.getText().trim();
        String descripcion = txtdesc.getText().trim();
        String spreciop = txtpreciop.getText().trim();
        String spreciov = txtpreciov.getText().trim();
        String sstock = txtstock.getText().trim();
        String sfecha = txtfecha.getText().trim();

        if (sidproducto.isEmpty()) {

        } else {
            agregar = false;
            mensaje += "El cuadro de id debe estar vacio\n";
        }

        if (descripcion.isEmpty()) {
            agregar = false;
            mensaje += "Escriba la descripción.\n";
        }
        if (spreciop.isEmpty() || !spreciop.matches("\\d+")) {
            agregar = false;
            mensaje += "Escriba el precio del proveedor.\n";
        }
        if (spreciov.isEmpty() || !spreciov.matches("\\d+")) {
            agregar = false;
            mensaje += "Escriba el precio de venta.\n";
        }
        if (sstock.isEmpty() || !sstock.matches("\\d+")) {
            agregar = false;
            mensaje += "Ingrese el stock.\n";
        }
        if (sfecha.isEmpty()) {
            agregar = false;
            mensaje += "Ingrese la fecha.\n";
        }
        if (comboProveedor.getSelectedItem() == null) {
            agregar = false;
            mensaje += "Seleccione un proveedor.\n";
        }

        if (agregar) {
            try {
                float preciop = Float.parseFloat(spreciop);
                float preciov = Float.parseFloat(spreciov);
                int stock = Integer.parseInt(sstock);
                String seleccion = comboProveedor.getSelectedItem().toString();
                int idProveedor = Integer.parseInt(seleccion.split(" - ")[0]);

                ControlProductos control = new ControlProductos();
                control.entrada(descripcion, preciop, preciov, stock, sfecha, idProveedor);
                txtidproducto.setText("");
                txtdesc.setText("");
                txtpreciop.setText("");
                txtpreciov.setText("");
                txtstock.setText("");
                txtfecha.setText("");
                //Llamada a los metodos para actualizar la tabla
                limpiartabla();
                listarProducto();

            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(null, "Error en el formato de fecha. Use YYYY-MM-DD.");
            }
        } else {
            JOptionPane.showMessageDialog(null, mensaje);
        }

    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        String sidProducto = txtidproducto.getText().trim();
        String sdescripcion = txtdesc.getText().trim();
        String spreciop = txtpreciop.getText().trim();
        String spreciov = txtpreciov.getText().trim();
        String sstock = txtstock.getText().trim();
        String sfecha = txtfecha.getText().trim();

        String mensaje = "";
        boolean modificar = true;

        // Validaciones
        if (sidProducto.isEmpty() || !sidProducto.matches("\\d+")) {
            modificar = false;
            mensaje += "El ID del producto debe ser un número.\n";
        }
        if (sdescripcion.isEmpty()) {
            modificar = false;
            mensaje += "Escriba la descripción.\n";
        }
        if (spreciop.isEmpty() || !spreciop.matches("\\d+")) {
            modificar = false;
            mensaje += "Escriba el precio del proveedor.\n";
        }
        if (spreciov.isEmpty() || !spreciov.matches("\\d+")) {
            modificar = false;
            mensaje += "Escriba el precio de venta.\n";
        }
        if (sstock.isEmpty() || !sstock.matches("\\d+")) {
            modificar = false;
            mensaje += "Ingrese el stock.\n";
        }
        if (sfecha.isEmpty()) {
            modificar = false;
            mensaje += "Ingrese la fecha.\n";
        }
        if (comboProveedor.getSelectedItem() == null) {
            modificar = false;
            mensaje += "Seleccione un proveedor.\n";
        }

        if (!modificar) {
            JOptionPane.showMessageDialog(null, mensaje);
            return;
        }

        try {
            int idProducto = Integer.parseInt(sidProducto);
            float preciop = Float.parseFloat(spreciop);
            float preciov = Float.parseFloat(spreciov);
            int stock = Integer.parseInt(sstock);
            String descripcion = sdescripcion;
            String fecha = sfecha;
            String seleccion = comboProveedor.getSelectedItem().toString();
            int idProveedor = Integer.parseInt(seleccion.split(" - ")[0]);

            ControlProductos control = new ControlProductos();
            control.modificarEntrada(idProducto, descripcion, preciop, preciov, stock, fecha, idProveedor);
            //Llamada a los metodos para actualizar la tabla
            limpiartabla();
            listarProducto();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Formato numérico inválido.\n" + e.getMessage());
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, "Formato de fecha incorrecto. Use YYYY-MM-DD.");
        }
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        String codigoText = JOptionPane.showInputDialog("Ingrese el código del producto a eliminar:");

        if (codigoText == null || codigoText.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Operación cancelada o código vacío.");
            return;
        }

        try {
            int codigop = Integer.parseInt(codigoText.trim());

            int confirm = JOptionPane.showConfirmDialog(null,
                    "¿Seguro que deseas eliminar el producto con codigo: " + codigop + "?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                ControlProductos control = new ControlProductos();
                control.eliminarProducto(codigop);

                txtidproducto.setText("");
                txtpreciop.setText("");
                txtpreciov.setText("");
                txtdesc.setText("");
                txtstock.setText("");
                txtidproducto.setText("");
            }
            limpiartabla();
            listarProducto();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El código debe ser un numero válido.");
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void txtfechaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtfechaActionPerformed

    }//GEN-LAST:event_txtfechaActionPerformed

    private void btnEliminadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminadosActionPerformed
        Productos_baja p = new Productos_baja();
        p.setSize(933, 569);
        p.setLocation(0, 0);

        panel.removeAll();
        panel.add(p);
        panel.revalidate();
        panel.repaint();
    }//GEN-LAST:event_btnEliminadosActionPerformed

    private void comboProveedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboProveedorActionPerformed

    }//GEN-LAST:event_comboProveedorActionPerformed

    private void txtidproductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtidproductoActionPerformed

    }//GEN-LAST:event_txtidproductoActionPerformed

    private void btnStockActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStockActionPerformed
        //Método que recolecta los datos de cuadro de texto para el método que llama el procedimiento
        try {
            int cantidad = Integer.parseInt(txtstock.getText().trim());
            int idProducto = Integer.parseInt(txtidproducto.getText().trim());

            ControlProductos control = new ControlProductos();
            control.actualizarStock(cantidad, idProducto);
            txtstock.setText("");
            txtidproducto.setText("");
            //Llamada a los metodos para actualizar la tabla
            limpiartabla();
            listarProducto();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Verifica que cantidad e ID sean números.");
        }
    }//GEN-LAST:event_btnStockActionPerformed

    //Método para borrar las filas de la tabla
    final void limpiartabla() {
        int filas = modeloProducto.getRowCount();
        for (int i = filas - 1; i >= 0; i--) {
            modeloProducto.removeRow(i);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnEliminados;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnStock;
    private javax.swing.JComboBox<String> comboProveedor;
    private javax.swing.JLabel idProducto;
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
    private javax.swing.JTable tblproductos;
    private javax.swing.JTextField txtdesc;
    private javax.swing.JTextField txtfecha;
    private javax.swing.JTextField txtidproducto;
    private javax.swing.JTextField txtpreciop;
    private javax.swing.JTextField txtpreciov;
    private javax.swing.JTextField txtstock;
    // End of variables declaration//GEN-END:variables
}
