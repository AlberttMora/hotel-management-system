package com.gestionhoteleria.mvc.controllers.functions;

import javax.swing.JTable;
import javax.swing.RowFilter;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

/**
 * Clase abstracta con metodos utilitarios reutilizables por los controladores.
 *
 * @author Grupo 8
 * @version 1.0
 */
public abstract class Functions {

    /**
     * Filtra las filas de una JTable segun un texto de busqueda en columnas especificas.
     *
     * @param tabla  la tabla a filtrar
     * @param buscar texto a buscar
     * @param cols   indices de columnas donde aplicar el filtro
     */
    public void buscar(JTable tabla, String buscar, int... cols) {
        TableRowSorter<TableModel> sorter = new TableRowSorter<>(tabla.getModel());
        tabla.setRowSorter(sorter);
        sorter.setRowFilter(RowFilter.regexFilter("(?i)" + buscar, cols));
    }

    /**
     * Obtiene el ID de la fila seleccionada en una JTable.
     * Convierte el indice de fila visual al indice del modelo para compatibilidad
     * con el RowSorter activo durante busquedas.
     *
     * [AM] Corregido: se usa convertRowIndexToModel para evitar retornar
     * el ID incorrecto cuando hay un filtro de busqueda activo.
     *
     * @param tabla la tabla de la cual obtener la seleccion
     * @return el ID (columna 0) de la fila seleccionada, o -1 si no hay seleccion
     */
    public int getSelectedID(JTable tabla) {
        int row = tabla.getSelectedRow();
        if (row >= 0) {
            int modelRow = tabla.convertRowIndexToModel(row);
            return (int) tabla.getModel().getValueAt(modelRow, 0);
        }
        return -1;
    }

}