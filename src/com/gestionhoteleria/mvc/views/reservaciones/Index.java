package com.gestionhoteleria.mvc.views.reservaciones;

import javax.swing.JPanel;
import javax.swing.JScrollPane;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.JButton;
import javax.swing.JTabbedPane;
import javax.swing.JTable;

public class Index extends JPanel {
	private JTextField textBuscar;
	private JLabel lblBuscar;
	private JButton btnBuscar;
	private JButton btnVerTodos;
	private JButton btnNuevo;
	private JButton btnEditar;
	private JButton btnEliminar;
	private JScrollPane scrollPane;
	public JTable table;
	public DefaultTableModel modelo;
	private JButton btnAlimentos;
	
	/**
	 * Create the panel.
	 */
	public Index() {
		setLayout(new BorderLayout(0, 0));
        setBackground(Color.WHITE);

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 12));
        add(panel, BorderLayout.NORTH);

        lblBuscar = new JLabel("Buscar");
        textBuscar = new JTextField();
        textBuscar.setColumns(25);

        btnBuscar = new JButton("Buscar");

        panel.add(lblBuscar);
        panel.add(textBuscar);
        panel.add(btnBuscar);

        JPanel panel_1 = new JPanel();
        panel_1.setLayout(new FlowLayout(FlowLayout.CENTER, 12, 12));
        add(panel_1, BorderLayout.SOUTH);

        btnNuevo = new JButton("Nuevo");
        btnEditar = new JButton("Editar");     
        btnEliminar = new JButton("Eliminar");
        btnAlimentos = new JButton("Alimentos");

        panel_1.add(btnNuevo);
        panel_1.add(btnEditar);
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
	
	public JTextField getTextBuscar() { 
		return textBuscar; 
		}
	
    public JTable getTable() { 
    	return table; 
    	}
    
    public DefaultTableModel getModelo() { 
    	return modelo; 
    	}
    
    public JButton getBtnBuscar() { 
    	return btnBuscar; 
    	}
    
    public JButton getBtnNuevo() { 
    	return btnNuevo; 
    	}
    
    public JButton getBtnEditar() { 
    	return btnEditar; 
    	}
    
    public JButton getBtnEliminar() { 
    	return btnEliminar; 
    	}
    
    public JButton getBtnAlimentos() { 
    	return btnAlimentos; 
    	}

}