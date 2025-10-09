package Vistas;

import Controladores.ControlProveedor;
import javax.swing.JOptionPane;
import Modelados.Proveedor;
import java.util.List;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;

public class Proveedores extends javax.swing.JPanel {

    MenuPrincipal meme;
    JPanel panel;

    DefaultTableModel modeloProveedor = new DefaultTableModel();
    ControlProveedor cu = new ControlProveedor();

    public Proveedores(MenuPrincipal menu) {
        initComponents();
        this.meme = menu;
        this.panel = meme.getContenedor();
        limpiartabla();
        listarProveedor();

    }

    // Llena la tabla con los datos de los proveedores obtenidos desde la base de datos
    private void listarProveedor() {
        List<Proveedor> lista = cu.Listar();
        modeloProveedor = (DefaultTableModel) tblproveedor.getModel();
        Object[] ob = new Object[8];
        for (int i = 0; i < lista.size(); i++) {
            ob[0] = lista.get(i).getIdProveedor();
            ob[1] = lista.get(i).getNombre_proveedor();
            ob[2] = lista.get(i).getRfc();
            ob[3] = lista.get(i).getCorreo();
            ob[4] = lista.get(i).getTelefono();
            ob[5] = lista.get(i).getDireccion();
            ob[6] = lista.get(i).getNombre_contacto();
            ob[7] = lista.get(i).getNum_contacto();
            modeloProveedor.addRow(ob);
        }
        tblproveedor.setModel(modeloProveedor);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblproveedor = new javax.swing.JTable();
        btnAgregar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btneliminados = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtID = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtRFC = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        txtNumC1 = new javax.swing.JLabel();
        txtTel = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtDireccion = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtNombreC = new javax.swing.JTextField();
        txtNumC = new javax.swing.JLabel();
        txtTelC = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(204, 204, 204));
        setPreferredSize(new java.awt.Dimension(933, 569));

        tblproveedor.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        tblproveedor.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Nombre", "RFC", "Correo", "Teléfono", "Dirección", "Nombre", "Teléfono"
            }
        ));
        jScrollPane1.setViewportView(tblproveedor);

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

        btneliminados.setText("Proveedores dados de baja");
        btneliminados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btneliminadosActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel1.setText("Código");

        txtID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIDActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel6.setText("RFC");

        jLabel2.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel2.setText("Nombre");

        jLabel3.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel3.setText("Correo");

        txtNumC1.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        txtNumC1.setText("Teléfono");

        txtTel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTelActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel5.setText("Dirección");

        jLabel8.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel8.setText("Información del contacto");

        jLabel7.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        jLabel7.setText("Nombre");

        txtNumC.setFont(new java.awt.Font("Consolas", 0, 12)); // NOI18N
        txtNumC.setText("Teléfono");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel7)
                                    .addComponent(txtNumC))
                                .addGap(30, 30, 30)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtNombreC, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtTelC, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel5))
                                .addGap(23, 23, 23)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtRFC, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jLabel8, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addContainerGap(20, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(txtNumC1)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(86, 86, 86)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtTel, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtRFC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNumC1)
                    .addComponent(txtTel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel8)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtNombreC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNumC)
                    .addComponent(txtTelC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(22, Short.MAX_VALUE))
        );

        jLabel4.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel4.setText("Registro de Proveedor");

        jLabel9.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel9.setText("Informacion de Proveedores");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnAgregar)
                .addGap(108, 108, 108)
                .addComponent(btnModificar)
                .addGap(81, 81, 81)
                .addComponent(btnEliminar)
                .addGap(91, 91, 91))
            .addGroup(layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btneliminados)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 640, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(29, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(64, 64, 64)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel9)
                .addGap(207, 207, 207))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel4)
                .addGap(18, 18, 18)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btneliminados)
                .addGap(21, 21, 21))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel9)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(42, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIDActionPerformed

    }//GEN-LAST:event_txtIDActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        boolean agregar = true;
        String mensaje = "";
        String sid = txtID.getText().trim();
        String rfc = txtRFC.getText();
        String correo = txtCorreo.getText();
        String telefono = txtTel.getText();
        String direccion = txtDireccion.getText();
        String nombre_proveedor = txtNombre.getText();
        String nombre_contacto = txtNombreC.getText();
        String num_contacto = txtTelC.getText();

        if (sid.isEmpty()) {

        } else {
            agregar = false;
            mensaje += "El cuadro de id debe estar vacio\n";
        }
        if (nombre_proveedor.length() == 0) {
            agregar = false;
            mensaje += "Escriba un nombre de proveedor.\n";
        }
        if (rfc.length() != 13) {
            agregar = false;
            mensaje += "El rfc debe contar con 13 caracteres.\n";
        }
        if (correo.length() == 0) {
            agregar = false;
            mensaje += "Escriba un correo válido..\n";
        }
        if (telefono.length() != 10 || !telefono.matches("\\d{10}")) {
            agregar = false;
            mensaje += "El teléfono debe tener 10 caracteres númericos.\n";
        }
        if (direccion.length() == 0) {
            agregar = false;
            mensaje += "Escriba una dirección.\n";
        }

        if (nombre_contacto.length() == 0) {
            agregar = false;
            mensaje += "Escriba el nombre del contacto\n";
        }
        if (num_contacto.length() != 10 || !num_contacto.matches("\\d{10}")) {
            agregar = false;
            mensaje += "El teléfono de contacto debe tener 10 caracteres númericos.\n";
        }

        if (agregar == true) {
            ControlProveedor control = new ControlProveedor();
            control.insertarProveedor(rfc, correo, telefono, direccion, nombre_proveedor, nombre_contacto, num_contacto);
            txtID.setText("");
            txtRFC.setText("");
            txtCorreo.setText("");
            txtTel.setText("");
            txtDireccion.setText("");
            txtNombre.setText("");
            txtNombreC.setText("");
            txtTelC.setText("");
            //Llamada a los metodos para actualizar la tabla
            limpiartabla();
            listarProveedor();
        } else {
            JOptionPane.showMessageDialog(null, mensaje);
        }
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        boolean modificar = true;
        String mensaje = "";

        String sidProveedor = txtID.getText().trim();
        String rfc = txtRFC.getText().trim();
        String correo = txtCorreo.getText().trim();
        String telefono = txtTel.getText().trim();
        String direccion = txtDireccion.getText().trim();
        String nombreProveedor = txtNombre.getText().trim();
        String nombreContacto = txtNombreC.getText().trim();
        String numContacto = txtTelC.getText().trim();

        if (sidProveedor.isEmpty() || !sidProveedor.matches("\\d+")) {
            modificar = false;
            mensaje += "El ID del proveedor es obligatorio.\n";
        }
        if (nombreProveedor.isEmpty()) {
            modificar = false;
            mensaje += "Escriba un nombre de proveedor.\n";
        }
        if (rfc.length() != 13) {
            modificar = false;
            mensaje += "El RFC debe tener exactamente 13 caracteres.\n";
        }
        if (correo.isEmpty()) {
            modificar = false;
            mensaje += "Escriba un correo válido.\n";
        }
        if (telefono.length() != 10 || !telefono.matches("\\d{10}")) {
            modificar = false;
            mensaje += "El teléfono debe tener 10 caracteres numéricos.\n";
        }
        if (direccion.isEmpty()) {
            modificar = false;
            mensaje += "Escriba una dirección.\n";
        }
        if (nombreContacto.isEmpty()) {
            modificar = false;
            mensaje += "Escriba el nombre del contacto.\n";
        }
        if (numContacto.length() != 10 || !numContacto.matches("\\d{10}")) {
            modificar = false;
            mensaje += "El teléfono de contacto debe tener 10 caracteres numéricos.\n";
        }

        if (!modificar) {
            JOptionPane.showMessageDialog(null, mensaje);
            return;
        }

        try {
            int idProveedor = Integer.parseInt(sidProveedor);
            ControlProveedor control = new ControlProveedor();
            boolean exito = control.modificarProveedor(idProveedor, rfc, correo, telefono, direccion, nombreProveedor, nombreContacto, numContacto);

            if (exito) {
                JOptionPane.showMessageDialog(null, "Proveedor modificado correctamente.");
                //Llamada a los metodos para actualizar la tabla
                limpiartabla();
                listarProveedor();
                txtID.setText("");
                txtRFC.setText("");
                txtCorreo.setText("");
                txtTel.setText("");
                txtDireccion.setText("");
                txtNombre.setText("");
                txtNombreC.setText("");
                txtTelC.setText("");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El ID debe ser un número válido.");
        }
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        String idTexto = JOptionPane.showInputDialog("Ingresa el ID del proveedor:");

        if (idTexto.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Por favor, ingrese el ID del proveedor.");
            return;
        }

        try {
            int idProveedor = Integer.parseInt(idTexto);
            int confirmacion = JOptionPane.showConfirmDialog(null,
                    "¿Estas seguro de que deseas eliminar al proveedor con ID  " + idProveedor + " ?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION);

            if (confirmacion == JOptionPane.YES_OPTION) {
                ControlProveedor control = new ControlProveedor();
                control.eliminarProveedor(idProveedor);
            }
            limpiartabla();
            listarProveedor();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El ID debe ser un número entero valido.");
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btneliminadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btneliminadosActionPerformed
        Proveedores_baja p = new Proveedores_baja();
        p.setSize(933, 569);
        p.setLocation(0, 0);

        panel.removeAll();
        panel.add(p);
        panel.revalidate();
        panel.repaint();
    }//GEN-LAST:event_btneliminadosActionPerformed

    private void txtTelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTelActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTelActionPerformed

    //Método para borrar las filas de la tabla
    final void limpiartabla() {
        int filas = modeloProveedor.getRowCount();
        for (int i = filas - 1; i >= 0; i--) {
            modeloProveedor.removeRow(i);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btneliminados;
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
    private javax.swing.JTable tblproveedor;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtID;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtNombreC;
    private javax.swing.JLabel txtNumC;
    private javax.swing.JLabel txtNumC1;
    private javax.swing.JTextField txtRFC;
    private javax.swing.JTextField txtTel;
    private javax.swing.JTextField txtTelC;
    // End of variables declaration//GEN-END:variables
}
