package com.portafolio.ferre.view;

import com.portafolio.ferre.controller.VentaController;
import com.portafolio.ferre.model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VentaView extends JFrame {
    private final VentaController controller; private final JComboBox<Producto> products = new JComboBox<>(); private final JSpinner quantity = new JSpinner(new SpinnerNumberModel(1,1,999,1)); private final DefaultTableModel table = new DefaultTableModel(new Object[]{"Fecha","Producto","Cantidad","Total","Ganancia"},0);
    public VentaView(VentaController controller) { super("Ferre Ventas | demo personal"); this.controller=controller; setDefaultCloseOperation(EXIT_ON_CLOSE); setSize(700,470); setLocationRelativeTo(null); build(); refresh(); }
    private void build() { JPanel top=new JPanel(new FlowLayout(FlowLayout.LEFT)); top.add(new JLabel("Producto")); top.add(products); top.add(new JLabel("Cantidad")); top.add(quantity); JButton sell=new JButton("Registrar venta"); sell.addActionListener(e -> sell()); top.add(sell); add(top,BorderLayout.NORTH); add(new JScrollPane(new JTable(table)),BorderLayout.CENTER); }
    private void refresh() { try { products.removeAllItems(); for (Producto p:controller.productos()) products.addItem(p); table.setRowCount(0); for (Venta v:controller.ventas()) table.addRow(new Object[]{v.fecha().toString().replace('T',' '),v.producto().nombre(),v.cantidad(),String.format("$%.2f",v.total()),String.format("$%.2f",v.ganancia())}); } catch(Exception e) { showError(e); } }
    private void sell() { try { controller.vender((Producto)products.getSelectedItem(),(Integer)quantity.getValue()); refresh(); } catch(Exception e) { showError(e); } }
    private void showError(Exception e) { JOptionPane.showMessageDialog(this,e.getMessage(),"No se pudo completar",JOptionPane.ERROR_MESSAGE); }
}
