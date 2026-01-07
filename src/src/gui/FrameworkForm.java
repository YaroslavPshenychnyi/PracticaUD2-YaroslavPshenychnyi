package src.gui;

import com.github.lgooddatepicker.components.DatePicker;
import src.products.SoftwareProduct;

import javax.swing.*;

public class FrameworkForm implements View {

    private JPanel mainPanel;

    // Radio buttons (верхнее переключение — НЕ ТРОГАЕМ)
    private JRadioButton ideRadioButton;
    private JRadioButton frameworkRadioButton;
    private JRadioButton devOpsRadioButton;

    // Общие поля SoftwareProduct
    private JTextField nameField;
    private JTextField developerField;
    private DatePicker datePicker;
    private JTextField licenceField;
    private JTextField sizeField;
    private JTextField descField;

    // Framework-specific
    private JComboBox<String> supportedLanguageBox;
    private JTextField currentVersionField;

    // Buttons
    private JButton createButton;
    private JButton importButton;
    private JButton exportButton;
    private JButton deleteButton;

    // List / Table (контроллеры часто это ожидают)
    private JTable table;
    private JList<SoftwareProduct> list1;

    public FrameworkForm() {
        frameworkRadioButton.setSelected(true);
        list1.setModel(new DefaultListModel<>());
    }

    // ================== ГЕТТЕРЫ ДЛЯ CONTROLLER ==================

    public JPanel getMainPanel() {
        return mainPanel;
    }

    public JTable getTable() {
        return table;
    }

    public JList<SoftwareProduct> getList1() {
        return list1;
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

    // ============================================================

    @Override
    public JComponent getSwingViewComponent() {
        return mainPanel;
    }
}
