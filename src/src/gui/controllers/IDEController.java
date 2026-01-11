package src.gui.controllers;

import src.app.IDE;
import src.gui.Application;
import src.gui.Controller;
import src.gui.WrappedModel;
import src.gui.WrappedView;
import src.gui.forms.IDEForm;

import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;
import java.util.ArrayList;

public class IDEController extends Controller<WrappedModel<Application>, WrappedView<IDEForm>> {

    public IDEController(MainController parent ,WrappedModel<Application> model) {
        super(parent, model, new WrappedView<>(new IDEForm()));
        loadTable();
    }

    private void loadTable() {
        DefaultTableModel tableModel =
                (DefaultTableModel) getView().get().getTable().getModel();
        tableModel.setRowCount(0);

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

    public void initController() {
        getView().get().getCreateButton().addActionListener(e -> {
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
        });

        getView().get().getDeleteButton().addActionListener(e -> {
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
        });

        getView().get().getFrameworkRadioButton().addActionListener(e -> {
//            MainController parent = (MainController) getParent();
//            parent.removeChild(this);
//            FrameworkController frameworkController = new FrameworkController(parent, getModel());
//            frameworkController.initController();
//            parent.addChild(frameworkController);
//            parent.getView().get().setProductPanelToSet(frameworkController.getView().get().getMainPanel());
        });

        getView().get().getDevOpsRadioButton().addActionListener(e -> {
//            MainController parent = (MainController) getParent();
//            parent.removeChild(this);
//            DevOpsToolsController devOpsToolsController = new DevOpsToolsController(parent, getModel());
//            devOpsToolsController.initController();
//            parent.addChild(devOpsToolsController);
//            parent.getView().get().setProductPanelToSet(devOpsToolsController.getView().get().getMainPanel());
        });
    }
}
