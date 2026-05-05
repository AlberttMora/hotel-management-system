package com.gestionhoteleria.mvc.views.reservaciones.show;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.UIManager;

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

import com.gestionhoteleria.mvc.models.ListaCategorias;
import com.gestionhoteleria.mvc.models.Reservacion;

import javax.swing.border.LineBorder;
import java.awt.Color;

import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;

import java.awt.GridLayout;
import java.awt.Font;
import javax.swing.border.TitledBorder;
import javax.swing.JSpinner;

public class AlimentosReservacion extends JPanel {

	private JLabel lblId;
	private JLabel lblCliente;
	private JLabel lblHabitacion;
	private JLabel lblCapacidad;
	private JLabel lblTarifa;
	private JLabel lblEntrada;
	private JLabel lblSalida;

	private JComboBox<String> cbCategoria;
	private JComboBox<String> cbAlimento;
	private JLabel lblSubtotalValor;
	private JTable tableAlimentos;
	private DefaultTableModel modeloTabla;
	private JButton btnAgregar;
	private JButton btnEliminar;

	private JLabel lblTotalValor;
	private JButton btnGuardar;
	private JButton btnCancelar;
	private JSpinner spinnerCantidad;
	private JLabel lblCant;
	private JLabel lblAli;
	private JLabel lblCat;
	private JLabel lblGestion;
	private JScrollPane scroll;
	private JPanel panelEliminar;

	public AlimentosReservacion() {
		setBackground(UIManager.getColor("Panel.background"));
		setLayout(null);

		JPanel panelPrincipal = new JPanel();
		panelPrincipal.setBounds(0, 0, 722, 496);
		panelPrincipal.setBackground(UIManager.getColor("Panel.background"));
		panelPrincipal.setBorder(new EmptyBorder(20, 30, 20, 30));
		add(panelPrincipal);
		panelPrincipal.setLayout(null);

		JPanel panelSuperior = new JPanel(new GridLayout(1, 2, 30, 0));
		panelSuperior.setBounds(30, 20, 636, 359);
		panelSuperior.setOpaque(false);
		panelPrincipal.add(panelSuperior);

		JPanel panelDatos = new JPanel();
		panelDatos.setBorder(new LineBorder(new Color(180, 180, 180)));
		panelDatos.setBackground(UIManager.getColor("Panel.background"));
		panelSuperior.add(panelDatos);

		JPanel panelDatosInterior = new JPanel();
		panelDatosInterior.setBounds(1, 1, 290, 357);
		panelDatosInterior.setBackground(UIManager.getColor("Panel.background"));
		panelDatosInterior.setLayout(new BoxLayout(panelDatosInterior, BoxLayout.Y_AXIS));
		panelDatosInterior.setBorder(new EmptyBorder(25, 30, 25, 30));
		panelDatosInterior.setBackground(UIManager.getColor("Panel.background"));

		JLabel lblTituloDatos = new JLabel("Datos de la Reservación");
		lblTituloDatos.setForeground(Color.BLACK);
		lblTituloDatos.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblTituloDatos.setAlignmentX(Component.LEFT_ALIGNMENT);
		panelDatosInterior.add(lblTituloDatos);
		panelDatosInterior.add(Box.createVerticalStrut(25));

		lblId = new JLabel("ID: ");
		lblCliente = new JLabel("Cliente: ");
		lblHabitacion = new JLabel("Habitacion: ");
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
		panelDatos.setLayout(null);

		panelDatos.add(panelDatosInterior);

		JPanel panelGestion = new JPanel();
		panelGestion.setBorder(new LineBorder(new Color(180, 180, 180)));
		panelGestion.setBackground(UIManager.getColor("Panel.background"));
		panelSuperior.add(panelGestion);
		panelGestion.setLayout(null);

		JPanel pnlForm = new JPanel(null);
		pnlForm.setBounds(1, 1, 302, 240);
		pnlForm.setBackground(UIManager.getColor("Panel.background"));
		pnlForm.setPreferredSize(new Dimension(0, 240));

		lblGestion = new JLabel("Gestionar Alimentos");
		lblGestion.setForeground(Color.BLACK);
		lblGestion.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblGestion.setBounds(15, 15, 250, 30);
		pnlForm.add(lblGestion);

		lblCat = new JLabel("Categoria");
		lblCat.setForeground(Color.BLACK);
		lblCat.setBounds(15, 60, 80, 25);
		pnlForm.add(lblCat);
		cbCategoria = new JComboBox<>();
		cbCategoria.setBounds(100, 58, 165, 25);
		pnlForm.add(cbCategoria);

		lblAli = new JLabel("Alimento");
		lblAli.setForeground(Color.BLACK);
		lblAli.setBounds(15, 95, 80, 25);
		pnlForm.add(lblAli);
		cbAlimento = new JComboBox<>();
		cbAlimento.setBounds(100, 93, 165, 25);
		pnlForm.add(cbAlimento);

		lblCant = new JLabel("Cantidad");
		lblCant.setForeground(Color.BLACK);
		lblCant.setBounds(15, 130, 80, 25);
		pnlForm.add(lblCant);

		lblSubtotalValor = new JLabel("Subtotal: 0");
		lblSubtotalValor.setForeground(Color.BLACK);
		lblSubtotalValor.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblSubtotalValor.setBounds(15, 170, 150, 28);
		pnlForm.add(lblSubtotalValor);

		btnAgregar = new JButton("Agregar");
		btnAgregar.setForeground(UIManager.getColor("Button.foreground"));
		btnAgregar.setBounds(155, 170, 110, 30);
		btnAgregar.setBackground(UIManager.getColor("Button.background"));
		pnlForm.add(btnAgregar);

		panelGestion.add(pnlForm);
		
		spinnerCantidad = new JSpinner();
		spinnerCantidad.setBounds(100, 131, 165, 22);
		pnlForm.add(spinnerCantidad);

		JPanel panelTabla = new JPanel(new BorderLayout());
		panelTabla.setBounds(1, 241, 302, 71);
		panelTabla.setBorder(new EmptyBorder(5, 15, 5, 15));
		panelTabla.setOpaque(false);

		modeloTabla = new DefaultTableModel(new Object[][] {}, new String[] { "ID", "Alimento", "Precio" }) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		tableAlimentos = new JTable(modeloTabla);
		tableAlimentos.setRowHeight(24);
		tableAlimentos.setBackground(UIManager.getColor("Table.background"));
		tableAlimentos.setForeground(UIManager.getColor("Table.foreground"));
		tableAlimentos.getTableHeader().setBackground(UIManager.getColor("TableHeader.background"));
		tableAlimentos.getTableHeader().setForeground(UIManager.getColor("TableHeader.foreground"));

		scroll = new JScrollPane(tableAlimentos);
		scroll.setForeground(Color.BLACK);
		scroll.setPreferredSize(new Dimension(0, 120));
		panelTabla.add(scroll, BorderLayout.CENTER);
		panelGestion.add(panelTabla);

		panelEliminar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 8));
		panelEliminar.setBounds(1, 312, 302, 46);
		panelEliminar.setOpaque(false);
		btnEliminar = new JButton("Eliminar");
		btnEliminar.setForeground(UIManager.getColor("Button.foreground"));
		btnEliminar.setPreferredSize(new Dimension(110, 30));
		btnEliminar.setBackground(UIManager.getColor("Button.background"));
		panelEliminar.add(btnEliminar);
		panelGestion.add(panelEliminar);

		JPanel panelSouth = new JPanel();
		panelSouth.setBounds(30, 399, 636, 77);
		panelSouth.setBackground(UIManager.getColor("Panel.background"));
		panelSouth.setBorder(
				new TitledBorder(null, "", TitledBorder.LEADING, TitledBorder.TOP, null, null));
		panelPrincipal.add(panelSouth);
		panelSouth.setLayout(null);

		lblTotalValor = new JLabel("Total Alimentos: 0");
		lblTotalValor.setForeground(Color.BLACK);
		lblTotalValor.setBounds(1, 1, 251, 75);
		lblTotalValor.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblTotalValor.setBorder(new EmptyBorder(0, 20, 0, 0));
		panelSouth.add(lblTotalValor);

		JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 20));
		panelBotones.setBounds(329, 1, 307, 75);
		panelBotones.setOpaque(false);

		btnGuardar = new JButton("Guardar");
		btnGuardar.setForeground(UIManager.getColor("Button.foreground"));
		btnGuardar.setPreferredSize(new Dimension(120, 35));
		btnGuardar.setBackground(UIManager.getColor("Button.background"));
		panelBotones.add(btnGuardar);

		btnCancelar = new JButton("Cancelar");
		btnCancelar.setForeground(UIManager.getColor("Button.foreground"));
		btnCancelar.setPreferredSize(new Dimension(120, 35));
		btnCancelar.setBackground(UIManager.getColor("Button.background"));
		panelBotones.add(btnCancelar);

		panelSouth.add(panelBotones);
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

	public JComboBox<String> getCbCategoria() {
		return cbCategoria;
	}

	public JComboBox<String> getCbAlimento() {
		return cbAlimento;
	}

	public JTable getTableAlimentos() {
		return tableAlimentos;
	}

	public JSpinner getSpinnerCantidad() {
		return spinnerCantidad;
	}

	public void setSpinnerCantidad(JSpinner spinnerCantidad) {
		this.spinnerCantidad = spinnerCantidad;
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