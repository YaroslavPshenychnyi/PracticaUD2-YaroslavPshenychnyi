package src.gui.forms;

import com.github.lgooddatepicker.components.DatePicker;
import src.gui.View;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class IDEForm {

    private JPanel mainPanel;

    private JTextField nameField;
    private JTextField developerField;
    private DatePicker datePicker;
    private JTextField licenceField;
    private JTextField sizeField;
    private JTextField descField;

    private JComboBox<String> supportedLanguageBox;
    private JCheckBox supportPluginsBox;

    private JButton createButton;
    private JButton deleteButton;

    private JTable table;
    private JSpinner proveedorID;

    public IDEForm() {
        table.setModel(new DefaultTableModel(
                new Object[]{"ID", "Name", "Developer", "Date", "Licence", "Size", "Description", "SupportedLanguage", "SupportPlugins", "SupplierID"},
                0
        ) {
            //Solo para leer
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });

        table.setPreferredScrollableViewportSize(new Dimension(600, 200));
        table.setMinimumSize(new Dimension(600, 200));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

    }

    public JTable getTable() {
        return table;
    }

    public JSpinner getProveedorID() {
        return proveedorID;
    }

    public JPanel getMainPanel() {
        return mainPanel;
    }

    public JTextField getNameField() {
        return nameField;
    }

    public JTextField getDeveloperField() {
        return developerField;
    }

    public DatePicker getDatePicker() {
        return datePicker;
    }

    public JTextField getLicenceField() {
        return licenceField;
    }

    public JTextField getSizeField() {
        return sizeField;
    }

    public JTextField getDescField() {
        return descField;
    }

    public JComboBox<String> getSupportedLanguageBox() {
        return supportedLanguageBox;
    }

    public JCheckBox getSupportedPluginsBox() {
        return supportPluginsBox;
    }

    public JButton getCreateButton() {
        return createButton;
    }


    public JButton getDeleteButton() {
        return deleteButton;
    }
}
