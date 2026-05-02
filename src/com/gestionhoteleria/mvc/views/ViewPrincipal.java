
package com.gestionhoteleria.mvc.views;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Dimension;
import java.awt.Color;
import javax.swing.UIManager;
import javax.swing.JButton;
import javax.swing.border.BevelBorder;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EtchedBorder;
import javax.swing.border.TitledBorder;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.border.LineBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;

public class ViewPrincipal extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnNuevaReservacion;
	private JButton btnReservaciones;
	private JButton btnReportes;
	private JPanel pnlMenu;
	private JPanel pnlContenido;
	private JPanel pnlHeader;
	private JLabel lblTituloSeccion;

	
	/**
	 * Create the frame.
	 */
	public ViewPrincipal() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 720, 520);
		contentPane = new JPanel();
		contentPane.setBackground(UIManager.getColor("Button.light"));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		pnlMenu = new JPanel();
		pnlMenu.setBackground(UIManager.getColor("Button.background"));
		pnlMenu.setPreferredSize(new Dimension(185, 0));
		contentPane.add(pnlMenu, BorderLayout.WEST);
		pnlMenu.setLayout(null);
		
		btnNuevaReservacion = new JButton("Nueva Reservacion");
		btnNuevaReservacion.setAutoscrolls(true);
		btnNuevaReservacion.setBackground(UIManager.getColor("Button.light"));
		btnNuevaReservacion.setBorderPainted(false);
		btnNuevaReservacion.setBorder(new LineBorder(new Color(105, 105, 105), 16));
		btnNuevaReservacion.setBounds(12, 13, 141, 25);
		pnlMenu.add(btnNuevaReservacion);
		
		btnReservaciones = new JButton("Reservaciones");
		btnReservaciones.setBackground(UIManager.getColor("Button.light"));
		btnReservaciones.setBorderPainted(false);
		btnReservaciones.setBorder(new LineBorder(new Color(160, 160, 160), 16));
		btnReservaciones.setBounds(12, 51, 115, 25);
		pnlMenu.add(btnReservaciones);
		
		btnReportes = new JButton("Reportes");
		btnReportes.setBorderPainted(false);
		btnReportes.setBorder(new LineBorder(UIManager.getColor("Button.shadow"), 16));
		btnReportes.setBackground(UIManager.getColor("Button.light"));
		btnReportes.setBounds(12, 89, 97, 25);
		pnlMenu.add(btnReportes);
		
		pnlContenido = new JPanel();
		pnlContenido.setBackground(Color.WHITE);
		contentPane.add(pnlContenido, BorderLayout.CENTER);
		pnlContenido.setLayout(new BorderLayout(0, 0));
		
		pnlHeader = new JPanel();
		pnlHeader.setPreferredSize(new Dimension(10, 35));
		pnlHeader.setBackground(UIManager.getColor("Button.disabledForeground"));
		pnlContenido.add(pnlHeader, BorderLayout.NORTH);
		
		lblTituloSeccion = new JLabel("Hotel La Cricka de Marta");
		lblTituloSeccion.setForeground(Color.WHITE);
		lblTituloSeccion.setFont(new Font("Tahoma", Font.BOLD, 17));
		pnlHeader.add(lblTituloSeccion);
		
		
	}
	public JButton getBtnNuevaReservacion() {
		return btnNuevaReservacion;
	}
	public void setBtnNuevaReservacion(JButton btnNuevaReservacion) {
		this.btnNuevaReservacion = btnNuevaReservacion;
	}
	public JButton getBtnReservaciones() {
		return btnReservaciones;
	}
	public void setBtnReservaciones(JButton btnReservaciones) {
		this.btnReservaciones = btnReservaciones;
	}
	public JButton getBtnReportes() {
		return btnReportes;
	}
	public void setBtnReportes(JButton btnReportes) {
		this.btnReportes = btnReportes;
	}
	// metodos para poder cambiar los jpanel y cambiar el titulo del encabezado 

    public void cambiarPanel(JPanel panelRecibido, String textoTitulo) {
        lblTituloSeccion.setText(" " + textoTitulo); //titulo
        
        pnlContenido.removeAll(); 
        pnlContenido.add(panelRecibido, BorderLayout.CENTER); 
        
        pnlContenido.repaint();
        pnlContenido.revalidate();
    }

 //los tqm, buenas noches
    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Hotel la Cricka", JOptionPane.INFORMATION_MESSAGE);
    }

}
