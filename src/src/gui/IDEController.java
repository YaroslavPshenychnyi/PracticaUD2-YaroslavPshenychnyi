package src.gui;

import src.gui.forms.IDEForm;

import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class IDEController extends Controller<IDEModel, IDEForm> {

    public IDEController(Connection connection) {
        super(new IDEModel(connection), new IDEForm());
        initController();
        loadTable();
    }

    private void loadTable() {
        DefaultTableModel model =
                (DefaultTableModel) getView().getTable().getModel();
        model.setRowCount(0);

        for (Object[] row : getModel().getAllIDEs()) {
            model.addRow(row);
        }
    }


    private void initController() {

        getView().getCreateButton().addActionListener(e -> {
            getModel().insertIDE(
                    getView().getNameField().getText(),
                    getView().getDeveloperField().getText(),
                    getView().getDatePicker().getDate(),
                    getView().getLicenceField().getText(),
                    Double.parseDouble(getView().getSizeField().getText()),
                    getView().getDescField().getText(),
                    getView().getSupportedLanguageBox().getSelectedItem().toString(),
                    getView().getSupportedPluginsBox().isSelected()
            );
            loadTable();
        });

        getView().getDeleteButton().addActionListener(e -> {
            int row = getView().getTable().getSelectedRow();
            if (row >= 0) {
                int id = (int) getView().getTable().getValueAt(row, 0);
                getModel().deleteIDE(id);
                loadTable();
            }
        });

        getView().getFrameworkRadioButton().addActionListener(e -> {

        });

        getView().getDevOpsRadioButton().addActionListener(e -> {

        });
    }
}