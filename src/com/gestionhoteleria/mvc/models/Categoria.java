package com.gestionhoteleria.mvc.models;

public class Categoria {
	
    private int id;
    private String nombre;
    private ListaAlimentos alimentos;

    public Categoria(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.alimentos = new ListaAlimentos();
    }

	public Categoria(String nombre) {
		this.nombre = nombre;
		this.alimentos = new ListaAlimentos(); //[AM] se inicializó desde aquí
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public ListaAlimentos getAlimentos() {
		return alimentos;
	}

	public void setAlimentos(ListaAlimentos alimentos) {
		this.alimentos = alimentos;
	}

	@Override
	public String toString() {
		return "Categoria [id=" + id + ", nombre=" + nombre + ", alimentos=" + alimentos + "]";
	}
}