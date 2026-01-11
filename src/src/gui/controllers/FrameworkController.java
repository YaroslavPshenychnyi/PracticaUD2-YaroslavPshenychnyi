package src.gui.controllers;

import src.app.Framework;
import src.gui.Application;
import src.gui.Controller;
import src.gui.WrappedModel;
import src.gui.WrappedView;
import src.gui.forms.FrameworkForm;

import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;
import java.util.ArrayList;

public class FrameworkController
        extends Controller<WrappedModel<Application>, WrappedView<FrameworkForm>> {

    public FrameworkController(MainController parent, WrappedModel<Application> model) {
        super(parent, model, new WrappedView<>(new FrameworkForm()));
        loadTable();
    }

    private void loadTable() {
        DefaultTableModel tableModel =
                (DefaultTableModel) getView().get().getTable().getModel();
        tableModel.setRowCount(0);

        try {
            ArrayList<Framework> frameworks = getModel().get().getAllFrameworks();
            if (frameworks != null) {
                for (Framework f : frameworks) {
                    Object[] row = new Object[]{
                            f.getId(),
                            f.getProductName(),
                            f.getDeveloper(),
                            f.getLaunchDate(),
                            f.getLicence(),
                            f.getSizeMB(),
                            f.getDescription(),
                            f.getSupportLanguage(),
                            f.getCurrentVersion(),
                            f.getProveedorId()
                    };
                    tableModel.addRow(row);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void initController() {
        getView().get().getCreateButton().addActionListener(e -> {
            FrameworkForm f = getView().get();
            Framework fr = new Framework(
                    f.getNameField().getText(),
                    f.getDeveloperField().getText(),
                    f.getDatePicker().getDate(),
                    f.getLicenceField().getText(),
                    Double.parseDouble(f.getSizeField().getText()),
                    f.getDescField().getText(),
                    f.getSupportedLanguageBox().getSelectedItem().toString(),
                    f.getCurrentVersionField().getText(),
                    (int) f.getProveedorID().getValue()
            );

            try {
                getModel().get().addFramework(fr);
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            loadTable();
        });

        getView().get().getDeleteButton().addActionListener(e -> {
            int row = getView().get().getTable().getSelectedRow();
            if (row >= 0) {
                int id = (int) getView().get().getTable().getValueAt(row, 0);
                try {
                    getModel().get().deleteFramework(id);
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
                loadTable();
            }
        });

        getView().get().getIdeRadioButton().addActionListener(e -> {
//            MainController parent = (MainController) getParent();
//            parent.removeChild(this);
//            IDEController ideController = new IDEController(parent, getModel());
//            ideController.initController();
//            parent.addChild(ideController);
        });

        getView().get().getDevOpsRadioButton().addActionListener(e -> {
//            MainController parent = (MainController) getParent();
//            parent.removeChild(this);
//            DevOpsToolsController devOpsToolsController = new DevOpsToolsController(parent, getModel());
//            devOpsToolsController.initController();
//            parent.addChild(devOpsToolsController);
        });
    }
}


