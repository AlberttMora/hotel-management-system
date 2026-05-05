package com.gestionhoteleria.mvc.views;

import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.JTable;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import java.awt.BorderLayout;
import javax.swing.JScrollPane;
import java.awt.Font;
import javax.swing.UIManager;
import javax.swing.JLabel;
import com.toedter.calendar.JDateChooser;
import javax.swing.JButton;
import javax.swing.border.LineBorder;
import java.awt.SystemColor;

public class PanelReportes extends JPanel {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JTable tableClientes;
	private DefaultTableModel modeloClientes; //[AM] faltaban los modelos
	private DefaultTableModel modeloAlimentos;
	private JTable tableAlimentos;
	private JPanel panelInferior;
	private JLabel lblReservaciones;
	private JLabel lblTotalAlimentos;
	private JLabel lblTotal;
	private JLabel lblTotalFinal;
	private JLabel lblTotalAli;
	private JPanel pnlAlimentos;
	private JPanel pnlClientes;
	private JScrollPane scrollPane;
	private JScrollPane scrollPane_1;
	private JDateChooser dtFechaInicio;
	private JDateChooser dtFechaFin;
	private JLabel lblTotalReservas;
	private JLabel lblTotalHospedaje;
	private JLabel lblTotalReservaciones;
	private JButton btnCargar;
	private JLabel lblHasta;
	private JLabel lblDesde;

	/**
	 * Create the panel.
	 */
	public PanelReportes() {
		setBackground(UIManager.getColor("Panel.background"));		
		setLayout(null);
		
		pnlClientes = new JPanel();
		pnlClientes.setBackground(UIManager.getColor("Panel.background"));
		pnlClientes.setBorder(new TitledBorder(UIManager.getBorder("TitledBorder.border"), "Clientes Frecuentes", TitledBorder.CENTER, TitledBorder.BELOW_TOP, null, new Color(0, 0, 0)));
		pnlClientes.setBounds(27, 13, 327, 242);
		add(pnlClientes);
		pnlClientes.setLayout(new BorderLayout(0, 0));
		
		scrollPane = new JScrollPane();
		pnlClientes.add(scrollPane, BorderLayout.CENTER);
		
		tableClientes = new JTable();
		tableClientes.setBackground(UIManager.getColor("Button.light"));
		scrollPane.setViewportView(tableClientes);
		
		pnlAlimentos = new JPanel();
		pnlAlimentos.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 13));
		pnlAlimentos.setBackground(UIManager.getColor("Panel.background"));
		pnlAlimentos.setBorder(new TitledBorder(UIManager.getBorder("TitledBorder.border"), "Alimentos Mas Consumidos", TitledBorder.CENTER, TitledBorder.BELOW_TOP, null, new Color(0, 0, 0)));
		pnlAlimentos.setBounds(377, 13, 327, 242);
		add(pnlAlimentos);
		pnlAlimentos.setLayout(new BorderLayout(0, 0));
		
		scrollPane_1 = new JScrollPane();
		pnlAlimentos.add(scrollPane_1, BorderLayout.CENTER);
		
		tableAlimentos = new JTable();
		scrollPane_1.setViewportView(tableAlimentos);
		
		modeloClientes = new DefaultTableModel();
		tableClientes.setModel(modeloClientes);

		modeloAlimentos = new DefaultTableModel();
		tableAlimentos.setModel(modeloAlimentos);
		
		panelInferior = new JPanel();
		panelInferior.setBackground(UIManager.getColor("Panel.background"));
		panelInferior.setFont(new Font("Arial", Font.BOLD, 17));
		panelInferior.setForeground(new Color(0, 0, 0));
		panelInferior.setBorder(new TitledBorder(UIManager.getBorder("TitledBorder.border"), "Ventas Totales", TitledBorder.LEADING, TitledBorder.BELOW_TOP, null, new Color(0, 0, 0)));
		panelInferior.setBounds(27, 281, 679, 215);
		add(panelInferior);
		panelInferior.setLayout(null);
		
		lblDesde = new JLabel("Fecha inicio:");
		lblDesde.setForeground(Color.BLACK);
		lblDesde.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblDesde.setBounds(12, 61, 78, 16);
		panelInferior.add(lblDesde);
		
		lblHasta = new JLabel("Fecha fin:");
		lblHasta.setForeground(Color.BLACK);
		lblHasta.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblHasta.setBounds(12, 104, 69, 16);
		panelInferior.add(lblHasta);
		
		dtFechaInicio = new JDateChooser();
		dtFechaInicio.setBounds(93, 59, 112, 20);
		panelInferior.add(dtFechaInicio);
		
		dtFechaFin = new JDateChooser();
		dtFechaFin.setBounds(78, 100, 127, 20);
		panelInferior.add(dtFechaFin);
		
		btnCargar = new JButton("Cargar");
		btnCargar.setBorderPainted(false);
		btnCargar.setBackground(UIManager.getColor("Button.shadow"));
		btnCargar.setAutoscrolls(true);
		btnCargar.setBounds(127, 158, 78, 26);
		panelInferior.add(btnCargar);
		
		lblReservaciones = new JLabel("Reservaciones:");
		lblReservaciones.setForeground(Color.BLACK);
		lblReservaciones.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblReservaciones.setBounds(365, 60, 104, 16);
		panelInferior.add(lblReservaciones);
		
		lblTotalHospedaje = new JLabel("0");
		lblTotalHospedaje.setForeground(Color.BLACK);
		lblTotalHospedaje.setBounds(469, 61, 56, 16);
		panelInferior.add(lblTotalHospedaje);
		
		lblTotalReservaciones = new JLabel("Total Reservaciones:");
		lblTotalReservaciones.setForeground(Color.BLACK);
		lblTotalReservaciones.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblTotalReservaciones.setBounds(365, 80, 141, 16);
		panelInferior.add(lblTotalReservaciones);
		
		lblTotalAlimentos = new JLabel("Total Alimentos:");
		lblTotalAlimentos.setForeground(Color.BLACK);
		lblTotalAlimentos.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblTotalAlimentos.setBounds(365, 100, 112, 16);
		panelInferior.add(lblTotalAlimentos);
		
		lblTotal = new JLabel("Total:");
		lblTotal.setForeground(Color.BLACK);
		lblTotal.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblTotal.setBounds(365, 120, 56, 16);
		panelInferior.add(lblTotal);
		
		lblTotalReservas = new JLabel("$0.00");
		lblTotalReservas.setForeground(Color.BLACK);
		lblTotalReservas.setBounds(504, 80, 56, 16);
		panelInferior.add(lblTotalReservas);
		
		lblTotalAli = new JLabel("$0.00");
		lblTotalAli.setForeground(Color.BLACK);
		lblTotalAli.setBounds(473, 100, 56, 16);
		panelInferior.add(lblTotalAli);
		
		lblTotalFinal = new JLabel("$0.00");
		lblTotalFinal.setForeground(Color.BLACK);
		lblTotalFinal.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblTotalFinal.setBounds(407, 120, 56, 16);
		panelInferior.add(lblTotalFinal);

	}

	public JTable getTableClientes() {
		return tableClientes;
	}

	public void setTableClientes(JTable tableClientes) {
		this.tableClientes = tableClientes;
	}

	public JTable getTableAlimentos() {
		return tableAlimentos;
	}

	public void setTableAlimentos(JTable tableAlimentos) {
		this.tableAlimentos = tableAlimentos;
	}

	public JLabel getLblReservaciones() {
		return lblReservaciones;
	}

	public void setLblReservaciones(JLabel lblReservaciones) {
		this.lblReservaciones = lblReservaciones;
	}

	public JLabel getLblTotalAlimentos() {
		return lblTotalAlimentos;
	}

	public void setLblTotalAlimentos(JLabel lblTotalAlimentos) {
		this.lblTotalAlimentos = lblTotalAlimentos;
	}

	public JLabel getLblTotal() {
		return lblTotal;
	}

	public void setLblTotal(JLabel lblTotal) {
		this.lblTotal = lblTotal;
	}

	public JLabel getLblTotalFinal() {
		return lblTotalFinal;
	}

	public void setLblTotalFinal(JLabel lblTotalFinal) {
		this.lblTotalFinal = lblTotalFinal;
	}

	public JLabel getLblTotalAli() {
		return lblTotalAli;
	}

	public void setLblTotalAli(JLabel lblTotalAli) {
		this.lblTotalAli = lblTotalAli;
	}

	public JDateChooser getDtFechaInicio() {
		return dtFechaInicio;
	}

	public void setDtFechaInicio(JDateChooser dtFechaInicio) {
		this.dtFechaInicio = dtFechaInicio;
	}

	public JDateChooser getDtFechaFin() {
		return dtFechaFin;
	}

	public void setDtFechaFin(JDateChooser dtFechaFin) {
		this.dtFechaFin = dtFechaFin;
	}

	public JLabel getLblTotalReservas() {
		return lblTotalReservas;
	}

	public void setLblTotalReservas(JLabel lblTotalReservas) {
		this.lblTotalReservas = lblTotalReservas;
	}

	public JLabel getLblTotalHospedaje() {
		return lblTotalHospedaje;
	}

	public void setLblTotalHospedaje(JLabel lblTotalHospedaje) {
		this.lblTotalHospedaje = lblTotalHospedaje;
	}

	public JLabel getLblTotalReservaciones() {
		return lblTotalReservaciones;
	}

	public void setLblTotalReservaciones(JLabel lblTotalReservaciones) {
		this.lblTotalReservaciones = lblTotalReservaciones;
	}

	public JButton getBtnCargar() {
		return btnCargar;
	}

	public void setBtnCargar(JButton btnCargar) {
		this.btnCargar = btnCargar;
	}
	
	public DefaultTableModel getModeloClientes() {
	    return modeloClientes;
	}

	public DefaultTableModel getModeloAlimentos() {
	    return modeloAlimentos;
	}
	//holi
}
