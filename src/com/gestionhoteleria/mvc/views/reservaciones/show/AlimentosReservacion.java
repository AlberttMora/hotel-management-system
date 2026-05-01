package com.gestionhoteleria.mvc.views.reservaciones.show;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.BoxLayout;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.LineBorder;
import java.awt.Color;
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
		setAlignmentY(Component.TOP_ALIGNMENT);
        setAlignmentX(Component.LEFT_ALIGNMENT);
        setLayout(new BorderLayout(0, 0));

        JPanel panel_1 = new JPanel();
        panel_1.setPreferredSize(new Dimension(150, 50));
        panel_1.setBackground(new Color(80, 80, 80));
        add(panel_1, BorderLayout.NORTH);
        panel_1.setLayout(new BorderLayout(0, 0));
        panel_1.setBorder(new EmptyBorder(8, 12, 8, 12));

        JLabel lblHotelLaCrika = new JLabel("Hotel La Crika de Martha - Alimentos");
        lblHotelLaCrika.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblHotelLaCrika.setForeground(Color.WHITE);
        panel_1.add(lblHotelLaCrika, BorderLayout.WEST);

        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(150, 10));
        panel.setBackground(new Color(200, 200, 200));
        add(panel, BorderLayout.WEST);
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 10));

        btnNuevaReserva = new JButton("Nueva Reserva");
        btnNuevaReserva.setPreferredSize(new Dimension(130, 30));
        panel.add(btnNuevaReserva);

        btnReservaciones = new JButton("Reservaciones");
        btnReservaciones.setPreferredSize(new Dimension(130, 30));
        panel.add(btnReservaciones);

        btnReportes = new JButton("Reportes");
        btnReportes.setPreferredSize(new Dimension(130, 30));
        panel.add(btnReportes);

        JPanel panel_2 = new JPanel();
        panel_2.setBackground(new Color(220, 220, 220));
        add(panel_2, BorderLayout.CENTER);
        panel_2.setLayout(new BorderLayout(10, 10));
        panel_2.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel panel_3 = new JPanel();
        panel_3.setBackground(Color.WHITE);
        panel_3.setBorder(new TitledBorder(new EtchedBorder(), "Datos de la Reservación"));
        panel_3.setPreferredSize(new Dimension(250, 10));
        panel_2.add(panel_3, BorderLayout.WEST);
        panel_3.setLayout(new GridLayout(8, 1, 0, 5));

        lblId = new JLabel("ID:");
        panel_3.add(lblId);
        lblCliente = new JLabel("Cliente:");
        panel_3.add(lblCliente);
        lblHabitacion = new JLabel("Habitación:");
        panel_3.add(lblHabitacion);
        lblCapacidad = new JLabel("Capacidad Máxima:");
        panel_3.add(lblCapacidad);
        lblTarifa = new JLabel("Tarifa por noche:");
        panel_3.add(lblTarifa);
        lblEntrada = new JLabel("Fecha de Entrada:");
        panel_3.add(lblEntrada);
        lblSalida = new JLabel("Fecha de Salida:");
        panel_3.add(lblSalida);

        JPanel panel_4 = new JPanel();
        panel_4.setBackground(Color.WHITE);
        panel_4.setBorder(new TitledBorder(new EtchedBorder(), "Gestionar Alimentos"));
        panel_2.add(panel_4, BorderLayout.CENTER);
        panel_4.setLayout(new BorderLayout(0, 10));

        JPanel panel_inputs = new JPanel(new GridBagLayout());
        panel_inputs.setOpaque(false);
        panel_4.add(panel_inputs, BorderLayout.NORTH);

        JLabel lblCat = new JLabel("Categoría:");
        GridBagConstraints gbc_lblCat = new GridBagConstraints();
        gbc_lblCat.insets = new Insets(4, 4, 5, 5);
        gbc_lblCat.anchor = GridBagConstraints.WEST;
        gbc_lblCat.gridx = 0;
        gbc_lblCat.gridy = 0;
        panel_inputs.add(lblCat, gbc_lblCat);

        cbCategoria = new JComboBox<>();
        GridBagConstraints gbc_cbCategoria = new GridBagConstraints();
        gbc_cbCategoria.insets = new Insets(4, 4, 5, 0);
        gbc_cbCategoria.fill = GridBagConstraints.HORIZONTAL;
        gbc_cbCategoria.weightx = 1.0;
        gbc_cbCategoria.gridx = 1;
        gbc_cbCategoria.gridy = 0;
        panel_inputs.add(cbCategoria, gbc_cbCategoria);

        JLabel lblAlim = new JLabel("Alimento:");
        GridBagConstraints gbc_lblAlim = new GridBagConstraints();
        gbc_lblAlim.insets = new Insets(0, 4, 5, 5);
        gbc_lblAlim.anchor = GridBagConstraints.WEST;
        gbc_lblAlim.gridx = 0;
        gbc_lblAlim.gridy = 1;
        panel_inputs.add(lblAlim, gbc_lblAlim);

        cbAlimento = new JComboBox<>();
        GridBagConstraints gbc_cbAlimento = new GridBagConstraints();
        gbc_cbAlimento.insets = new Insets(0, 4, 5, 0);
        gbc_cbAlimento.fill = GridBagConstraints.HORIZONTAL;
        gbc_cbAlimento.gridx = 1;
        gbc_cbAlimento.gridy = 1;
        panel_inputs.add(cbAlimento, gbc_cbAlimento);

        JLabel lblCant = new JLabel("Cantidad:");
        GridBagConstraints gbc_lblCant = new GridBagConstraints();
        gbc_lblCant.insets = new Insets(0, 4, 5, 5);
        gbc_lblCant.anchor = GridBagConstraints.WEST;
        gbc_lblCant.gridx = 0;
        gbc_lblCant.gridy = 2;
        panel_inputs.add(lblCant, gbc_lblCant);

        txtCantidad = new JTextField();
        GridBagConstraints gbc_txtCantidad = new GridBagConstraints();
        gbc_txtCantidad.insets = new Insets(0, 4, 5, 0);
        gbc_txtCantidad.fill = GridBagConstraints.HORIZONTAL;
        gbc_txtCantidad.gridx = 1;
        gbc_txtCantidad.gridy = 2;
        panel_inputs.add(txtCantidad, gbc_txtCantidad);

        lblSubtotalValor = new JLabel("Subtotal: $0.00");
        lblSubtotalValor.setFont(new Font("Tahoma", Font.BOLD, 12));
        GridBagConstraints gbc_lblSubtotal = new GridBagConstraints();
        gbc_lblSubtotal.insets = new Insets(0, 4, 0, 5);
        gbc_lblSubtotal.anchor = GridBagConstraints.WEST;
        gbc_lblSubtotal.gridx = 0;
        gbc_lblSubtotal.gridy = 3;
        panel_inputs.add(lblSubtotalValor, gbc_lblSubtotal);

        btnAgregar = new JButton("Agregar");
        btnAgregar.setPreferredSize(new Dimension(90, 28));
        GridBagConstraints gbc_btnAgregar = new GridBagConstraints();
        gbc_btnAgregar.anchor = GridBagConstraints.EAST;
        gbc_btnAgregar.gridx = 1;
        gbc_btnAgregar.gridy = 3;
        panel_inputs.add(btnAgregar, gbc_btnAgregar);

        modeloTabla = new DefaultTableModel(new Object[][] {}, new String[] { "ID", "Producto", "Cant.", "Subtotal" });
        tableAlimentos = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tableAlimentos);
        panel_4.add(scrollPane, BorderLayout.CENTER);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setPreferredSize(new Dimension(90, 28));
        panel_4.add(btnEliminar, BorderLayout.SOUTH);

        JPanel panel_5 = new JPanel();
        panel_5.setPreferredSize(new Dimension(10, 80));
        panel_5.setBorder(new EtchedBorder());
        panel_5.setBackground(Color.WHITE);
        panel_2.add(panel_5, BorderLayout.SOUTH);
        panel_5.setLayout(new FlowLayout(FlowLayout.RIGHT, 20, 20));

        lblTotalValor = new JLabel("Total Alimentos: $0.00");
        lblTotalValor.setFont(new Font("Tahoma", Font.BOLD, 16));
        panel_5.add(lblTotalValor);

        btnGuardar = new JButton("Guardar");
        btnGuardar.setPreferredSize(new Dimension(100, 30));
        panel_5.add(btnGuardar);

        btnCancelar = new JButton("Cancelar");
        btnCancelar.setPreferredSize(new Dimension(100, 30));
        panel_5.add(btnCancelar);
    }

    public void setId(String val) { lblId.setText("ID: " + val); }
    public void setCliente(String val) { lblCliente.setText("Cliente: " + val); }
    public void setHabitacion(String val) { lblHabitacion.setText("Habitación: " + val); }
    public void setCapacidad(String val) { lblCapacidad.setText("Capacidad Máxima: " + val); }
    public void setTarifa(String val) { lblTarifa.setText("Tarifa por noche: " + val); }
    public void setEntrada(String val) { lblEntrada.setText("Fecha de Entrada: " + val); }
    public void setSalida(String val) { lblSalida.setText("Fecha de Salida: " + val); }
    
    public void setSubtotal(String val) { lblSubtotalValor.setText("Subtotal: " + val); }
    public void setTotal(String val) { lblTotalValor.setText("Total Alimentos: " + val); }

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

}
