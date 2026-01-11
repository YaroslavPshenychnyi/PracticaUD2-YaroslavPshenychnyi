package src.gui.controllers;

import src.app.IDE;
import src.gui.Application;
import src.gui.Controller;
import src.gui.WrappedModel;
import src.gui.WrappedView;
import src.gui.forms.IDEForm;

import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class IDEController extends Controller<WrappedModel<Application>, WrappedView<IDEForm>> {

    public IDEController(MainController parent, WrappedModel<Application> model) {
        super(parent, model, new WrappedView<>(new IDEForm()));
        loadTable();
    }

    public void loadTable() {
        DefaultTableModel tableModel =
                (DefaultTableModel) getView().get().getTable().getModel();
        tableModel.setRowCount(0);
        if (getModel().get() != null) {
            try {
                ArrayList<IDE> ides = getModel().get().getAllIDEs();
                if (ides != null) {
                    for (IDE i : ides) {
                        Object[] row = new Object[]{
                                i.getId(),
                                i.getProductName(),
                                i.getDeveloper(),
                                i.getLaunchDate(),
                                i.getLicence(),
                                i.getSizeMB(),
                                i.getDescription(),
                                i.getSupportedLanguage(),
                                i.isSupportPlugins(),
                                i.getProveedorId()
                        };
                        tableModel.addRow(row);
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public void initController() {
        getView().get().getCreateButton().addActionListener(e -> {
            if (getModel().get() != null) {
                IDEForm f = getView().get();
                IDE i = new IDE(
                        f.getNameField().getText(),
                        f.getDeveloperField().getText(),
                        f.getDatePicker().getDate(),
                        f.getLicenceField().getText(),
                        Double.parseDouble(f.getSizeField().getText()),
                        f.getDescField().getText(),
                        f.getSupportedLanguageBox().getSelectedItem().toString(),
                        f.getSupportedPluginsBox().isSelected(),
                        (int) f.getProveedorID().getValue()
                );

                try {
                    getModel().get().addIDE(i);
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
                loadTable();
            }
        });

        getView().get().getDeleteButton().addActionListener(e -> {
            if (getModel().get() != null) {
                int row = getView().get().getTable().getSelectedRow();
                if (row >= 0) {
                    int id = (int) getView().get().getTable().getValueAt(row, 0);
                    try {
                        getModel().get().deleteIDE(id);
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                    }
                    loadTable();
                }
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
                    IDE ide = getModel().get().getIDEById(id);

                    Object value = model.getValueAt(row, column);
                    switch (column) {
                        case 1:
                            ide.setProductName((String) value);
                            break;
                        case 2:
                            ide.setDeveloper((String) value);
                            break;
                        case 3:
                            ide.setLaunchDate(LocalDate.parse(model.getValueAt(row, column).toString()));
                            break;
                        case 4:
                            ide.setLicence((String) value);
                            break;
                        case 5:
                            ide.setSizeMB(Double.parseDouble(model.getValueAt(row, column).toString()));
                            break;
                        case 6:
                            ide.setDescription((String) value);
                            break;
                        case 7:
                            ide.setSupportedLanguage((String) value);
                            break;
                        case 8:
                            ide.setSupportPlugins((Boolean) model.getValueAt(row, column));
                            break;
                        case 9:
                            ide.setProveedorId(Integer.parseInt(model.getValueAt(row, column).toString()));
                            break;
                    }

                    getModel().get().updateIDE(ide);

                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        });

    }
}
