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

        JPanel panelPrincipal = new JPanel(new BorderLayout(30, 20));
        panelPrincipal.setBackground(Color.WHITE);
        panelPrincipal.setBorder(new EmptyBorder(20, 30, 20, 30));
        add(panelPrincipal, BorderLayout.CENTER);

        // ====================== PANEL SUPERIOR ======================
        JPanel panelSuperior = new JPanel(new GridLayout(1, 2, 30, 0));
        panelSuperior.setOpaque(false);
        panelPrincipal.add(panelSuperior, BorderLayout.CENTER);

        // ====================== PANEL IZQUIERDO - Datos ======================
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
        panelDatosInterior.add(Box.createVerticalStrut(20));

        lblId = new JLabel("ID: ");
        lblCliente = new JLabel("Cliente: ");
        lblHabitacion = new JLabel("Habitación: ");
        lblCapacidad = new JLabel("Capacidad Máxima: ");
        lblTarifa = new JLabel("Tarifa por persona por noche: ");
        lblEntrada = new JLabel("Fecha de Entrada: ");
        lblSalida = new JLabel("Fecha de Salida: ");

        JLabel[] labelsDatos = {lblId, lblCliente, lblHabitacion, lblCapacidad, lblTarifa, lblEntrada, lblSalida};
        for (JLabel lbl : labelsDatos) {
            lbl.setFont(new Font("Tahoma", Font.BOLD, 14));
            lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
            panelDatosInterior.add(lbl);
            panelDatosInterior.add(Box.createVerticalStrut(8));
        }

        panelDatos.add(panelDatosInterior, BorderLayout.CENTER);

        // Botón Editar
        btnEditar = new JButton("Editar");
        btnEditar.setPreferredSize(new Dimension(100, 35));
        JPanel panelBtnEditar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBtnEditar.setBackground(Color.WHITE);
        panelBtnEditar.add(btnEditar);
        panelDatos.add(panelBtnEditar, BorderLayout.SOUTH);

        // ====================== PANEL DERECHO - Alimentos ======================
        JPanel panelAlimentos = new JPanel(new BorderLayout());
        panelAlimentos.setBorder(new LineBorder(new Color(180, 180, 180)));
        panelAlimentos.setBackground(Color.WHITE);
        panelSuperior.add(panelAlimentos);

        // Tabla
        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBorder(new EmptyBorder(10, 20, 10, 20));
        panelTabla.setBackground(Color.WHITE);

        modeloTabla = new DefaultTableModel(
            new Object[][] {},
            new String[] { "ID", "Producto", "Cantidad", "Subtotal" }
        );

        tableAlimentos = new JTable(modeloTabla);
        tableAlimentos.setRowHeight(26);
        panelTabla.add(new JScrollPane(tableAlimentos), BorderLayout.CENTER);

        panelAlimentos.add(panelTabla, BorderLayout.CENTER);

        // Botón Alimentos
        btnAlimentos = new JButton("Alimentos");
        btnAlimentos.setPreferredSize(new Dimension(120, 35));
        JPanel panelBtnAlimentos = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelBtnAlimentos.setBackground(Color.WHITE);
        panelBtnAlimentos.add(btnAlimentos);
        panelAlimentos.add(panelBtnAlimentos, BorderLayout.SOUTH);

        // ====================== PANEL INFERIOR - Resumen ======================
        JPanel panelResumen = new JPanel();
        panelResumen.setBackground(Color.WHITE);
        panelResumen.setBorder(new LineBorder(new Color(180, 180, 180)));
        panelResumen.setLayout(new GridLayout(6, 1, 0, 8));
        panelResumen.setBorder(new CompoundBorder(new EmptyBorder(15, 30, 20, 30), new LineBorder(new Color(180, 180, 180))));

        lblPersonas = new JLabel("Cantidad de Personas: ");
        lblNoches = new JLabel("Cantidad de Noches: ");
        lblCostoNoche = new JLabel("Costo por Noche: ");
        lblTotalHospedaje = new JLabel("Costo Total Hospedaje: ");
        lblTotalAlimentos = new JLabel("Costo Total Alimentos: ");
        lblTotalFinal = new JLabel("Total: ");

        JLabel[] resumenLabels = {lblPersonas, lblNoches, lblCostoNoche, lblTotalHospedaje, lblTotalAlimentos, lblTotalFinal};
        for (JLabel lbl : resumenLabels) {
            lbl.setFont(new Font("Tahoma", Font.BOLD, 14));
            panelResumen.add(lbl);
        }

        panelPrincipal.add(panelResumen, BorderLayout.SOUTH);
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
}
