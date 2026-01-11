package src.gui.controllers;

import src.app.Framework;
import src.gui.Application;
import src.gui.Controller;
import src.gui.WrappedModel;
import src.gui.WrappedView;
import src.gui.forms.FrameworkForm;

import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class FrameworkController
        extends Controller<WrappedModel<Application>, WrappedView<FrameworkForm>> {

    public FrameworkController(MainController parent, WrappedModel<Application> model) {
        super(parent, model, new WrappedView<>(new FrameworkForm()));
        loadTable();
    }

    public void loadTable() {
        DefaultTableModel tableModel =
                (DefaultTableModel) getView().get().getTable().getModel();
        tableModel.setRowCount(0);

        if(getModel().get() == null) return;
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
            if(getModel().get() == null) return;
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
            if(getModel().get() == null) return;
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

        TableModel model = getView().get().getTable().getModel();
        model.addTableModelListener(new TableModelListener() {
            @Override
            public void tableChanged(TableModelEvent e) {
                if(getModel().get() == null) return;
                if (e.getType() != TableModelEvent.UPDATE) return;

                int row = e.getFirstRow();
                int column = e.getColumn();

                if (row < 0 || column < 0) return;

                int id = (int) model.getValueAt(row, 0);
                try {
                    Framework framework = getModel().get().getFrameworkById(id);

                    Object value = model.getValueAt(row, column);
                    switch (column) {
                        case 1:
                            framework.setProductName((String) value);
                            break;
                        case 2:
                            framework.setDeveloper((String) value);
                            break;
                        case 3:
                            framework.setLaunchDate(LocalDate.parse(model.getValueAt(row, column).toString()));
                            break;
                        case 4:
                            framework.setLicence((String) value);
                            break;
                        case 5:
                            framework.setSizeMB(Double.parseDouble(model.getValueAt(row, column).toString()));
                            break;
                        case 6:
                            framework.setDescription((String) value);
                            break;
                        case 7:
                            framework.setSupportLanguage((String) value);
                            break;
                        case 8:
                            framework.setCurrentVersion((String) value);
                            break;
                        case 9:
                            framework.setProveedorId(Integer.parseInt(model.getValueAt(row, column).toString()));
                            break;
                    }

                    getModel().get().updateFramework(framework);
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        });
    }
}


