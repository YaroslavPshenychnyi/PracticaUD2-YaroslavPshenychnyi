package src.gui;

import com.github.lgooddatepicker.components.DatePicker;
import src.products.SoftwareProduct;

import javax.swing.*;

public class DevOpsToolForm implements View {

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

    // ✅ JComboBox вместо JTextField
    private JComboBox<String> categoryBox;
    private JCheckBox cloudBasedBox;

    private JButton createButton;
    private JButton importButton;
    private JButton exportButton;
    private JButton deleteButton;

    // ⚠️ Controller ожидает table / list
    private JTable table;
    private JList<SoftwareProduct> list1;

    public DevOpsToolForm() {
        devOpsRadioButton.setSelected(true);
        list1.setModel(new DefaultListModel<>());
    }

    // ====== ГЕТТЕРЫ ДЛЯ CONTROLLER ======

    public JTable getTable() {
        return table;
    }

    public JButton getCreateButton() {
        return createButton;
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

    public JComboBox<String> getCategoryBox() {
        return categoryBox;
    }

    public JCheckBox getCloudBasedBox() {
        return cloudBasedBox;
    }

    public JList<SoftwareProduct> getList1() {
        return list1;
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

    @Override
    public JComponent getSwingViewComponent() {
        return mainPanel;
    }
}
