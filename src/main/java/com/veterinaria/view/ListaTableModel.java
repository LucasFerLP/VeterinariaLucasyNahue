package com.veterinaria.view;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

/**
 * Modelo de tabla generico respaldado por una lista de elementos de tipo T.
 * Las subclases solo definen las columnas y como se obtiene cada valor.
 */
public abstract class ListaTableModel<T> extends AbstractTableModel {
    private final String[] columnas;
    private List<T> elementos = new ArrayList<>();

    protected ListaTableModel(String... columnas) {
        this.columnas = columnas;
    }

    public void setElementos(List<T> elementos) {
        this.elementos = new ArrayList<>(elementos);
        fireTableDataChanged();
    }

    public T getElemento(int fila) {
        return elementos.get(fila);
    }

    @Override
    public int getRowCount() {
        return elementos.size();
    }

    @Override
    public int getColumnCount() {
        return columnas.length;
    }

    @Override
    public String getColumnName(int columna) {
        return columnas[columna];
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        return valor(elementos.get(fila), columna);
    }

    protected abstract Object valor(T elemento, int columna);
}
