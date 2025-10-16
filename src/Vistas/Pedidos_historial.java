package Vistas;

import Controladores.ControlPedidos;
import Modelados.Pedido;
import java.util.List;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;

public class Pedidos_historial extends javax.swing.JPanel {
    DefaultTableModel modeloPedido = new DefaultTableModel();
    ControlPedidos co = new ControlPedidos();

    public Pedidos_historial() {
        initComponents();
         limpiartabla();
        listarPedidos();
    }
    
    // Llena la tabla con los datos de los pedidos inactivos obtenidos desde la base de datos
    private void listarPedidos() {
        List<Pedido> lista = co.Listareli();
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

    //Método para borrar las filas de la tabla
    final void limpiartabla() {
        int filas = modeloPedido.getRowCount();
        for (int i = filas - 1; i >= 0; i--) {
            modeloPedido.removeRow(i);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblPedidos = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();

        setPreferredSize(new java.awt.Dimension(933, 569));

        tblPedidos.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));
        tblPedidos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Descripción", "Fecha", "Cantidad", "Empleado", "Proveedor", "Producto"
            }
        ));
        jScrollPane1.setViewportView(tblPedidos);

        jLabel1.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel1.setText("Historial de Pedidos");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(86, 86, 86)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 744, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addContainerGap(103, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(61, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblPedidos;
    // End of variables declaration//GEN-END:variables
}
