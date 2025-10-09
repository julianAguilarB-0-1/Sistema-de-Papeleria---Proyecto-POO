package Vistas;

import Controladores.ControlProveedor;
import Modelados.Proveedor;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Proveedores_baja extends javax.swing.JPanel {

    DefaultTableModel modeloProveedor = new DefaultTableModel();
    ControlProveedor cu = new ControlProveedor();

    public Proveedores_baja() {
        initComponents();
        limpiartabla();
        listarProveedor();
    }

    // Llena la tabla con los datos de los proveedores inactivos obtenidos desde la base de datos
    private void listarProveedor() {
        List<Proveedor> listaeli = cu.Listareli();
        modeloProveedor = (DefaultTableModel) tblproveedor.getModel();
        Object[] ob = new Object[8];
        for (int i = 0; i < listaeli.size(); i++) {
            ob[0] = listaeli.get(i).getIdProveedor();
            ob[1] = listaeli.get(i).getNombre_proveedor();
            ob[2] = listaeli.get(i).getDireccion();
            ob[3] = listaeli.get(i).getCorreo();
            ob[4] = listaeli.get(i).getTelefono();
            ob[5] = listaeli.get(i).getRfc();
            ob[6] = listaeli.get(i).getNombre_contacto();
            ob[7] = listaeli.get(i).getNum_contacto();
            modeloProveedor.addRow(ob);
        }
        tblproveedor.setModel(modeloProveedor);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        Regresar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblproveedor = new javax.swing.JTable();

        setBackground(new java.awt.Color(204, 204, 204));
        setPreferredSize(new java.awt.Dimension(933, 569));

        jLabel1.setBackground(new java.awt.Color(204, 204, 204));
        jLabel1.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel1.setText("Proveedores Eliminados");

        Regresar.setBackground(new java.awt.Color(14, 48, 124));
        Regresar.setFont(new java.awt.Font("Sans Serif Collection", 1, 14)); // NOI18N
        Regresar.setForeground(new java.awt.Color(255, 255, 255));
        Regresar.setText("Activar Proveedor");
        Regresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RegresarActionPerformed(evt);
            }
        });

        tblproveedor.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        tblproveedor.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Nombre", "RFC", "Correo", "Teléfono", "Dirección", "Nombre", "Teléfono"
            }
        ));
        jScrollPane1.setViewportView(tblproveedor);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(64, 64, 64)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(447, 447, 447)
                        .addComponent(Regresar))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 779, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(Regresar))
                .addGap(19, 19, 19)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void RegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RegresarActionPerformed
        String idTexto = JOptionPane.showInputDialog("Ingresa el ID del proveedor:");
        if (idTexto.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Por favor, ingrese el ID del proveedor.");
            return;
        }
        try {
            int idProveedor = Integer.parseInt(idTexto);
            int confirmacion = JOptionPane.showConfirmDialog(null,
                    "¿Estas seguro de que deseas regresar al proveedor con ID: " + idProveedor + "?",
                    "Confirmar",
                    JOptionPane.YES_NO_OPTION);

            if (confirmacion == JOptionPane.YES_OPTION) {
                ControlProveedor control = new ControlProveedor();
                control.regresarProveedor(idProveedor);
            }
            //Llamada a los metodos para actualizar la tabla
            limpiartabla();
            listarProveedor();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El ID debe ser un numero entero valido.");
        }
    }//GEN-LAST:event_RegresarActionPerformed

    //Método para borrar las filas de la tabla
    final void limpiartabla() {
        int filas = modeloProveedor.getRowCount();
        for (int i = filas - 1; i >= 0; i--) {
            modeloProveedor.removeRow(i);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Regresar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblproveedor;
    // End of variables declaration//GEN-END:variables
}
