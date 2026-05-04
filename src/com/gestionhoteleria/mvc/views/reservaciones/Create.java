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
import java.awt.SystemColor;
import javax.swing.border.EmptyBorder;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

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
	private JPanel panelFinalizarReservacion;
	private JSpinner spinnerPersonas;

	public Create() {
		setBackground(UIManager.getColor("Button.disabledShadow"));
		setLayout(null);

		panel = new JPanel();
		panel.setBackground(UIManager.getColor("Button.highlight"));
		panel.setBorder(new TitledBorder(UIManager.getBorder("TitledBorder.border"), "Datos de la Reservacion", TitledBorder.CENTER, TitledBorder.BELOW_TOP, null, SystemColor.text));
		panel.setBounds(43, 13, 365, 260);
		add(panel);
		panel.setLayout(null);

		lblHabitacion = new JLabel("Habitacion:");
		lblHabitacion.setBounds(12, 40, 69, 16);
		panel.add(lblHabitacion);

		cbxHabitacion = new JComboBox<String>();
		cbxHabitacion.setBounds(79, 37, 128, 22);
		panel.add(cbxHabitacion);

		lblFechaEntrada = new JLabel("Fecha Entrada:");
		lblFechaEntrada.setBounds(12, 74, 87, 16);
		panel.add(lblFechaEntrada);

		lblFechaSalida = new JLabel("Fecha Salida:");
		lblFechaSalida.setBounds(12, 106, 78, 16);
		panel.add(lblFechaSalida);

		dtFechaEntrada = new JDateChooser();
		dtFechaEntrada.setBounds(89, 68, 115, 22);
		panel.add(dtFechaEntrada);

		dtFechaSalida = new JDateChooser();
		dtFechaSalida.setBounds(79, 100, 128, 22);
		panel.add(dtFechaSalida);

		JLabel lblCliente = new JLabel("Cliente:");
		lblCliente.setBounds(12, 170, 56, 16);
		panel.add(lblCliente);

		JLabel lblPersonas = new JLabel("Personas:");
		lblPersonas.setBounds(12, 199, 62, 16);
		panel.add(lblPersonas);

		txtCliente = new JTextField();
		txtCliente.setBounds(57, 168, 115, 22);
		panel.add(txtCliente);
		txtCliente.setColumns(10);
		
		spinnerPersonas = new JSpinner();
		spinnerPersonas.setModel(new SpinnerNumberModel(new Integer(1), new Integer(1), null, new Integer(1)));
		spinnerPersonas.setBounds(69, 196, 103, 22);
		panel.add(spinnerPersonas);

		Requisitos = new JPanel();
		Requisitos.setBackground(UIManager.getColor("Button.highlight"));
		Requisitos.setBorder(new TitledBorder(null, "Requisitos de la Reservacion", TitledBorder.CENTER,
				TitledBorder.BELOW_TOP, null, null));
		Requisitos.setBounds(430, 13, 267, 260);
		add(Requisitos);
		Requisitos.setLayout(null);

		lblDisponible = new JLabel("Habitacion Disponible");
		lblDisponible.setBounds(12, 60, 183, 16);
		Requisitos.add(lblDisponible);

		lblCapacidad = new JLabel("Capacidad Maxima");
		lblCapacidad.setBounds(12, 89, 183, 16);
		Requisitos.add(lblCapacidad);

		panelFinalizarReservacion = new JPanel();
		panelFinalizarReservacion.setForeground(SystemColor.textHighlightText);
		panelFinalizarReservacion.setBackground(new Color(255, 255, 255));
		panelFinalizarReservacion.setBorder(new TitledBorder(UIManager.getBorder("TitledBorder.border"), "Finalizar Reservacion",
				TitledBorder.LEFT, TitledBorder.BELOW_TOP, null, new Color(0, 0, 0)));
		panelFinalizarReservacion.setBounds(43, 292, 654, 205);
		add(panelFinalizarReservacion);
		panelFinalizarReservacion.setLayout(null);

		// ---- Columna izquierda ----
		lblHabitacion_1 = new JLabel("Habitacion:");
		lblHabitacion_1.setForeground(SystemColor.desktop);
		lblHabitacion_1.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblHabitacion_1.setBounds(12, 30, 90, 16);
		panelFinalizarReservacion.add(lblHabitacion_1);

		lblHabiResultado = new JLabel("");
		lblHabiResultado.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblHabiResultado.setForeground(SystemColor.desktop);
		lblHabiResultado.setBounds(89, 30, 100, 16);
		panelFinalizarReservacion.add(lblHabiResultado);

		lblCapacidadMaxima = new JLabel("Capacidad Maxima:");
		lblCapacidadMaxima.setForeground(SystemColor.desktop);
		lblCapacidadMaxima.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblCapacidadMaxima.setBounds(12, 50, 132, 16);
		panelFinalizarReservacion.add(lblCapacidadMaxima);

		lblCapacidadR = new JLabel("0");
		lblCapacidadR.setForeground(SystemColor.desktop);
		lblCapacidadR.setBounds(140, 50, 56, 16);
		panelFinalizarReservacion.add(lblCapacidadR);

		lblTarifaPorPersona = new JLabel("Tarifa por persona por noche:");
		lblTarifaPorPersona.setForeground(SystemColor.desktop);
		lblTarifaPorPersona.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblTarifaPorPersona.setBounds(12, 70, 200, 16);
		panelFinalizarReservacion.add(lblTarifaPorPersona);

		lblTarifaR = new JLabel("");
		lblTarifaR.setForeground(SystemColor.desktop);
		lblTarifaR.setBounds(205, 70, 60, 16);
		panelFinalizarReservacion.add(lblTarifaR);

		lblFechaEntrada_1 = new JLabel("Fecha Entrada:");
		lblFechaEntrada_1.setForeground(SystemColor.desktop);
		lblFechaEntrada_1.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblFechaEntrada_1.setBounds(12, 90, 200, 16);
		panelFinalizarReservacion.add(lblFechaEntrada_1);

		lblFechaSalida_1 = new JLabel("Fecha Salida:");
		lblFechaSalida_1.setForeground(SystemColor.desktop);
		lblFechaSalida_1.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblFechaSalida_1.setBounds(12, 110, 177, 16);
		panelFinalizarReservacion.add(lblFechaSalida_1);

		// ---- Columna derecha ----
		lblCantidadDePersonas = new JLabel("Cantidad de Personas:");
		lblCantidadDePersonas.setForeground(SystemColor.desktop);
		lblCantidadDePersonas.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblCantidadDePersonas.setBounds(315, 30, 217, 16);
		panelFinalizarReservacion.add(lblCantidadDePersonas);

		lblCantidadDeNoches = new JLabel("Cantidad de Noches:");
		lblCantidadDeNoches.setForeground(SystemColor.desktop);
		lblCantidadDeNoches.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblCantidadDeNoches.setBounds(315, 50, 194, 16);
		panelFinalizarReservacion.add(lblCantidadDeNoches);

		lblCostoPorNoche = new JLabel("Costo por Noche:");
		lblCostoPorNoche.setForeground(SystemColor.desktop);
		lblCostoPorNoche.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblCostoPorNoche.setBounds(315, 70, 194, 16);
		panelFinalizarReservacion.add(lblCostoPorNoche);

		lblCostoTotalHospedaje = new JLabel("Costo Total Hospedaje:");
		lblCostoTotalHospedaje.setForeground(SystemColor.desktop);
		lblCostoTotalHospedaje.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblCostoTotalHospedaje.setBounds(315, 90, 231, 16);
		panelFinalizarReservacion.add(lblCostoTotalHospedaje);

		btnReservar = new JButton("Reservar");
		btnReservar.setBounds(315, 134, 86, 25);
		panelFinalizarReservacion.add(btnReservar);

		btnCancelar = new JButton("Cancelar");
		btnCancelar.setBounds(413, 134, 85, 25);
		panelFinalizarReservacion.add(btnCancelar);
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
	
public JSpinner getSpinnerPersonas() {
		return spinnerPersonas;
	}

	public void setSpinnerPersonas(JSpinner spinnerPersonas) {
		this.spinnerPersonas = spinnerPersonas;
	}

	//s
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