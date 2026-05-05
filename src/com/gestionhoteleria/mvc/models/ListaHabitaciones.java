package com.gestionhoteleria.mvc.models;

import java.util.ArrayList;

/**
 * Clase que gestiona una lista de habitaciones.
 * Permite realizar operaciones CRUD básicas y obtener datos
 * para visualización en tablas.
 */
public class ListaHabitaciones {
	/** Lista interna que almacena las habitaciones. */
	private ArrayList<Habitacion> lista;
	/** Contador para asignar IDs únicos a cada habitación. */
	private int contadorId;
	/**
	 * Constructor de la clase.
	 * Inicializa la lista de habitaciones y el contador de IDs.
	 */
	public ListaHabitaciones() {
		lista = new ArrayList<>();
		contadorId = 1;
	}
	/**
	 * Agrega una nueva habitación a la lista.
	 * Se le asigna automáticamente un ID único.
	 *
	 * @param item habitación a agregar
	 */
	public void store(Habitacion item) {
		item.setId(contadorId++);
		lista.add(item);
	}
	/**
	 * Busca una habitación por su ID.
	 *
	 * @param id identificador de la habitación
	 * @return la habitación encontrada o null si no existe
	 */
	public Habitacion find(int id) {
		Habitacion item = null;
		for (Habitacion h : lista) {
			if (h.getId() == id) {
				item = h;
				break;
			}
		}
		return item;
	}
	/**
	 * Busca una habitación por su nombre.
	 *
	 * @param nombre nombre de la habitación
	 * @return la habitación encontrada o null si no existe
	 */
	public Habitacion findByNombre(String nombre) {
		for (Habitacion h : lista) {
			if (h.getNombre().equals(nombre)) {
				return h;
			}
		}
		return null;
	}
	/**
	 * Obtiene los datos de las habitaciones en formato de matriz,
	 * útil para cargar en una JTable.
	 *
	 * @return matriz de objetos con los datos de las habitaciones
	 */
	public Object[][] getData() {

		Object[][] data = new Object[lista.size()][4];

		int i = 0;

		for (Habitacion item : lista) {
			data[i][0] = item.getId();
			data[i][1] = item.getNombre();
			data[i][2] = item.getCapacidad();
			data[i][3] = item.getTarifa();
			i++;
		}

		return data;
	}
	/**
	 * Obtiene la lista completa de habitaciones.
	 *
	 * @return lista de habitaciones
	 */
	public ArrayList<Habitacion> getAll() {
		return lista;
	}
}