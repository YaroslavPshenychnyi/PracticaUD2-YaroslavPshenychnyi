package src.gui.forms;

import com.github.lgooddatepicker.components.DatePicker;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class SupplierForm {
    private JPanel mainPanel;
    private JTextField nombre;
    private JTextField pais;
    private JTextField email;
    private JTextField telefono;
    private JButton createButton;
    private JButton deleteButton;
    private DatePicker fecha;
    private JTable table;

    public SupplierForm() {
        table.setModel(new DefaultTableModel(
                new Object[]{"ID", "Nombre", "País", "Email", "Teléfono", "Fecha Registro"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // ячейки нельзя редактировать
            }
        });

        table.setPreferredScrollableViewportSize(new Dimension(600, 200));
        table.setMinimumSize(new Dimension(600, 200));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    public JPanel getMainPanel() {
        return mainPanel;
    }

    public JTextField getNombre() {
        return nombre;
    }

    public JTextField getPais() {
        return pais;
    }

    public JTextField getEmail() {
        return email;
    }

    public JTextField getTelefono() {
        return telefono;
    }

    public JButton getCreateButton() {
        return createButton;
    }

    public JButton getDeleteButton() {
        return deleteButton;
    }

    public DatePicker getFecha() {
        return fecha;
    }

    public JTable getTable() {
        return table;
    }
}
