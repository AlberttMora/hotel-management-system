package com.gestionhoteleria.mvc.models;

import java.util.ArrayList;

/**
 * Clase que gestiona una lista de categorías.
 * Permite realizar operaciones CRUD básicas y obtener datos
 * para visualización en tablas.
 */
public class ListaCategorias {
	/** Lista interna que almacena las categorías. */
	private ArrayList<Categoria> lista;
	/** Contador para asignar IDs únicos a cada categoría. */
	private int contadorId;
	/**
	 * Constructor de la clase.
	 * Inicializa la lista de categorías y el contador de IDs.
	 */
	public ListaCategorias() {
		lista = new ArrayList<>();
		contadorId = 1;
	}
	/**
	 * Agrega una nueva categoría a la lista.
	 * Se le asigna automáticamente un ID único.
	 *
	 * @param item categoría a agregar
	 */
	public void store(Categoria item) {
		item.setId(contadorId++);
		lista.add(item);
	}
	/**
	 * Busca una categoría por su ID.
	 *
	 * @param id identificador de la categoría
	 * @return la categoría encontrada o null si no existe
	 */
	public Categoria find(int id) {
		Categoria item = null;
		for (Categoria c : lista) {
			if (c.getId() == id) {
				item = c;
				break;
			}
		}
		return item;
	}
	/**
	 * Busca una categoría por su nombre.
	 *
	 * @param nombre nombre de la categoría
	 * @return la categoría encontrada o null si no existe
	 */
	public Categoria findByNombre(String nombre) {
		for (Categoria c : lista) {
			if (c.getNombre().equals(nombre))
				return c;
		}
		return null;
	}
	/**
	 * Obtiene los datos de las categorías en formato de matriz,
	 * útil para cargar en una JTable.
	 *
	 * @return matriz de objetos con los datos de las categorías
	 */
	public Object[][] getData() {

		Object[][] data = new Object[lista.size()][3];

		int i = 0;

		for (Categoria item : lista) {
			data[i][0] = item.getId();
			data[i][1] = item.getNombre();
			data[i][2] = item.getAlimentos();
			i++;
		}

		return data;
	}
	/**
	 * Obtiene la lista completa de categorías.
	 *
	 * @return lista de categorías
	 */
	public ArrayList<Categoria> getAll() {
		return lista;
	}
}