package com.gestionhoteleria.mvc.models;

/**
 * Clase que representa una categoría de alimentos.
 * Cada categoría agrupa múltiples alimentos (por ejemplo: bebidas, postres, etc.).
 */
public class Categoria {	
    /** Identificador único de la categoría. */
    private int id;
    /** Nombre de la categoría. */
    private String nombre;
    /** Lista de alimentos pertenecientes a la categoría. */
    private ListaAlimentos alimentos;
    /**
     * Constructor completo de la categoría.
     *
     * @param id identificador de la categoría
     * @param nombre nombre de la categoría
     */
    public Categoria(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.alimentos = new ListaAlimentos();
    }
    /**
     * Constructor sin ID.
     * El ID puede asignarse posteriormente (por ejemplo en una lista).
     *
     * @param nombre nombre de la categoría
     */
	public Categoria(String nombre) {
		this.nombre = nombre;
		this.alimentos = new ListaAlimentos(); // [AM] inicialización de la lista de alimentos
	}
    /**
     * Obtiene el ID de la categoría.
     *
     * @return identificador de la categoría
     */
	public int getId() {
		return id;
	}
    /**
     * Establece el ID de la categoría.
     *
     * @param id identificador de la categoría
     */
	public void setId(int id) {
		this.id = id;
	}
    /**
     * Obtiene el nombre de la categoría.
     *
     * @return nombre de la categoría
     */
	public String getNombre() {
		return nombre;
	}
    /**
     * Establece el nombre de la categoría.
     *
     * @param nombre nombre de la categoría
     */
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
    /**
     * Obtiene la lista de alimentos de la categoría.
     *
     * @return lista de alimentos
     */
	public ListaAlimentos getAlimentos() {
		return alimentos;
	}
    /**
     * Establece la lista de alimentos de la categoría.
     *
     * @param alimentos lista de alimentos
     */
	public void setAlimentos(ListaAlimentos alimentos) {
		this.alimentos = alimentos;
	}
    /**
     * Retorna una representación en texto de la categoría.
     *
     * @return cadena con los datos de la categoría
     */
	@Override
	public String toString() {
		return "Categoria [id=" + id + ", nombre=" + nombre + ", alimentos=" + alimentos + "]";
	}
}