package Vistas;

import Controladores.ControlProductos;
import Modelados.Producto;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Productos_baja extends javax.swing.JPanel {

    DefaultTableModel modeloProducto = new DefaultTableModel();
    ControlProductos co = new ControlProductos();

    public Productos_baja() {
        initComponents();
        limpiartabla();
        listarProductoEliminados();
    }
   
    // Llena la tabla con los datos de los productos inactivos obtenidos desde la base de datos
    private void listarProductoEliminados() {
        List<Producto> lista = co.Listareli();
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

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        btnregresar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblproductos = new javax.swing.JTable();

        setBackground(new java.awt.Color(204, 204, 204));
        setPreferredSize(new java.awt.Dimension(933, 569));

        jLabel1.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel1.setText("Productos Eliminados");

        btnregresar.setBackground(new java.awt.Color(14, 48, 124));
        btnregresar.setFont(new java.awt.Font("Sans Serif Collection", 1, 14)); // NOI18N
        btnregresar.setForeground(new java.awt.Color(255, 255, 255));
        btnregresar.setText("Activar Producto");
        btnregresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnregresarActionPerformed(evt);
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
        tblproductos.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_INTERVAL_SELECTION);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel1)
                        .addGap(520, 520, 520)
                        .addComponent(btnregresar))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(45, 45, 45)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 836, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(52, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel1)
                    .addComponent(btnregresar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(59, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnregresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnregresarActionPerformed
        String codigoText = JOptionPane.showInputDialog("Ingrese el código del producto a regresar:");

        if (codigoText == null || codigoText.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Operación cancelada o código vacío.");
            return;
        }

        try {
            int idProducto = Integer.parseInt(codigoText.trim());

            int confirm = JOptionPane.showConfirmDialog(null,
                    "¿Seguro que deseas regresar el producto con código: " + idProducto + "?",
                    "Confirmar",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                ControlProductos control = new ControlProductos();

                String stockText = JOptionPane.showInputDialog("Ingrese el nuevo stock para el producto:");

                if (stockText == null || stockText.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Stock no ingresado. Operación cancelada.");
                    return;
                }

                try {
                    int nuevoStock = Integer.parseInt(stockText.trim());
                    if (nuevoStock < 0) {
                        JOptionPane.showMessageDialog(null, "El stock no puede ser negativo.");
                        return;
                    }

                    control.regresarProductoConStock(idProducto, nuevoStock);

                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Stock inválido. Debe ser un número.");
                    return;
                }
            }

            limpiartabla();
            listarProductoEliminados();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El código debe ser un número válido.");
        }
    }//GEN-LAST:event_btnregresarActionPerformed

    //Método para borrar las filas de la tabla
    final void limpiartabla() {
        int filas = modeloProducto.getRowCount();
        for (int i = filas - 1; i >= 0; i--) {
            modeloProducto.removeRow(i);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnregresar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblproductos;
    // End of variables declaration//GEN-END:variables
}
