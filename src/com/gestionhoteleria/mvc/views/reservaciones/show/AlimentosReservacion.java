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
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.LineBorder;
import java.awt.Color;

import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;

import java.awt.GridLayout;
import java.awt.Font;

public class AlimentosReservacion extends JPanel {

	// Labels de datos de la reservación
	private JLabel lblId;
	private JLabel lblCliente;
	private JLabel lblHabitacion;
	private JLabel lblCapacidad;
	private JLabel lblTarifa;
	private JLabel lblEntrada;
	private JLabel lblSalida;

	// Campos del formulario de alimentos
	private JComboBox<String> cbCategoria;
	private JComboBox<String> cbAlimento;
	private JTextField txtCantidad;
	private JLabel lblSubtotalValor;
	private JTable tableAlimentos;
	private DefaultTableModel modeloTabla;
	private JButton btnAgregar;
	private JButton btnEliminar;

	// Panel inferior
	private JLabel lblTotalValor;
	private JButton btnGuardar;
	private JButton btnCancelar;

	public AlimentosReservacion() {
		setBackground(Color.WHITE);
		setLayout(new BorderLayout(0, 0));

		// ====================== PANEL PRINCIPAL ======================
		JPanel panelPrincipal = new JPanel(new BorderLayout(30, 20));
		panelPrincipal.setBackground(Color.WHITE);
		panelPrincipal.setBorder(new EmptyBorder(20, 30, 20, 30));
		add(panelPrincipal, BorderLayout.CENTER);

		// Panel superior: dos columnas
		JPanel panelSuperior = new JPanel(new GridLayout(1, 2, 30, 0));
		panelSuperior.setOpaque(false);
		panelPrincipal.add(panelSuperior, BorderLayout.CENTER);

		// ====================== PANEL IZQUIERDO - DATOS DE LA RESERVACIÓN
		// ======================
		JPanel panelDatos = new JPanel(new BorderLayout());
		panelDatos.setBorder(new LineBorder(new Color(180, 180, 180)));
		panelDatos.setBackground(Color.WHITE);
		panelSuperior.add(panelDatos);

		JPanel panelDatosInterior = new JPanel();
		panelDatosInterior.setLayout(new BoxLayout(panelDatosInterior, BoxLayout.Y_AXIS));
		panelDatosInterior.setBorder(new EmptyBorder(25, 30, 25, 30));
		panelDatosInterior.setBackground(Color.WHITE);

		JLabel lblTituloDatos = new JLabel("Datos de la Reservación");
		lblTituloDatos.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblTituloDatos.setAlignmentX(Component.LEFT_ALIGNMENT);
		panelDatosInterior.add(lblTituloDatos);

		panelDatosInterior.add(Box.createVerticalStrut(25));

		lblId = new JLabel("ID: ");
		lblCliente = new JLabel("Cliente: ");
		lblHabitacion = new JLabel("Habitación: ");
		lblCapacidad = new JLabel("Capacidad Máxima: ");
		lblTarifa = new JLabel("Tarifa por persona por noche: ");
		lblEntrada = new JLabel("Fecha de Entrada: ");
		lblSalida = new JLabel("Fecha de Salida: ");

		JLabel[] infoLabels = { lblId, lblCliente, lblHabitacion, lblCapacidad, lblTarifa, lblEntrada, lblSalida };

		for (JLabel label : infoLabels) {
			label.setFont(new Font("Tahoma", Font.BOLD, 14));
			label.setAlignmentX(Component.LEFT_ALIGNMENT);
			panelDatosInterior.add(label);
			panelDatosInterior.add(Box.createVerticalStrut(8));
		}

		panelDatos.add(panelDatosInterior, BorderLayout.CENTER);

		// ====================== PANEL DERECHO - GESTIONAR ALIMENTOS
		// ======================
		JPanel panelGestion = new JPanel(new BorderLayout());
		panelGestion.setBorder(new LineBorder(new Color(180, 180, 180)));
		panelGestion.setBackground(Color.WHITE);
		panelSuperior.add(panelGestion);

		// Formulario (null layout para posicionamiento preciso)
		JPanel pnlForm = new JPanel(null);
		pnlForm.setBackground(Color.WHITE);
		pnlForm.setPreferredSize(new Dimension(0, 255));

		JLabel lblGestion = new JLabel("Gestionar Alimentos");
		lblGestion.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblGestion.setBounds(25, 20, 250, 30);
		pnlForm.add(lblGestion);

		JLabel lblCat = new JLabel("Categoría");
		lblCat.setBounds(25, 70, 90, 25);
		pnlForm.add(lblCat);
		cbCategoria = new JComboBox<>();
		cbCategoria.setBounds(130, 68, 231, 28);
		pnlForm.add(cbCategoria);

		JLabel lblAli = new JLabel("Alimento");
		lblAli.setBounds(25, 110, 90, 25);
		pnlForm.add(lblAli);
		cbAlimento = new JComboBox<>();
		cbAlimento.setBounds(130, 108, 231, 28);
		pnlForm.add(cbAlimento);

		JLabel lblCant = new JLabel("Cantidad");
		lblCant.setBounds(25, 150, 90, 25);
		pnlForm.add(lblCant);
		txtCantidad = new JTextField();
		txtCantidad.setBounds(130, 148, 231, 28);
		pnlForm.add(txtCantidad);

		lblSubtotalValor = new JLabel("Subtotal: 0");
		lblSubtotalValor.setFont(new Font("Tahoma", Font.BOLD, 17));
		lblSubtotalValor.setBounds(25, 195, 180, 30);
		pnlForm.add(lblSubtotalValor);

		btnAgregar = new JButton("Agregar");
		btnAgregar.setBounds(221, 195, 140, 35);
		btnAgregar.setBackground(new Color(220, 220, 220));
		pnlForm.add(btnAgregar);

		panelGestion.add(pnlForm, BorderLayout.NORTH);

		// Tabla de alimentos agregados
		JPanel panelTabla = new JPanel(new BorderLayout());
		panelTabla.setBorder(new EmptyBorder(10, 20, 10, 20));
		panelTabla.setOpaque(false);

		modeloTabla = new DefaultTableModel(new Object[][] {}, new String[] { "ID", "Alimento", "Cantidad" }) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tableAlimentos = new JTable(modeloTabla);
		tableAlimentos.setRowHeight(26);
		tableAlimentos.getTableHeader().setBackground(new Color(200, 200, 200));

		JScrollPane scroll = new JScrollPane(tableAlimentos);
		panelTabla.add(scroll, BorderLayout.CENTER);
		panelGestion.add(panelTabla, BorderLayout.CENTER);

		// Botón Eliminar
		JPanel panelEliminar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 10));
		panelEliminar.setOpaque(false);
		btnEliminar = new JButton("Eliminar");
		btnEliminar.setPreferredSize(new Dimension(120, 35));
		btnEliminar.setBackground(new Color(220, 220, 220));
		panelEliminar.add(btnEliminar);
		panelGestion.add(panelEliminar, BorderLayout.SOUTH);

		// ====================== PANEL INFERIOR - TOTAL ======================
		JPanel panelSouth = new JPanel(new BorderLayout());
		panelSouth.setBackground(Color.WHITE);
		panelSouth.setBorder(
				new CompoundBorder(new EmptyBorder(15, 30, 20, 30), new LineBorder(new Color(180, 180, 180))));
		panelPrincipal.add(panelSouth, BorderLayout.SOUTH);

		// Label total (izquierda)
		lblTotalValor = new JLabel("Total Alimentos: 0");
		lblTotalValor.setFont(new Font("Tahoma", Font.BOLD, 24));
		lblTotalValor.setBorder(new EmptyBorder(0, 20, 0, 0));
		panelSouth.add(lblTotalValor, BorderLayout.WEST);

		// Botones Guardar / Cancelar (derecha)
		JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 20));
		panelBotones.setOpaque(false);

		btnGuardar = new JButton("Guardar");
		btnGuardar.setPreferredSize(new Dimension(130, 38));
		btnGuardar.setBackground(new Color(220, 220, 220));
		panelBotones.add(btnGuardar);

		btnCancelar = new JButton("Cancelar");
		btnCancelar.setPreferredSize(new Dimension(130, 38));
		btnCancelar.setBackground(new Color(220, 220, 220));
		panelBotones.add(btnCancelar);

		panelSouth.add(panelBotones, BorderLayout.EAST);
	}

	// ====================== SETTERS ======================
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
		lblTarifa.setText("Tarifa por persona por noche: " + val);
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

	// ====================== GETTERS ======================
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
}