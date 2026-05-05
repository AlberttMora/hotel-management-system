package com.gestionhoteleria.mvc.models;

import java.util.ArrayList;

/**
 * Clase que representa una lista de alimentos.
 * Permite gestionar operaciones CRUD sobre los alimentos,
 * así como obtener datos para su visualización en tablas.
 */
public class ListaAlimentos {
	/** Lista interna que almacena los alimentos. */
	private ArrayList<Alimento> lista;
	/** Contador para asignar IDs únicos a cada alimento. */
	private int contadorId;
	/**
	 * Constructor de la clase.
	 * Inicializa la lista de alimentos y el contador de IDs.
	 */
	public ListaAlimentos() {
		lista = new ArrayList<>();
		contadorId = 1;
	}
	/**
	 * Agrega un nuevo alimento a la lista.
	 * Se le asigna automáticamente un ID único.
	 *
	 * @param item alimento a agregar
	 */
	public void store(Alimento item) {
		item.setId(contadorId++);
		lista.add(item);
	}
	/**
	 * Busca un alimento por su ID.
	 *
	 * @param id identificador del alimento
	 * @return el alimento encontrado o null si no existe
	 */
	public Alimento find(int id) {
		Alimento item = null;
		for (Alimento a : lista) {
			if (a.getId() == id) {
				item = a;
				break;
			}
		}
		return item;
	}
	/**
	 * Busca un alimento por su nombre.
	 *
	 * @param nombre nombre del alimento
	 * @return el alimento encontrado o null si no existe
	 */
	public Alimento findByNombre(String nombre) {
		for (Alimento a : lista) {
			if (a.getNombre().equals(nombre)) {
				return a;
			}
		}
		return null;
	}
	/**
	 * Elimina un alimento de la lista usando su ID.
	 *
	 * @param id identificador del alimento a eliminar
	 */
	public void destroy(int id) {
		Alimento item = find(id);
		if (item != null) {
			lista.remove(item);
		}
	}
	/**
	 * Obtiene los datos de los alimentos en formato de matriz,
	 * útil para cargar en una JTable.
	 *
	 * @return matriz de objetos con los datos de los alimentos
	 */
	public Object[][] getData() {

		Object[][] data = new Object[lista.size()][3];

		int i = 0;

		for (Alimento item : lista) {
			data[i][0] = item.getId();
			data[i][1] = item.getNombre();
			data[i][2] = item.getPrecio();
			i++;
		}

		return data;
	}
	/**
	 * Retorna los nombres de las columnas para la JTable.
	 *
	 * @return arreglo de nombres de columnas
	 */
	public String[] getColumns() {
		return new String[] { "ID", "Alimento", "Precio" };
	}

	/**
	 * Obtiene la lista completa de alimentos.
	 *
	 * @return lista de alimentos
	 */
	public ArrayList<Alimento> getAll() {
		return lista;
	}
}