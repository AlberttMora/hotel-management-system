package com.gestionhoteleria.mvc.controllers;

import com.gestionhoteleria.mvc.models.*;
import com.gestionhoteleria.mvc.views.*;
import com.gestionhoteleria.mvc.views.reservaciones.*;
import com.gestionhoteleria.mvc.views.reservaciones.show.*;

import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.text.SimpleDateFormat;

import com.gestionhoteleria.mvc.controllers.functions.Functions;

public class ControllerHotel extends Functions {

	private ListaReservaciones reservaciones;
	private ListaHabitaciones habitaciones;
	private ListaCategorias categorias;
	private ViewPrincipal view;
	private PanelReportes reportes;
	private Create create;
	private Index index;
	private AlimentosReservacion alimentosReservacion;
	private ResumenReservacion resumenReservacion;

	// Reservacion sobre la cual esta trabajando en el momento
	private Reservacion reservacionActiva;

	public ControllerHotel() {
		this.reservaciones = new ListaReservaciones();
		this.habitaciones = new ListaHabitaciones();
		this.categorias = new ListaCategorias();
		this.view = new ViewPrincipal();
		this.reportes = new PanelReportes();
		this.create = new Create();
		this.index = new Index();
		this.alimentosReservacion = new AlimentosReservacion();
		this.resumenReservacion = new ResumenReservacion();
	}

	// Auxiliar para crear fechas de prueba
	private Date fecha(int anio, int mes, int dia) {
		Calendar cal = Calendar.getInstance();
		cal.set(anio, mes - 1, dia, 0, 0, 0);
		return cal.getTime();
	}

	private void cargarDatos() {
		// Categoria: Comida Tradicional
		Categoria tradicional = new Categoria("Comida Tradicional");
		tradicional.getAlimentos().store(new Alimento("Gallo pinto con huevo y maduro", 2500));
		tradicional.getAlimentos().store(new Alimento("Casado (chuleta, pollo o pescado)", 3500));
		tradicional.getAlimentos().store(new Alimento("Arroz con pollo", 3000));
		tradicional.getAlimentos().store(new Alimento("Sopa de mariscos", 5500));
		tradicional.getAlimentos().store(new Alimento("Rice and Beans", 4500));

		// Categoria: Comida Rapida
		Categoria rapida = new Categoria("Comida Rapida");
		rapida.getAlimentos().store(new Alimento("Hamburguesa con papas", 3500));
		rapida.getAlimentos().store(new Alimento("Taco doble", 3000));
		rapida.getAlimentos().store(new Alimento("Burrito", 3000));
		rapida.getAlimentos().store(new Alimento("Chalupa (pollo o carne)", 3500));

		// Categoria: Bebidas
		Categoria bebidas = new Categoria("Bebidas");
		bebidas.getAlimentos().store(new Alimento("Refresco natural", 1000));
		bebidas.getAlimentos().store(new Alimento("Refresco gaseoso", 1500));
		bebidas.getAlimentos().store(new Alimento("Cerveza", 2000));
		bebidas.getAlimentos().store(new Alimento("Cafe", 800));

		// Categoria: Postres
		Categoria postres = new Categoria("Postres");
		postres.getAlimentos().store(new Alimento("Tres leches", 2500));
		postres.getAlimentos().store(new Alimento("Flan de coco", 2000));
		postres.getAlimentos().store(new Alimento("Queque de chocolate", 1500));

		// Guardar categorias
		categorias.store(tradicional);
		categorias.store(rapida);
		categorias.store(bebidas);
		categorias.store(postres);

		// Habitaciones
		habitaciones.store(new Habitacion("Bocaraca", 6, 7000));
		habitaciones.store(new Habitacion("Terciopelo", 5, 8000));
		habitaciones.store(new Habitacion("Oropel", 4, 9000));
		habitaciones.store(new Habitacion("Coral", 3, 10000));

		// Reservaciones sin alimentos
		Reservacion r1 = new Reservacion(habitaciones.find(1), "Juan Perez", fecha(2025, 1, 1), fecha(2025, 1, 5), 3);
		Reservacion r2 = new Reservacion(habitaciones.find(2), "Maria Lopez", fecha(2025, 1, 10), fecha(2025, 1, 12),
				2);
		Reservacion r3 = new Reservacion(habitaciones.find(3), "Juan Perez", fecha(2025, 2, 1), fecha(2025, 2, 4), 4);
		Reservacion r4 = new Reservacion(habitaciones.find(4), "Carlos Mora", fecha(2025, 2, 10), fecha(2025, 2, 13),
				2);
		Reservacion r5 = new Reservacion(habitaciones.find(1), "Ana Jimenez", fecha(2025, 3, 1), fecha(2025, 3, 3), 5);

		// Reservaciones con alimentos
		Reservacion r6 = new Reservacion(habitaciones.find(2), "Juan Perez", fecha(2025, 3, 10), fecha(2025, 3, 14), 3);
		r6.getAlimentos().store(new Alimento("Gallo pinto con huevo y maduro", 2500));
		r6.getAlimentos().store(new Alimento("Refresco natural", 1000));

		Reservacion r7 = new Reservacion(habitaciones.find(3), "Maria Lopez", fecha(2025, 4, 1), fecha(2025, 4, 5), 2);
		r7.getAlimentos().store(new Alimento("Arroz con pollo", 3000));
		r7.getAlimentos().store(new Alimento("Cerveza", 2000));
		r7.getAlimentos().store(new Alimento("Tres leches", 2500));

		Reservacion r8 = new Reservacion(habitaciones.find(4), "Carlos Mora", fecha(2025, 4, 10), fecha(2025, 4, 12),
				3);
		r8.getAlimentos().store(new Alimento("Hamburguesa con papas", 3500));
		r8.getAlimentos().store(new Alimento("Refresco gaseoso", 1500));

		Reservacion r9 = new Reservacion(habitaciones.find(1), "Laura Vega", fecha(2025, 5, 1), fecha(2025, 5, 6), 4);
		r9.getAlimentos().store(new Alimento("Sopa de mariscos", 5500));
		r9.getAlimentos().store(new Alimento("Cerveza", 2000));
		r9.getAlimentos().store(new Alimento("Flan de coco", 2000));

		Reservacion r10 = new Reservacion(habitaciones.find(2), "Ana Jimenez", fecha(2025, 5, 10), fecha(2025, 5, 13),
				2);
		r10.getAlimentos().store(new Alimento("Rice and Beans", 4500));
		r10.getAlimentos().store(new Alimento("Cafe", 800));

		// Guardar reservaciones
		reservaciones.store(r1);
		reservaciones.store(r2);
		reservaciones.store(r3);
		reservaciones.store(r4);
		reservaciones.store(r5);
		reservaciones.store(r6);
		reservaciones.store(r7);
		reservaciones.store(r8);
		reservaciones.store(r9);
		reservaciones.store(r10);
	}

	public void init() {
		cargarDatos();
		cargarAcciones();
		view.init();
		index();
	}

	private void cargarAcciones() {
		// Navegacion principal
		view.getBtnNuevaReservacion().addActionListener(e -> create());
		view.getBtnReservaciones().addActionListener(e -> index());
		view.getBtnReportes().addActionListener(e -> reportes());

		// Index
		index.getBtnNuevo().addActionListener(e -> create());
		index.getBtnVer().addActionListener(e -> show());
		index.getBtnEliminar().addActionListener(e -> eliminar());
		index.getBtnAlimentos().addActionListener(e -> alimentos());
		index.getTfBuscar().addKeyListener(new KeyListener() {
			@Override
			public void keyReleased(KeyEvent e) {
				buscar(index.getTable(), index.getTfBuscar().getText(), 1, 2);
			}

			@Override
			public void keyTyped(KeyEvent e) {
			}

			@Override
			public void keyPressed(KeyEvent e) {
			}
		});

		// Create
		create.getBtnReservar().addActionListener(e -> guardar());
		create.getBtnCancelar().addActionListener(e -> index());
		create.getCbxHabitacion().addActionListener(e -> actualizarResumenCreate());
		create.getDtFechaEntrada().addPropertyChangeListener("date", e -> actualizarResumenCreate());
		create.getDtFechaSalida().addPropertyChangeListener("date", e -> actualizarResumenCreate());
		create.getTxtPersonas().addKeyListener(new KeyListener() {
			@Override
			public void keyReleased(KeyEvent e) {
				actualizarResumenCreate();
			}

			@Override
			public void keyTyped(KeyEvent e) {
			}

			@Override
			public void keyPressed(KeyEvent e) {
			}
		});
		// AlimentosReservacion
		alimentosReservacion.getBtnAgregar().addActionListener(e -> agregarAlimento());
		alimentosReservacion.getBtnEliminar().addActionListener(e -> eliminarAlimento());
		alimentosReservacion.getBtnGuardar().addActionListener(e -> index());
		alimentosReservacion.getBtnCancelar().addActionListener(e -> index());

		// Reportes
		reportes.getBtnCargar().addActionListener(e -> reportes());
	}

	// Muestra el listado de reservaciones
	public void index() {
		index.getModelo().setDataVector(reservaciones.getData(), reservaciones.getColumns());
		view.setContenido(index, "Hotel La Cricka de Martha - Reservaciones");
	}

	// Muestra el formulario de nueva reservacion
	public void create() {
		create.getCbxHabitacion().removeAllItems();
		for (Habitacion h : habitaciones.getAll()) {
			create.getCbxHabitacion().addItem(h.getNombre());
		}
		view.setContenido(create, "Hotel La Cricka de Martha - Nueva Reservacion");
	}

	// Muestra el resumen de una reservacion seleccionada
	public void show() {
		int id = getSelectedID(index.getTable());
		if (id < 0) {
			view.mostrarMensaje("Seleccione una reservacion");
			return;
		}
		reservacionActiva = reservaciones.find(id);

		// Datos generales
		resumenReservacion.setId(String.valueOf(reservacionActiva.getId()));
		resumenReservacion.setCliente(reservacionActiva.getNombreCliente());
		resumenReservacion.setHabitacion(reservacionActiva.getHabitacion().getNombre());
		resumenReservacion.setCapacidad(String.valueOf(reservacionActiva.getHabitacion().getCapacidad()));
		resumenReservacion.setTarifa(String.valueOf(reservacionActiva.getHabitacion().getTarifa()));
		resumenReservacion.setEntrada(reservacionActiva.getFechaEntrada().toString());
		resumenReservacion.setSalida(reservacionActiva.getFechaSalida().toString());

		// Calculos
		int personas = reservacionActiva.getCantPersonas();
		int noches = reservacionActiva.getCantNoches();
		double tarifa = reservacionActiva.getHabitacion().getTarifa();
		double totalHospedaje = personas * tarifa * noches;

		double totalAlimentos = 0;
		for (Alimento a : reservacionActiva.getAlimentos().getAll()) {
			totalAlimentos += a.getPrecio();
		}

		resumenReservacion.setPersonas(String.valueOf(personas));
		resumenReservacion.setNoches(String.valueOf(noches));
		resumenReservacion.setCostoNoche(String.valueOf(tarifa));
		resumenReservacion.setTotalHospedaje(String.valueOf(totalHospedaje));
		resumenReservacion.setTotalAlimentos(String.valueOf(totalAlimentos));
		resumenReservacion.setTotalFinal(String.valueOf(totalHospedaje + totalAlimentos));

		// Tabla de alimentos
		resumenReservacion.getModeloTabla().setDataVector(reservacionActiva.getAlimentos().getData(),
				reservacionActiva.getAlimentos().getColumns());

		view.setContenido(resumenReservacion, "Hotel La Cricka de Martha - Resumen");
	}

	// Carga los datos de la reservacion activa en la vista de alimentos
	private void cargarDatosAlimentos() {
		alimentosReservacion.setId(String.valueOf(reservacionActiva.getId()));
		alimentosReservacion.setCliente(reservacionActiva.getNombreCliente());
		alimentosReservacion.setHabitacion(reservacionActiva.getHabitacion().getNombre());
		alimentosReservacion.setCapacidad(String.valueOf(reservacionActiva.getHabitacion().getCapacidad()));
		alimentosReservacion.setTarifa(String.valueOf(reservacionActiva.getHabitacion().getTarifa()));
		alimentosReservacion.setEntrada(reservacionActiva.getFechaEntrada().toString());
		alimentosReservacion.setSalida(reservacionActiva.getFechaSalida().toString());

		alimentosReservacion.getCbCategoria().removeAllItems();
		for (Categoria c : categorias.getAll()) {
			alimentosReservacion.getCbCategoria().addItem(c.getNombre());
		}

		alimentosReservacion.getModeloTabla().setDataVector(reservacionActiva.getAlimentos().getData(),
				reservacionActiva.getAlimentos().getColumns());
		actualizarTotalAlimentos();
	}

	// Muestra la gestion de alimentos de una reservacion seleccionada
	public void alimentos() {
		int id = getSelectedID(index.getTable());
		if (id < 0) {
			view.mostrarMensaje("Seleccione una reservacion");
			return;
		}
		reservacionActiva = reservaciones.find(id);
		cargarDatosAlimentos();
		view.setContenido(alimentosReservacion, "Hotel La Cricka de Martha - Alimentos");
	}

	// Carga y muestra los reportes
	public void reportes() {
		// Top 3 clientes frecuentes
		reportes.getTableClientes().setModel(new javax.swing.table.DefaultTableModel(reservaciones.topClientes(3),
				reservaciones.getColumnsClientes()));

		// Top 3 alimentos mas consumidos
		reportes.getTableAlimentos().setModel(new javax.swing.table.DefaultTableModel(reservaciones.topAlimentos(3),
				reservaciones.getColumnsAlimentos()));

		// Ventas por rango de fechas
		Date inicio = reportes.getDtFechaInicio().getDate();
		Date fin = reportes.getDtFechaFin().getDate();

		if (inicio != null && fin != null) {
			Object[] ventas = reservaciones.ventasPorRango(inicio, fin);
			int totalReservaciones = (int) ventas[0];
			double totalHospedaje = (double) ventas[1];
			double totalAlimentos = (double) ventas[2];
			double totalFinal = totalHospedaje + totalAlimentos;

			reportes.getLblTotalHospedaje().setText(String.valueOf(totalReservaciones));
			reportes.getLblTotalReservas().setText(String.format("%.2f", totalHospedaje));
			reportes.getLblTotalAli().setText(String.format("%.2f", totalAlimentos));
			reportes.getLblTotalFinal().setText(String.format("%.2f", totalFinal));
		}
		view.setContenido(reportes, "Hotel La Cricka de Martha - Reportes");
	}

	// Elimina la reservacion seleccionada
	public void eliminar() {
		int id = getSelectedID(index.getTable());
		if (id < 0) {
			view.mostrarMensaje("Seleccione una reservacion");
			return;
		}
		reservaciones.destroy(id);
		index();
	}

	// Valida los datos del formulario de nueva reservacion
	private boolean validarGuardar(String cliente, Date fechaEntrada, Date fechaSalida, int personas,
			Habitacion habitacion) {
		if (cliente.isEmpty()) {
			view.mostrarMensaje("Debe ingresar un cliente");
			return false;
		}
		if (fechaEntrada == null || fechaSalida == null) {
			view.mostrarMensaje("Fecha no valida");
			return false;
		}
		if (fechaEntrada.after(fechaSalida)) {
			view.mostrarMensaje("La fecha de entrada no puede ser despues que la de salida");
			return false;
		}
		if (personas <= 0 || personas > habitacion.getCapacidad()) {
			view.mostrarMensaje("Cantidad de personas no valida");
			return false;
		}
		if (!reservaciones.estaDisponible(habitacion, fechaEntrada, fechaSalida)) {
			view.mostrarMensaje("La habitacion no esta disponible en esas fechas");
			return false;
		}
		return true;
	}

	// Registra una nueva reservacion
	public void guardar() {
		String nombreHabitacion = (String) create.getCbxHabitacion().getSelectedItem();
		Habitacion habitacion = habitaciones.findByNombre(nombreHabitacion);
		if (habitacion == null) {
			view.mostrarMensaje("Seleccione una habitacion");
			return;
		}
		String cliente = create.getTxtCliente().getText().trim();
		Date fechaEntrada = create.getDtFechaEntrada().getDate();
		Date fechaSalida = create.getDtFechaSalida().getDate();
		try {
			int personas = Integer.parseInt(create.getTxtPersonas().getText().trim());
			if (!validarGuardar(cliente, fechaEntrada, fechaSalida, personas, habitacion))
				return;
			reservaciones.store(new Reservacion(habitacion, cliente, fechaEntrada, fechaSalida, personas));
			index();
		} catch (NumberFormatException e) {
			view.mostrarMensaje("Dato numerico invalido");
		}
	}

	// Recalcula y muestra el total de alimentos en la vista
	private void actualizarTotalAlimentos() {
		double total = 0;
		for (Alimento a : reservacionActiva.getAlimentos().getAll()) {
			total += a.getPrecio();
		}
		alimentosReservacion.setTotal(String.format("%.2f", total));
	}

	// Agrega un alimento a la reservacion activa
	public void agregarAlimento() {
		String nombreCategoria = (String) alimentosReservacion.getCbCategoria().getSelectedItem();
		if (nombreCategoria == null) {
			view.mostrarMensaje("Seleccione una categoria");
			return;
		}
		String nombreAlimento = (String) alimentosReservacion.getCbAlimento().getSelectedItem();
		if (nombreAlimento == null) {
			view.mostrarMensaje("Seleccione un alimento");
			return;
		}
		Categoria categoria = categorias.findByNombre(nombreCategoria);
		if (categoria == null) {
			view.mostrarMensaje("Categoria no encontrada");
			return;
		}
		Alimento alimento = categoria.getAlimentos().findByNombre(nombreAlimento);
		if (alimento == null) {
			view.mostrarMensaje("Alimento no encontrado");
			return;
		}

		// Leer cantidad del campo (minimo 1)
		int cantidad = 1;
		String txtCant = alimentosReservacion.getTxtCantidad().getText().trim();
		if (!txtCant.isEmpty()) {
			try {
				cantidad = Integer.parseInt(txtCant);
				if (cantidad <= 0) {
					view.mostrarMensaje("La cantidad debe ser mayor a 0");
					return;
				}
			} catch (NumberFormatException e) {
				view.mostrarMensaje("Dato numerico invalido en cantidad");
				return;
			}
		}

		// Agregar el alimento tantas veces como indique la cantidad
		for (int i = 0; i < cantidad; i++) {
			reservacionActiva.getAlimentos().store(new Alimento(alimento.getNombre(), alimento.getPrecio()));
		}

		alimentosReservacion.getModeloTabla().setDataVector(reservacionActiva.getAlimentos().getData(),
				reservacionActiva.getAlimentos().getColumns());
		actualizarTotalAlimentos();
	}

	// Elimina un alimento de la reservacion activa
	// elimina por la fila seleccionada en la tabla, no por el
	// combo
	public void eliminarAlimento() {
		int filaVista = alimentosReservacion.getTableAlimentos().getSelectedRow();
		if (filaVista < 0) {
			view.mostrarMensaje("Seleccione un alimento de la tabla para eliminar");
			return;
		}
		// Convertir fila de la vista a fila del modelo (por si hay ordenamiento activo)
		int filaModelo = alimentosReservacion.getTableAlimentos().convertRowIndexToModel(filaVista);
		int idAlimento = (int) alimentosReservacion.getModeloTabla().getValueAt(filaModelo, 0);

		reservacionActiva.getAlimentos().destroy(idAlimento);

		alimentosReservacion.getModeloTabla().setDataVector(reservacionActiva.getAlimentos().getData(),
				reservacionActiva.getAlimentos().getColumns());
		actualizarTotalAlimentos();
	}

	// Actualiza los paneles de requisitos y finalizar reservacion en tiempo real
	private void actualizarResumenCreate() {
		String nombreHabitacion = (String) create.getCbxHabitacion().getSelectedItem();
		Habitacion h = habitaciones.findByNombre(nombreHabitacion);
		if (h == null)
			return;

		Date entrada = create.getDtFechaEntrada().getDate();
		Date salida = create.getDtFechaSalida().getDate();
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

		create.getLblHabiResultado().setText(h.getNombre());
		create.getLblCapacidadR().setText(String.valueOf(h.getCapacidad()));
		create.getLblTarifaR().setText(String.format("%.0f", h.getTarifa()));
		create.getLblFechaEntrada_1().setText("Fecha Entrada: " + (entrada != null ? sdf.format(entrada) : "-"));
		create.getLblFechaSalida_1().setText("Fecha Salida: " + (salida != null ? sdf.format(salida) : "-"));

		boolean disponible = entrada != null && salida != null && !entrada.after(salida)
				&& reservaciones.estaDisponible(h, entrada, salida);
		create.getLblDisponible().setText("Habitacion Disponible: " + (disponible ? "Si" : "No"));

		int personas = 0;
		try {
			personas = Integer.parseInt(create.getTxtPersonas().getText().trim());
		} catch (NumberFormatException e) {
		}
		create.getLblCapacidad()
				.setText("Capacidad Maxima: " + (personas > 0 && personas <= h.getCapacidad() ? "Ok" : "No"));

		if (entrada != null && salida != null && !entrada.after(salida)) {
			int noches = (int) TimeUnit.DAYS.convert(salida.getTime() - entrada.getTime(), TimeUnit.MILLISECONDS);
			double costoNoche = personas * h.getTarifa();
			create.getLblCostoPorNoche().setText("" + costoNoche);
			create.getLblCostoTotalHospedaje().setText("" + (costoNoche * noches));
			create.getLblCantidadDePersonas().setText("" + personas);
			create.getLblCantidadDeNoches().setText("" + noches);
		}
	}
}