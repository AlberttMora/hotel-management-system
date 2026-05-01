package com.gestionhoteleria.mvc.views.reservaciones.show;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.JScrollPane;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.EtchedBorder;
import javax.swing.border.LineBorder;

import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

public class ResumenReservacion extends JPanel {

	private static final long serialVersionUID = 1L;

	private JButton btnEditar;
	private JButton btnAlimentos;

	private JLabel lblId;
	private JLabel lblCliente;
	private JLabel lblHabitacion;
	private JLabel lblCapacidad;
	private JLabel lblTarifa;
	private JLabel lblEntrada;
	private JLabel lblSalida;

	private JTable tableAlimentos;
	private DefaultTableModel modeloTabla;

	private JLabel lblPersonas;
	private JLabel lblNoches;
	private JLabel lblCostoNoche;
	private JLabel lblTotalHospedaje;
	private JLabel lblTotalAlimentos;
	private JLabel lblTotalFinal;

	/**
	 * Create the panel.
	 */
	public ResumenReservacion() {
		setBackground(Color.WHITE);
		setLayout(new BorderLayout(0, 0));

		JPanel panelPrincipal = new JPanel();
		panelPrincipal.setBackground(Color.WHITE);
		panelPrincipal.setBorder(new EmptyBorder(20, 30, 20, 30));
		panelPrincipal.setLayout(new BorderLayout(0, 20));
		add(panelPrincipal, BorderLayout.CENTER);

		// ====================== PANEL SUPERIOR ======================
		JPanel panelSuperior = new JPanel();
		panelSuperior.setBackground(Color.WHITE);
		panelSuperior.setLayout(new GridLayout(1, 2, 30, 0));
		panelSuperior.setPreferredSize(new Dimension(0, 350));
		panelPrincipal.add(panelSuperior, BorderLayout.NORTH);

		// ====================== PANEL IZQUIERDO - Datos ======================
		JPanel panelDatos = new JPanel();
		panelDatos.setBackground(Color.WHITE);
		panelDatos.setBorder(new LineBorder(new Color(180, 180, 180)));
		panelDatos.setLayout(new BorderLayout(0, 0));
		panelSuperior.add(panelDatos);

		JPanel panelDatosInterior = new JPanel();
		panelDatosInterior.setBackground(Color.WHITE);
		panelDatosInterior.setBorder(new EmptyBorder(25, 30, 25, 30));
		panelDatosInterior.setLayout(new BoxLayout(panelDatosInterior, BoxLayout.Y_AXIS));
		panelDatos.add(panelDatosInterior, BorderLayout.CENTER);

		JLabel lblTituloDatos = new JLabel("Datos de la Reservación");
		lblTituloDatos.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblTituloDatos.setAlignmentX(Component.LEFT_ALIGNMENT);
		panelDatosInterior.add(lblTituloDatos);

		panelDatosInterior.add(Box.createVerticalStrut(20));

		lblId = new JLabel("ID: ");
		lblId.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblId.setAlignmentX(Component.LEFT_ALIGNMENT);
		panelDatosInterior.add(lblId);

		panelDatosInterior.add(Box.createVerticalStrut(8));

		lblCliente = new JLabel("Cliente: ");
		lblCliente.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblCliente.setAlignmentX(Component.LEFT_ALIGNMENT);
		panelDatosInterior.add(lblCliente);

		panelDatosInterior.add(Box.createVerticalStrut(8));

		lblHabitacion = new JLabel("Habitación: ");
		lblHabitacion.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblHabitacion.setAlignmentX(Component.LEFT_ALIGNMENT);
		panelDatosInterior.add(lblHabitacion);

		panelDatosInterior.add(Box.createVerticalStrut(8));

		lblCapacidad = new JLabel("Capacidad Máxima: ");
		lblCapacidad.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblCapacidad.setAlignmentX(Component.LEFT_ALIGNMENT);
		panelDatosInterior.add(lblCapacidad);

		panelDatosInterior.add(Box.createVerticalStrut(8));

		lblTarifa = new JLabel("Tarifa por persona por noche: ");
		lblTarifa.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblTarifa.setAlignmentX(Component.LEFT_ALIGNMENT);
		panelDatosInterior.add(lblTarifa);

		panelDatosInterior.add(Box.createVerticalStrut(8));

		lblEntrada = new JLabel("Fecha de Entrada: ");
		lblEntrada.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblEntrada.setAlignmentX(Component.LEFT_ALIGNMENT);
		panelDatosInterior.add(lblEntrada);

		panelDatosInterior.add(Box.createVerticalStrut(8));

		lblSalida = new JLabel("Fecha de Salida: ");
		lblSalida.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblSalida.setAlignmentX(Component.LEFT_ALIGNMENT);
		panelDatosInterior.add(lblSalida);

		// Botón Editar
		JPanel panelBtnEditar = new JPanel();
		panelBtnEditar.setBackground(Color.WHITE);
		panelBtnEditar.setLayout(new FlowLayout(FlowLayout.LEFT));
		panelDatos.add(panelBtnEditar, BorderLayout.SOUTH);

		btnEditar = new JButton("Editar");
		btnEditar.setPreferredSize(new Dimension(100, 35));
		panelBtnEditar.add(btnEditar);

		// ====================== PANEL DERECHO - Alimentos ======================
		JPanel panelAlimentos = new JPanel();
		panelAlimentos.setBackground(Color.WHITE);
		panelAlimentos.setBorder(new LineBorder(new Color(180, 180, 180)));
		panelAlimentos.setLayout(new BorderLayout(0, 0));
		panelSuperior.add(panelAlimentos);

		// Título Alimentos
		JPanel panelTituloAlimentos = new JPanel();
		panelTituloAlimentos.setBackground(Color.WHITE);
		panelTituloAlimentos.setBorder(new EmptyBorder(15, 20, 5, 20));
		panelTituloAlimentos.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));
		panelAlimentos.add(panelTituloAlimentos, BorderLayout.NORTH);

		JLabel lblTituloAlimentos = new JLabel("Alimentos");
		lblTituloAlimentos.setFont(new Font("Tahoma", Font.BOLD, 18));
		panelTituloAlimentos.add(lblTituloAlimentos);

		// Tabla
		JPanel panelTabla = new JPanel();
		panelTabla.setBackground(Color.WHITE);
		panelTabla.setBorder(new EmptyBorder(5, 20, 10, 20));
		panelTabla.setLayout(new BorderLayout(0, 0));
		panelAlimentos.add(panelTabla, BorderLayout.CENTER);

		modeloTabla = new DefaultTableModel(new Object[][] {},
				new String[] { "ID", "Producto", "Cantidad", "Subtotal" });

		tableAlimentos = new JTable(modeloTabla);
		tableAlimentos.setRowHeight(26);

		JScrollPane scrollPane = new JScrollPane(tableAlimentos);
		panelTabla.add(scrollPane, BorderLayout.CENTER);

		// Botón Alimentos
		JPanel panelBtnAlimentos = new JPanel();
		panelBtnAlimentos.setBackground(Color.WHITE);
		panelBtnAlimentos.setLayout(new FlowLayout(FlowLayout.CENTER));
		panelAlimentos.add(panelBtnAlimentos, BorderLayout.SOUTH);

		btnAlimentos = new JButton("Alimentos");
		btnAlimentos.setPreferredSize(new Dimension(120, 35));
		panelBtnAlimentos.add(btnAlimentos);

		// ====================== PANEL INFERIOR - Resumen ======================
		JPanel panelResumen = new JPanel();
		panelResumen.setBackground(Color.WHITE);
		panelResumen.setBorder(new CompoundBorder(new EmptyBorder(0, 0, 0, 0),
				new CompoundBorder(new LineBorder(new Color(180, 180, 180)), new EmptyBorder(20, 25, 20, 25))));
		panelResumen.setLayout(new BoxLayout(panelResumen, BoxLayout.Y_AXIS));
		panelPrincipal.add(panelResumen, BorderLayout.CENTER);

		lblPersonas = new JLabel("Cantidad de Personas: ");
		lblPersonas.setFont(new Font("Tahoma", Font.BOLD, 14));
		panelResumen.add(lblPersonas);

		panelResumen.add(Box.createVerticalStrut(6));

		lblNoches = new JLabel("Cantidad de Noches: ");
		lblNoches.setFont(new Font("Tahoma", Font.BOLD, 14));
		panelResumen.add(lblNoches);

		panelResumen.add(Box.createVerticalStrut(6));

		lblCostoNoche = new JLabel("Costo por Noche: ");
		lblCostoNoche.setFont(new Font("Tahoma", Font.BOLD, 14));
		panelResumen.add(lblCostoNoche);

		panelResumen.add(Box.createVerticalStrut(14));

		lblTotalHospedaje = new JLabel("Costo Total Hospedaje: ");
		lblTotalHospedaje.setFont(new Font("Tahoma", Font.BOLD, 14));
		panelResumen.add(lblTotalHospedaje);

		panelResumen.add(Box.createVerticalStrut(6));

		lblTotalAlimentos = new JLabel("Costo Total Alimentos: ");
		lblTotalAlimentos.setFont(new Font("Tahoma", Font.BOLD, 14));
		panelResumen.add(lblTotalAlimentos);

		panelResumen.add(Box.createVerticalStrut(14));

		lblTotalFinal = new JLabel("Total: ");
		lblTotalFinal.setFont(new Font("Tahoma", Font.BOLD, 20));
		panelResumen.add(lblTotalFinal);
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

	public void setPersonas(String val) {
		lblPersonas.setText("Cantidad de Personas: " + val);
	}

	public void setNoches(String val) {
		lblNoches.setText("Cantidad de Noches: " + val);
	}

	public void setCostoNoche(String val) {
		lblCostoNoche.setText("Costo por Noche: " + val);
	}

	public void setTotalHospedaje(String val) {
		lblTotalHospedaje.setText("Costo Total Hospedaje: " + val);
	}

	public void setTotalAlimentos(String val) {
		lblTotalAlimentos.setText("Costo Total Alimentos: " + val);
	}

	public void setTotalFinal(String val) {
		lblTotalFinal.setText("Total: " + val);
	}

	public JButton getBtnEditar() {
		return btnEditar;
	}

	public JButton getBtnAlimentos() {
		return btnAlimentos;
	}

	public JTable getTableAlimentos() {
		return tableAlimentos;
	}

	public DefaultTableModel getModeloTabla() {
		return modeloTabla;
	}
}