package com.gestionhoteleria.mvc.views.reservaciones;

import javax.swing.JPanel;
import javax.swing.JScrollPane;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.JButton;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import java.awt.Dimension;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class Index extends JPanel {
	private JButton btnNuevo;
	private JButton btnVer;
	private JButton btnEliminar;
	private JScrollPane scrollPane;
	public JTable table;
	public DefaultTableModel modelo;
	private JButton btnAlimentos;
	private JLabel lblBuscar;
	private JTextField tfBuscar;
	
	/**
	 * Create the panel.
	 */
	public Index() {
		setLayout(new BorderLayout(0, 0));
        setBackground(Color.WHITE);

        JPanel panel = new JPanel();
        panel.setBorder(new EmptyBorder(8, 10, 8, 10));
        panel.setPreferredSize(new Dimension(10, 40));
        add(panel, BorderLayout.NORTH);
        panel.setLayout(new BorderLayout(10, 0));
        
        lblBuscar = new JLabel("Buscar");
        panel.add(lblBuscar, BorderLayout.WEST);
        
        tfBuscar = new JTextField();
        panel.add(tfBuscar, BorderLayout.CENTER);
        tfBuscar.setColumns(10);

        JPanel panel_1 = new JPanel();
        panel_1.setLayout(new FlowLayout(FlowLayout.CENTER, 12, 12));
        add(panel_1, BorderLayout.SOUTH);

        btnNuevo = new JButton("Nuevo");
        btnVer = new JButton("Ver");     
        btnEliminar = new JButton("Eliminar");
        btnAlimentos = new JButton("Alimentos");

        panel_1.add(btnNuevo);
        panel_1.add(btnVer);
        panel_1.add(btnEliminar);
        panel_1.add(btnAlimentos);

        JPanel panel_2 = new JPanel();
        panel_2.setLayout(new BorderLayout(0, 0));
        add(panel_2, BorderLayout.CENTER);

        scrollPane = new JScrollPane();
        panel_2.add(scrollPane, BorderLayout.CENTER);

        modelo = new DefaultTableModel(
            new Object[][] {},
            new String[] { "ID", "Cliente", "Habitación", "Entrada", "Salida", "Personas", "Noches" });

        table = new JTable(modelo);
        table.setRowHeight(28);
        scrollPane.setViewportView(table);
	}
	
    public JTextField getTfBuscar() {
		return tfBuscar;
	}

	public JTable getTable() { 
    	return table; 
    	}
    
    public DefaultTableModel getModelo() { 
    	return modelo; 
    	}
    
    public JButton getBtnNuevo() { 
    	return btnNuevo; 
    	}
    
    public JButton getBtnVer() { 
    	return btnVer; 
    	}
    
    public JButton getBtnEliminar() { 
    	return btnEliminar; 
    	}
    
    public JButton getBtnAlimentos() { 
    	return btnAlimentos; 
    	}

}