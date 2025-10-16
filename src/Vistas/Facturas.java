package Vistas;

import Controladores.ControlFactura;
import Modelados.Factura;
import java.util.List;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;

public class Facturas extends javax.swing.JPanel {

    MenuPrincipal menu;
    JPanel panel;
    DefaultTableModel modeloFactura = new DefaultTableModel();
    ControlFactura control = new ControlFactura();

    public Facturas() {
        initComponents();
        limpiartabla();
        listarFacturas();
    }

    // Llena la tabla con los datos de la factura obtenidos desde la base de datos
    private void listarFacturas() {
        List<Factura> lista = control.Listar();
        modeloFactura = (DefaultTableModel) tablaFacturas.getModel();
        Object[] ob = new Object[5];

        for (Factura f : lista) {
            ob[0] = f.getIdFactura();
            ob[1] = f.getFecha();
            ob[2] = f.getTotal();
            ob[3] = f.getProducto();
            ob[4] = f.getEmpleado();
            modeloFactura.addRow(ob);
        }
        tablaFacturas.setModel(modeloFactura);
    }

    //Método para borrar las filas de la tabla
    final void limpiartabla() {
        int filas = modeloFactura.getRowCount();
        for (int i = filas - 1; i >= 0; i--) {
            modeloFactura.removeRow(i);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tablaFacturas = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(204, 204, 204));
        setPreferredSize(new java.awt.Dimension(933, 569));
        setRequestFocusEnabled(false);

        tablaFacturas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Fecha", "Total", "Producto", "Empleado"
            }
        ));
        jScrollPane1.setViewportView(tablaFacturas);

        jLabel1.setFont(new java.awt.Font("Georgia", 1, 14)); // NOI18N
        jLabel1.setText("Informacion de Facturas");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(87, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 772, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(74, 74, 74))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(75, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablaFacturas;
    // End of variables declaration//GEN-END:variables
}
