package Vista;

import java.awt.Component;
import javax.swing.*;
import javax.swing.table.TableCellEditor;

public class EditorSpinner extends AbstractCellEditor implements TableCellEditor {
    final JSpinner spinner = new JSpinner();

    public EditorSpinner(Ventas ventas) {
        spinner.addChangeListener(e -> {
            int fila = ventas.getTableProductos().getEditingRow();
            ventas.actualizarListaVentas(fila, (int) spinner.getValue());
        });
    }

    @Override
    public Component getTableCellEditorComponent(JTable tabla, Object valor, boolean isSelected, int fila, int columna) {
        int valorActual = (valor instanceof Integer) ? (Integer) valor : 0;
        int cantidadMaxima = (tabla.getModel().getValueAt(fila, 7) instanceof Integer) ? (Integer) tabla.getModel().getValueAt(fila, 7) : 0;
        spinner.setModel(new SpinnerNumberModel(valorActual, 0, cantidadMaxima, 1));
        return spinner;
    }

    @Override
    public Object getCellEditorValue() {
        return spinner.getValue();
    }
}
