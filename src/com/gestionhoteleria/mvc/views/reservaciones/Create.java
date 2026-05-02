package com.gestionhoteleria.mvc.views.reservaciones;

import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.border.TitledBorder;

import com.toedter.calendar.JDateChooser;

import javax.swing.UIManager;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Font;

public class Create extends JPanel {
	private static final long serialVersionUID = 1L;
	private JDateChooser dtFechaEntrada;
	private JLabel lblFechaSalida;
	private JDateChooser dtFechaSalida;
	private JLabel lblFechaEntrada;
	private JComboBox<String> cbxHabitacion;
	private JLabel lblHabitacion;
	private JPanel panel;
	private JTextField txtCliente;
	private JTextField txtPersonas;
	private JLabel lblDisponible;
	private JLabel lblCapacidad;
	private JPanel Requisitos;
	private JLabel lblCantidadDePersonas;
	private JLabel lblCantidadDeNoches;
	private JLabel lblCostoPorNoche;
	private JLabel lblCostoTotalHospedaje;
	private JButton btnReservar;
	private JButton btnCancelar;
	private JLabel lblHabitacion_1;
	private JLabel lblCapacidadMaxima;
	private JLabel lblTarifaPorPersona;
	private JLabel lblFechaEntrada_1;
	private JLabel lblFechaSalida_1;
	private JLabel lblHabiResultado;
	private JLabel lblCapacidadR;
	private JLabel lblTarifaR;

	public Create() {
		setBackground(UIManager.getColor("Button.disabledShadow"));
		setLayout(null);

		panel = new JPanel();
		panel.setBackground(UIManager.getColor("Button.highlight"));
		panel.setBorder(new TitledBorder(null, "Datos de la Reservacion", TitledBorder.LEADING, TitledBorder.BELOW_TOP,
				null, null));
		panel.setBounds(12, 13, 240, 191);
		add(panel);
		panel.setLayout(null);

		lblHabitacion = new JLabel("Habitacion:");
		lblHabitacion.setBounds(12, 40, 69, 16);
		panel.add(lblHabitacion);

		cbxHabitacion = new JComboBox<String>();
		cbxHabitacion.setBounds(79, 40, 115, 15);
		panel.add(cbxHabitacion);

		lblFechaEntrada = new JLabel("Fecha Entrada:");
		lblFechaEntrada.setBounds(12, 62, 87, 16);
		panel.add(lblFechaEntrada);

		lblFechaSalida = new JLabel("Fecha Salida:");
		lblFechaSalida.setBounds(12, 85, 78, 16);
		panel.add(lblFechaSalida);

		dtFechaEntrada = new JDateChooser();
		dtFechaEntrada.setBounds(99, 62, 95, 16);
		panel.add(dtFechaEntrada);

		dtFechaSalida = new JDateChooser();
		dtFechaSalida.setBounds(99, 85, 95, 16);
		panel.add(dtFechaSalida);

		JLabel lblCliente = new JLabel("Cliente:");
		lblCliente.setBounds(12, 124, 56, 16);
		panel.add(lblCliente);

		JLabel lblPersonas = new JLabel("Personas:");
		lblPersonas.setBounds(12, 148, 62, 16);
		panel.add(lblPersonas);

		txtCliente = new JTextField();
		txtCliente.setBounds(59, 124, 116, 16);
		panel.add(txtCliente);
		txtCliente.setColumns(10);

		txtPersonas = new JTextField();
		txtPersonas.setColumns(10);
		txtPersonas.setBounds(69, 148, 116, 16);
		panel.add(txtPersonas);

		Requisitos = new JPanel();
		Requisitos.setBackground(UIManager.getColor("Button.highlight"));
		Requisitos.setBorder(new TitledBorder(null, "Requisitos de la Reservacion", TitledBorder.CENTER,
				TitledBorder.BELOW_TOP, null, null));
		Requisitos.setBounds(264, 13, 207, 191);
		add(Requisitos);
		Requisitos.setLayout(null);

		lblDisponible = new JLabel("Habitacion Disponible");
		lblDisponible.setBounds(12, 39, 183, 16);
		Requisitos.add(lblDisponible);

		lblCapacidad = new JLabel("Capacidad Maxima");
		lblCapacidad.setBounds(12, 72, 183, 16);
		Requisitos.add(lblCapacidad);

		JPanel panel_1 = new JPanel();
		panel_1.setBackground(UIManager.getColor("Button.highlight"));
		panel_1.setBorder(new TitledBorder(UIManager.getBorder("TitledBorder.border"), "Finalizar Reservacion",
				TitledBorder.LEFT, TitledBorder.BELOW_TOP, null, new Color(0, 0, 0)));
		panel_1.setBounds(12, 217, 493, 153);
		add(panel_1);
		panel_1.setLayout(null);

		// ---- Columna izquierda ----
		lblHabitacion_1 = new JLabel("Habitacion:");
		lblHabitacion_1.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblHabitacion_1.setBounds(12, 30, 90, 16);
		panel_1.add(lblHabitacion_1);

		lblHabiResultado = new JLabel("");
		lblHabiResultado.setBounds(105, 30, 100, 16);
		panel_1.add(lblHabiResultado);

		lblCapacidadMaxima = new JLabel("Capacidad Maxima:");
		lblCapacidadMaxima.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblCapacidadMaxima.setBounds(12, 50, 118, 16);
		panel_1.add(lblCapacidadMaxima);

		lblCapacidadR = new JLabel("0");
		lblCapacidadR.setBounds(133, 50, 56, 16);
		panel_1.add(lblCapacidadR);

		lblTarifaPorPersona = new JLabel("Tarifa por persona por noche:");
		lblTarifaPorPersona.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblTarifaPorPersona.setBounds(12, 70, 190, 16);
		panel_1.add(lblTarifaPorPersona);

		lblTarifaR = new JLabel("");
		lblTarifaR.setBounds(205, 70, 60, 16);
		panel_1.add(lblTarifaR);

		lblFechaEntrada_1 = new JLabel("Fecha Entrada:");
		lblFechaEntrada_1.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblFechaEntrada_1.setBounds(12, 90, 200, 16);
		panel_1.add(lblFechaEntrada_1);

		lblFechaSalida_1 = new JLabel("Fecha Salida:");
		lblFechaSalida_1.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblFechaSalida_1.setBounds(12, 110, 200, 16);
		panel_1.add(lblFechaSalida_1);

		// ---- Columna derecha ----
		lblCantidadDePersonas = new JLabel("Cantidad de Personas:");
		lblCantidadDePersonas.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblCantidadDePersonas.setBounds(270, 30, 210, 16);
		panel_1.add(lblCantidadDePersonas);

		lblCantidadDeNoches = new JLabel("Cantidad de Noches:");
		lblCantidadDeNoches.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblCantidadDeNoches.setBounds(270, 50, 210, 16);
		panel_1.add(lblCantidadDeNoches);

		lblCostoPorNoche = new JLabel("Costo por Noche:");
		lblCostoPorNoche.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblCostoPorNoche.setBounds(270, 70, 210, 16);
		panel_1.add(lblCostoPorNoche);

		lblCostoTotalHospedaje = new JLabel("Costo Total Hospedaje:");
		lblCostoTotalHospedaje.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblCostoTotalHospedaje.setBounds(270, 90, 210, 16);
		panel_1.add(lblCostoTotalHospedaje);

		btnReservar = new JButton("Reservar");
		btnReservar.setBounds(270, 118, 86, 25);
		panel_1.add(btnReservar);

		btnCancelar = new JButton("Cancelar");
		btnCancelar.setBounds(368, 118, 85, 25);
		panel_1.add(btnCancelar);
	}

	public JDateChooser getDtFechaEntrada() {
		return dtFechaEntrada;
	}

	public void setDtFechaEntrada(JDateChooser dtFechaEntrada) {
		this.dtFechaEntrada = dtFechaEntrada;
	}

	public JLabel getLblFechaSalida() {
		return lblFechaSalida;
	}

	public void setLblFechaSalida(JLabel lblFechaSalida) {
		this.lblFechaSalida = lblFechaSalida;
	}

	public JDateChooser getDtFechaSalida() {
		return dtFechaSalida;
	}

	public void setDtFechaSalida(JDateChooser dtFechaSalida) {
		this.dtFechaSalida = dtFechaSalida;
	}

	public JLabel getLblFechaEntrada() {
		return lblFechaEntrada;
	}

	public void setLblFechaEntrada(JLabel lblFechaEntrada) {
		this.lblFechaEntrada = lblFechaEntrada;
	}

	public JComboBox<String> getCbxHabitacion() {
		return cbxHabitacion;
	}

	public void setCbxHabitacion(JComboBox<String> cbxHabitacion) {
		this.cbxHabitacion = cbxHabitacion;
	}

	public JTextField getTxtCliente() {
		return txtCliente;
	}

	public void setTxtCliente(JTextField txtCliente) {
		this.txtCliente = txtCliente;
	}

	public JTextField getTxtPersonas() {
		return txtPersonas;
	}

	public void setTxtPersonas(JTextField txtPersonas) {
		this.txtPersonas = txtPersonas;
	}

	public JLabel getLblFechaEntrada_1() {
		return lblFechaEntrada_1;
	}

	public void setLblFechaEntrada_1(JLabel lblFechaEntrada_1) {
		this.lblFechaEntrada_1 = lblFechaEntrada_1;
	}

	public JLabel getLblFechaSalida_1() {
		return lblFechaSalida_1;
	}

	public void setLblFechaSalida_1(JLabel lblFechaSalida_1) {
		this.lblFechaSalida_1 = lblFechaSalida_1;
	}

	public JButton getBtnReservar() {
		return btnReservar;
	}

	public void setBtnReservar(JButton btnReservar) {
		this.btnReservar = btnReservar;
	}

	public JButton getBtnCancelar() {
		return btnCancelar;
	}

	public void setBtnCancelar(JButton btnCancelar) {
		this.btnCancelar = btnCancelar;
	}

	public JLabel getLblHabiResultado() {
		return lblHabiResultado;
	}

	public void setLblHabiResultado(JLabel lblHabiResultado) {
		this.lblHabiResultado = lblHabiResultado;
	}

	public JLabel getLblCapacidadR() {
		return lblCapacidadR;
	}

//jaja
	public void setLblCapacidadR(JLabel lblCapacidadR) {
		this.lblCapacidadR = lblCapacidadR;
	}

	public JLabel getLblTarifaR() {
		return lblTarifaR;
	}

	public void setLblTarifaR(JLabel lblTarifaR) {
		this.lblTarifaR = lblTarifaR;
	}
	
	public JLabel getLblDisponible() {
	    return lblDisponible;
	}

	public JLabel getLblCapacidad() {
	    return lblCapacidad;
	}

	public JLabel getLblCantidadDePersonas() {
	    return lblCantidadDePersonas;
	}

	public JLabel getLblCantidadDeNoches() {
	    return lblCantidadDeNoches;
	}

	public JLabel getLblCostoPorNoche() {
	    return lblCostoPorNoche;
	}

	public JLabel getLblCostoTotalHospedaje() {
	    return lblCostoTotalHospedaje;
	}

}