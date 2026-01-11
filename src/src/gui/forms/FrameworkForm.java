package src.gui.forms;

import com.github.lgooddatepicker.components.DatePicker;
import src.app.SoftwareProduct;

import javax.swing.*;

public class FrameworkForm {

    private JPanel mainPanel;

    private JRadioButton ideRadioButton;
    private JRadioButton frameworkRadioButton;
    private JRadioButton devOpsRadioButton;

    private JTextField nameField;
    private JTextField developerField;
    private DatePicker datePicker;
    private JTextField licenceField;
    private JTextField sizeField;
    private JTextField descField;

    private JComboBox<String> supportedLanguageBox;
    private JTextField currentVersionField;

    private JButton createButton;
    private JButton importButton;
    private JButton exportButton;
    private JButton deleteButton;

    private JTable table;
    private JSpinner proveedorID;

    public FrameworkForm() {
        frameworkRadioButton.setSelected(true);
    }

    public JPanel getMainPanel() {
        return mainPanel;
    }

    public JTable getTable() {
        return table;
    }

    public JSpinner getProveedorID() {
        return proveedorID;
    }


    public JButton getCreateButton() {
        return createButton;
    }

    public JButton getImportButton() {
        return importButton;
    }

    public JButton getExportButton() {
        return exportButton;
    }

    public JButton getDeleteButton() {
        return deleteButton;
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

    public JTextField getCurrentVersionField() {
        return currentVersionField;
    }

    public JRadioButton getIdeRadioButton() {
        return ideRadioButton;
    }

    public JRadioButton getFrameworkRadioButton() {
        return frameworkRadioButton;
    }

    public JRadioButton getDevOpsRadioButton() {
        return devOpsRadioButton;
    }
}
