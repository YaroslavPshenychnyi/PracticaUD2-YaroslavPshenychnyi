package src.gui;

import src.ObjectSerializer;
import src.Util;
import src.products.Framework;
import src.products.IDE;
import src.products.SoftwareProduct;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.util.ArrayList;

public class FrameworkController
        extends Controller<FrameworkModel, FrameworkForm> {

    public FrameworkController(Connection connection) {
        super(new FrameworkModel(connection), new FrameworkForm());
        initController();
        loadTable();
    }

    private void loadTable() {
        DefaultTableModel model =
                (DefaultTableModel) getView().getTable().getModel();
        model.setRowCount(0);

        for (Object[] row : getModel().getAllFrameworks()) {
            model.addRow(row);
        }
    }

    @Override
    protected void initController() {

        getView().getCreateButton().addActionListener(e -> {
            getModel().insertFramework(
                    getView().getNameField().getText(),
                    getView().getDeveloperField().getText(),
                    getView().getDatePicker().getDate(),
                    getView().getLicenceField().getText(),
                    Double.parseDouble(getView().getSizeField().getText()),
                    getView().getDescField().getText(),
                    getView().getSupportedLanguageBox().getSelectedItem().toString(),
                    getView().getCurrentVersionField().getText()
            );
            loadTable();
        });

        getView().getDeleteButton().addActionListener(e -> {
            int row = getView().getTable().getSelectedRow();
            if (row >= 0) {
                int id = (int) getView().getTable().getValueAt(row, 0);
                getModel().deleteFramework(id);
                loadTable();
            }
        });
    }
}

