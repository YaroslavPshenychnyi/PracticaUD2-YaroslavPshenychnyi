package src.gui.controllers;

import src.app.DevOpsTool;
import src.gui.Application;
import src.gui.Controller;
import src.gui.WrappedModel;
import src.gui.WrappedView;
import src.gui.forms.DevOpsToolForm;

import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;
import java.util.ArrayList;

public class DevOpsToolsController
        extends Controller<WrappedModel<Application>, WrappedView<DevOpsToolForm>> {

    public DevOpsToolsController(MainController parent, WrappedModel<Application> model) {
        super(parent, model, new WrappedView<>(new DevOpsToolForm()));
        loadTable();
    }

    private void loadTable() {
        DefaultTableModel tableModel =
                (DefaultTableModel) getView().get().getTable().getModel();
        tableModel.setRowCount(0); // Очистка таблицы

        try {
            ArrayList<DevOpsTool> tools = getModel().get().getAllDevOpsTools();
            if (tools != null) {
                for (DevOpsTool d : tools) {
                    Object[] row = new Object[]{
                            d.getId(),
                            d.getProductName(),
                            d.getDeveloper(),
                            d.getLaunchDate(),
                            d.getLicence(),
                            d.getSizeMB(),
                            d.getDescription(),
                            d.getCategoria(),
                            d.isCloudBased(),
                            d.getProveedorId()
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
            DevOpsTool d = new DevOpsTool(
                    getView().get().getNameField().getText(),
                    getView().get().getDeveloperField().getText(),
                    getView().get().getDatePicker().getDate(),
                    getView().get().getLicenceField().getText(),
                    Double.parseDouble(getView().get().getSizeField().getText()),
                    getView().get().getDescField().getText(),
                    getView().get().getCategoryBox().getSelectedItem().toString(),
                    getView().get().getCloudBasedBox().isSelected(),
                    (int) getView().get().getProveedorID().getValue()
            );

            try {
                getModel().get().addDevOpsTool(d);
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
                    getModel().get().deleteDevOpsTool(id);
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

        getView().get().getIdeRadioButton().addActionListener(e -> {
//            MainController parent = (MainController) getParent();
//            parent.removeChild(this);
//            IDEController ideController = new IDEController(parent, getModel());
//            ideController.initController();
//            parent.addChild(ideController);
//            parent.getView().get().setProductPanelToSet(ideController.getView().get().getMainPanel());
        });
    }
}
