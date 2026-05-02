package com.gestionhoteleria.mvc.views.reservaciones;

import javax.swing.JPanel;

public class Index extends JPanel {

	/**
	 * Create the panel.
	 */
	public Index() {

	    public Index() {
	    	
	    }
	    // ====================== GETTERS ======================
	    public JTextField getTxtBuscar() { 
	    	return txtBuscar; 
	    	}
	    
	    public JTable getTableReservaciones() { 
	    	return tableReservaciones; 
	    	}
	    
	    public DefaultTableModel getModeloTabla() { 
	    	return modeloTabla; 
	    	}
	    
	    public JButton getBtnNuevo() { 
	    	return btnNuevo; 
	    	}
	    
	    public JButton getBtnVer() { 
	    	return btnVer; 
	    	}
	    
	    public JButton getBtnEliminar() { 
	    	return btnEliminar; 
	    	}
	    
	    public JButton getBtnAlimentos() { 
	    	return btnAlimentos; 
	    	}
	}
}
