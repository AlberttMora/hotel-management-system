package com.gestionhoteleria.mvc.views.reservaciones.show;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.BoxLayout;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.EtchedBorder;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

public class ResumenReservacion extends JPanel {
	
	private static final long serialVersionUID = 1L;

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
		setLayout(new BorderLayout(0, 0));
		
		JPanel panel_1 = new JPanel();
		panel_1.setPreferredSize(new Dimension(150, 50));
		panel_1.setBackground(new Color(80, 80, 80));
		panel_1.setLayout(new BorderLayout(0, 0));
		panel_1.setBorder(new EmptyBorder(8, 12, 8, 12));
		add(panel_1, BorderLayout.NORTH);

		JLabel lblTitulo = new JLabel("Hotel La Crika de Martha - Ver Reservación");
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblTitulo.setForeground(Color.WHITE);
		panel_1.add(lblTitulo, BorderLayout.WEST);

		JPanel panel = new JPanel();
		panel.setPreferredSize(new Dimension(150, 10));
		panel.setBackground(new Color(200, 200, 200));
		panel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 10));
		add(panel, BorderLayout.WEST);

		btnNuevaReserva = new JButton("Nueva Reservación");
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
		panel_2.setLayout(new BorderLayout(10, 10));
		panel_2.setBorder(new EmptyBorder(10, 10, 10, 10));
		add(panel_2, BorderLayout.CENTER);

		JPanel panel_3 = new JPanel();
		panel_3.setBackground(Color.WHITE);
		panel_3.setBorder(new TitledBorder(new EtchedBorder(), "Datos de la Reservación"));
		panel_3.setPreferredSize(new Dimension(250, 10));
		panel_3.setLayout(new GridLayout(7, 1, 0, 5));
		panel_2.add(panel_3, BorderLayout.WEST);

		lblId = new JLabel("ID:");
		panel_3.add(lblId);

		lblCliente = new JLabel("Cliente:");
		panel_3.add(lblCliente);

		lblHabitacion = new JLabel("Habitación:");
		panel_3.add(lblHabitacion);

		lblCapacidad = new JLabel("Capacidad:");
		panel_3.add(lblCapacidad);

		lblTarifa = new JLabel("Tarifa:");
		panel_3.add(lblTarifa);

		lblEntrada = new JLabel("Entrada:");
		panel_3.add(lblEntrada);

		lblSalida = new JLabel("Salida:");
		panel_3.add(lblSalida);

		JPanel panel_4 = new JPanel();
		panel_4.setLayout(new BorderLayout(10, 10));
		panel_2.add(panel_4, BorderLayout.CENTER);

		JPanel panel_tabla = new JPanel();
		panel_tabla.setBackground(Color.WHITE);
		panel_tabla.setBorder(new TitledBorder(new EtchedBorder(), "Alimentos"));
		panel_tabla.setLayout(new BorderLayout());

		modeloTabla = new DefaultTableModel(
				new Object[][] {},
				new String[] { "ID", "Producto", "Cantidad", "Subtotal" });

		tableAlimentos = new JTable(modeloTabla);
		panel_tabla.add(new JScrollPane(tableAlimentos), BorderLayout.CENTER);

		panel_4.add(panel_tabla, BorderLayout.CENTER);

		JPanel panel_5 = new JPanel();
		panel_5.setBackground(Color.WHITE);
		panel_5.setBorder(new TitledBorder(new EtchedBorder(), "Resumen"));
		panel_5.setLayout(new GridLayout(6, 1, 0, 5));

		lblPersonas = new JLabel("Cantidad de Personas:");
		panel_5.add(lblPersonas);

		lblNoches = new JLabel("Cantidad de Noches:");
		panel_5.add(lblNoches);

		lblCostoNoche = new JLabel("Costo por Noche:");
		panel_5.add(lblCostoNoche);

		lblTotalHospedaje = new JLabel("Total Hospedaje:");
		panel_5.add(lblTotalHospedaje);

		lblTotalAlimentos = new JLabel("Total Alimentos:");
		panel_5.add(lblTotalAlimentos);

		lblTotalFinal = new JLabel("TOTAL:");
		lblTotalFinal.setFont(new Font("Tahoma", Font.BOLD, 16));
		panel_5.add(lblTotalFinal);

		panel_4.add(panel_5, BorderLayout.SOUTH);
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
		lblCapacidad.setText("Capacidad: " + val); 
		}
	
	public void setTarifa(String val) { 
		lblTarifa.setText("Tarifa: " + val); 
		}
	
	public void setEntrada(String val) { 
		lblEntrada.setText("Entrada: " + val); 
		}
	
	public void setSalida(String val) { 
		lblSalida.setText("Salida: " + val); 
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
		lblTotalHospedaje.setText("Total Hospedaje: " + val); 
		}
	
	public void setTotalAlimentos(String val) { 
		lblTotalAlimentos.setText("Total Alimentos: " + val); 
		}
	
	public void setTotalFinal(String val) { 
		lblTotalFinal.setText("TOTAL: " + val); 
		}

	public JTable getTableAlimentos() { 
		return tableAlimentos; 
		}
	
	public DefaultTableModel getModeloTabla() { 
		return modeloTabla; 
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
