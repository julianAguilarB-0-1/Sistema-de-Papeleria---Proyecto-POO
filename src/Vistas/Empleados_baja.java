package Vistas;

import Controladores.ControlEmpleado;
import Modelados.Empleado;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Empleados_baja extends javax.swing.JPanel {

    DefaultTableModel modeloEmpleado = new DefaultTableModel();
    ControlEmpleado cu = new ControlEmpleado();

    public Empleados_baja() {
        initComponents();
        limpiartabla();
        listarEmpleado();
    }

    // Llena la tabla con los datos de los empleados inactivos obtenidos desde la base de datos
    private void listarEmpleado() {
        List<Empleado> lista = cu.Listareli();
        modeloEmpleado = (DefaultTableModel) tblEmpleados.getModel();
        Object[] ob = new Object[8];
        for (int i = 0; i < lista.size(); i++) {
            ob[0] = lista.get(i).getIdempleado();
            ob[1] = lista.get(i).getNombre();
            ob[2] = lista.get(i).getTelefono();
            ob[3] = lista.get(i).getCorreo();
            ob[4] = lista.get(i).getDireccion();
            ob[5] = lista.get(i).getNumSS();
            ob[6] = lista.get(i).getUsuario();
            ob[7] = lista.get(i).getPassword();
            modeloEmpleado.addRow(ob);
        }
        tblEmpleados.setModel(modeloEmpleado);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Regresar = new javax.swing.JButton();
        btnRegresar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblEmpleados = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();

        Regresar.setText("Activar Proveedor");
        Regresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RegresarActionPerformed(evt);
            }
        });

        setBackground(new java.awt.Color(204, 204, 204));
        setPreferredSize(new java.awt.Dimension(933, 569));

        btnRegresar.setBackground(new java.awt.Color(14, 48, 124));
        btnRegresar.setFont(new java.awt.Font("Sans Serif Collection", 1, 14)); // NOI18N
        btnRegresar.setForeground(new java.awt.Color(255, 255, 255));
        btnRegresar.setText("Activar Empleado");
        btnRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegresarActionPerformed(evt);
            }
        });

        tblEmpleados.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        tblEmpleados.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Nombre", "Correo", "Teléfono", "Dirección", "NumSS", "Usuario", "Contraseña"
            }
        ));
        jScrollPane1.setViewportView(tblEmpleados);

        jLabel1.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel1.setText("Empleados Inactivos");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap(121, Short.MAX_VALUE)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 676, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(93, 93, 93)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnRegresar)))
                .addGap(136, 136, 136))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegresar)
                    .addComponent(jLabel1))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 439, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(42, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void RegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RegresarActionPerformed

    }//GEN-LAST:event_RegresarActionPerformed

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
        String codigoText = JOptionPane.showInputDialog("Ingrese el codigo del empleado a regresar:");

        if (codigoText == null || codigoText.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Operacion cancelada o codigo vacio.");
            return;
        }

        try {
            int idEmpleado = Integer.parseInt(codigoText.trim());

            int confirm = JOptionPane.showConfirmDialog(null,
                    "¿Seguro que deseas regresar el empleado con codigo: " + idEmpleado + "?",
                    "Confirmar",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                ControlEmpleado control = new ControlEmpleado();
                control.regresarEmpleado(idEmpleado);

            }
            //Llamada a los metodos para actualizar la tabla
            limpiartabla();
            listarEmpleado();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El empleado debe ser un numero valido.");
        }
    }//GEN-LAST:event_btnRegresarActionPerformed

    //Método para borrar las filas de la tabla
    final void limpiartabla() {
        int filas = modeloEmpleado.getRowCount();
        for (int i = filas - 1; i >= 0; i--) {
            modeloEmpleado.removeRow(i);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Regresar;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblEmpleados;
    // End of variables declaration//GEN-END:variables
}
