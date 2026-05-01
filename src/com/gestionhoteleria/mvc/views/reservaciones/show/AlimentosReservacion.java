package com.gestionhoteleria.mvc.views.reservaciones.show;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTable;
import javax.swing.JTextField;

import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.LineBorder;
import java.awt.Color;

import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.EtchedBorder;

import java.awt.GridLayout;
import java.awt.Insets;

import javax.swing.UIManager;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

public class AlimentosReservacion extends JPanel {
	private JButton btnNuevaReserva;
    private JButton btnReservaciones;
    private JButton btnReportes;

    private JLabel lblId;
    private JLabel lblCliente;
    private JLabel lblHabitacion;
    private JLabel lblCapacidad;
    private JLabel lblTarifa;
    private JLabel lblEntrada;
    private JLabel lblSalida;

    private JComboBox<String> cbCategoria;
    private JComboBox<String> cbAlimento;
    private JTextField txtCantidad;
    private JLabel lblSubtotalValor;
    private JTable tableAlimentos;
    private DefaultTableModel modeloTabla;
    private JButton btnAgregar;
    private JButton btnEliminar;

    private JLabel lblTotalValor;
    private JButton btnGuardar;
    private JButton btnCancelar;

	/**
	 * Create the panel.
	 */
	public AlimentosReservacion() {
		setBackground(Color.WHITE);
        setLayout(new BorderLayout());

        // HEADER
        JPanel panelHeader = new JPanel();
        panelHeader.setPreferredSize(new Dimension(0, 55));
        panelHeader.setBackground(new Color(50, 50, 50));
        panelHeader.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 15));
        add(panelHeader, BorderLayout.NORTH);

        JLabel lblTituloHeader = new JLabel("Hotel La Cricka de Martha - Alimentos");
        lblTituloHeader.setFont(new Font("Tahoma", Font.BOLD, 19));
        lblTituloHeader.setForeground(Color.WHITE);
        panelHeader.add(lblTituloHeader);

        // PANEL PRINCIPAL
        JPanel panelPrincipal = new JPanel(new BorderLayout(30, 20));
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setBorder(new EmptyBorder(20, 30, 20, 30));
        add(panelPrincipal, BorderLayout.CENTER);

        JPanel panelSuperior = new JPanel(new GridLayout(1, 2, 30, 0));
        panelSuperior.setOpaque(false);
        panelPrincipal.add(panelSuperior, BorderLayout.CENTER);

        // ====================== PANEL IZQUIERDO - DATOS DE LA RESERVACIÓN ======================
        JPanel panelDatos = new JPanel();
        panelDatos.setBorder(new LineBorder(new Color(180, 180, 180)));
        panelDatos.setBackground(Color.WHITE);
        panelDatos.setLayout(new BorderLayout());
        panelSuperior.add(panelDatos);

        // Contenedor interno con padding
        JPanel panelDatosInterior = new JPanel();
        panelDatosInterior.setLayout(new BoxLayout(panelDatosInterior, BoxLayout.Y_AXIS));
        panelDatosInterior.setBorder(new EmptyBorder(25, 30, 25, 30));
        panelDatosInterior.setBackground(Color.WHITE);

        JLabel lblTituloDatos = new JLabel("Datos de la Reservación");
        lblTituloDatos.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblTituloDatos.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelDatosInterior.add(lblTituloDatos);

        panelDatosInterior.add(Box.createVerticalStrut(25)); // Espacio

        // Labels de información
        lblId = new JLabel("ID: ");
        lblCliente = new JLabel("Cliente: ");
        lblHabitacion = new JLabel("Habitación: ");
        lblCapacidad = new JLabel("Capacidad Máxima: ");
        lblTarifa = new JLabel("Tarifa por persona por noche: ");
        lblEntrada = new JLabel("Fecha de Entrada: ");
        lblSalida = new JLabel("Fecha de Salida: ");

        JLabel[] infoLabels = {lblId, lblCliente, lblHabitacion, lblCapacidad, lblTarifa, lblEntrada, lblSalida};

        for (JLabel label : infoLabels) {
            label.setFont(new Font("Tahoma", Font.BOLD, 14));
            label.setAlignmentX(Component.LEFT_ALIGNMENT);
            panelDatosInterior.add(label);
            panelDatosInterior.add(Box.createVerticalStrut(8)); // Espacio entre líneas
        }

        panelDatos.add(panelDatosInterior, BorderLayout.CENTER);

        // ====================== PANEL DERECHO - GESTIONAR ALIMENTOS ======================
        JPanel panelGestion = new JPanel(new BorderLayout());
        panelGestion.setBorder(new LineBorder(new Color(180, 180, 180)));
        panelGestion.setBackground(Color.WHITE);
        panelSuperior.add(panelGestion);

        JPanel pnlForm = new JPanel(null);
        pnlForm.setBackground(Color.WHITE);
        pnlForm.setPreferredSize(new Dimension(0, 255));

        JLabel lblGestion = new JLabel("Gestionar Alimentos");
        lblGestion.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblGestion.setBounds(25, 20, 250, 30);
        pnlForm.add(lblGestion);

        // Campos
        JLabel lblCat = new JLabel("Categoría"); lblCat.setBounds(25, 70, 90, 25); pnlForm.add(lblCat);
        cbCategoria = new JComboBox<>(); cbCategoria.setBounds(130, 68, 290, 28); pnlForm.add(cbCategoria);

        JLabel lblAli = new JLabel("Alimento"); lblAli.setBounds(25, 110, 90, 25); pnlForm.add(lblAli);
        cbAlimento = new JComboBox<>(); cbAlimento.setBounds(130, 108, 290, 28); pnlForm.add(cbAlimento);

        JLabel lblCant = new JLabel("Cantidad"); lblCant.setBounds(25, 150, 90, 25); pnlForm.add(lblCant);
        txtCantidad = new JTextField(); txtCantidad.setBounds(130, 148, 290, 28); pnlForm.add(txtCantidad);

        lblSubtotalValor = new JLabel("Subtotal: 2500");
        lblSubtotalValor.setFont(new Font("Tahoma", Font.BOLD, 17));
        lblSubtotalValor.setBounds(25, 195, 180, 30);
        pnlForm.add(lblSubtotalValor);

        btnAgregar = new JButton("Agregar");
        btnAgregar.setBounds(280, 193, 140, 35);
        btnAgregar.setBackground(new Color(220, 220, 220));
        pnlForm.add(btnAgregar);

        panelGestion.add(pnlForm, BorderLayout.NORTH);

        // Tabla
        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBorder(new EmptyBorder(10, 20, 10, 20));
        panelTabla.setOpaque(false);

        modeloTabla = new DefaultTableModel(new Object[][]{}, new String[]{"ID", "....", "...."});
        tableAlimentos = new JTable(modeloTabla);
        tableAlimentos.setRowHeight(26);
        tableAlimentos.getTableHeader().setBackground(new Color(200, 200, 200));

        JScrollPane scroll = new JScrollPane(tableAlimentos);
        panelTabla.add(scroll, BorderLayout.CENTER);

        panelGestion.add(panelTabla, BorderLayout.CENTER);

        // Botón Eliminar
        JPanel panelEliminar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 10));
        btnEliminar = new JButton("Eliminar");
        btnEliminar.setPreferredSize(new Dimension(120, 35));
        btnEliminar.setBackground(new Color(220, 220, 220));
        panelEliminar.add(btnEliminar);
        panelGestion.add(panelEliminar, BorderLayout.SOUTH);

        // ====================== PANEL INFERIOR - TOTAL ======================
        JPanel panelSouth = new JPanel();
        panelSouth.setPreferredSize(new Dimension(0, 110));
        panelSouth.setBackground(Color.WHITE);
        panelSouth.setBorder(new CompoundBorder(
                new EmptyBorder(15, 30, 20, 30),
                new LineBorder(new Color(180, 180, 180))
        ));
        panelSouth.setLayout(null);
        panelPrincipal.add(panelSouth, BorderLayout.SOUTH);

        lblTotalValor = new JLabel("Total Alimentos: 70000");
        lblTotalValor.setFont(new Font("Tahoma", Font.BOLD, 24));
        lblTotalValor.setBounds(30, 30, 400, 45);
        panelSouth.add(lblTotalValor);

        btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(520, 35, 130, 38);
        btnGuardar.setBackground(new Color(220, 220, 220));
        panelSouth.add(btnGuardar);

        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(670, 35, 130, 38);
        btnCancelar.setBackground(new Color(220, 220, 220));
        panelSouth.add(btnCancelar);
    }
	
    public void setId(String val) { 
    	lblId.setText("ID: " + val); 
    	}
    
    public void setCliente(String val) { 
    	lblCliente.setText("Cliente: " + val); 
    	}
    
    public void setHabitacion(String val) { 
    	lblHabitacion.setText("Habitación: " + val); 
    	}
    
    public void setCapacidad(String val) { 
    	lblCapacidad.setText("Capacidad Máxima: " + val); 
    	}
    
    public void setTarifa(String val) { 
    	lblTarifa.setText("Tarifa por noche: " + val); 
    	}
    
    public void setEntrada(String val) { 
    	lblEntrada.setText("Fecha de Entrada: " + val); 
    	}
    
    public void setSalida(String val) { 
    	lblSalida.setText("Fecha de Salida: " + val); 
    	}
    
    public void setSubtotal(String val) { 
    	lblSubtotalValor.setText("Subtotal: " + val); 
    	}
    
    public void setTotal(String val) { 
    	lblTotalValor.setText("Total Alimentos: " + val); 
    	}

    public JComboBox<String> getCbCategoria() { 
    	return cbCategoria; 
    	}
    
    public JComboBox<String> getCbAlimento() { 
    	return cbAlimento; 
    	}
    
    public JTextField getTxtCantidad() { 
    	return txtCantidad; 
    	}
    
    public JTable getTableAlimentos() {
    	return tableAlimentos; 
    	}
    
    public DefaultTableModel getModeloTabla() { 
    	return modeloTabla; 
    	}

    public JButton getBtnAgregar() { 
    	return btnAgregar; 
    	}
    
    public JButton getBtnEliminar() { 
    	return btnEliminar; 
    	}
    
    public JButton getBtnGuardar() { 
    	return btnGuardar; 
    	}
    
    public JButton getBtnCancelar() { 
    	return btnCancelar; 
    	}
    
    public JButton getBtnNuevaReserva() { 
    	return btnNuevaReserva; 
    	}
    
    public JButton getBtnReservaciones() { 
    	return btnReservaciones; 
    	}
    
    public JButton getBtnReportes() { 
    	return btnReportes; 
    	}
    
    ///HOLAAAAAAAAAAAAAA

}
