package src.gui;

import src.ObjectSerializer;
import src.Util;
import src.products.DevOpsTool;
import src.products.IDE;
import src.products.SoftwareProduct;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.util.ArrayList;

public class DevOpsToolsController
        extends Controller<DevOpsToolsModel, DevOpsToolForm> {

    public DevOpsToolsController(Connection connection) {
        super(new DevOpsToolsModel(connection), new DevOpsToolForm());
        initController();
        loadTable();
    }

    private void loadTable() {
        DefaultTableModel model =
                (DefaultTableModel) getView().getTable().getModel();
        model.setRowCount(0);

        for (Object[] row : getModel().getAllDevOpsTools()) {
            model.addRow(row);
        }
    }

    @Override
    protected void initController() {

        getView().getCreateButton().addActionListener(e -> {
            getModel().insertDevOps(
                    getView().getNameField().getText(),
                    getView().getDeveloperField().getText(),
                    getView().getDatePicker().getDate(),
                    getView().getLicenceField().getText(),
                    Double.parseDouble(getView().getSizeField().getText()),
                    getView().getDescField().getText(),
                    getView().getCategoryBox().getSelectedItem().toString(),
                    getView().getCloudBasedBox().isSelected()
            );
            loadTable();
        });

        getView().getDeleteButton().addActionListener(e -> {
            int row = getView().getTable().getSelectedRow();
            if (row >= 0) {
                int id = (int) getView().getTable().getValueAt(row, 0);
                getModel().deleteDevOps(id);
                loadTable();
            }
        });
    }
}
