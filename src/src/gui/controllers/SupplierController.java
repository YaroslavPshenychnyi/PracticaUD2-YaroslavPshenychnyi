package src.gui.controllers;

import src.app.Proveedor;
import src.gui.Application;
import src.gui.Controller;
import src.gui.WrappedModel;
import src.gui.WrappedView;
import src.gui.forms.SupplierForm;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class SupplierController extends Controller<WrappedModel<Application>, WrappedView<SupplierForm>> {

    public SupplierController(Controller<?, ?> parent, WrappedModel<Application> model) {
        super(parent, model, new WrappedView<SupplierForm>(new SupplierForm()));
        loadTable();
    }

    public void loadTable() {
        SupplierForm form = getView().get();
        DefaultTableModel tableModel = (DefaultTableModel) form.getTable().getModel();
        tableModel.setRowCount(0);

        try {
            ArrayList<Proveedor> proveedores = getModel().get().getAllProveedores();
            for (Proveedor p : proveedores) {
                Object[] row = new Object[]{
                        p.getId(),
                        p.getNombre(),
                        p.getPais(),
                        p.getEmail(),
                        p.getTelefono(),
                        p.getFechaRegistro()
                };
                tableModel.addRow(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void initController() {
        SupplierForm form = getView().get();

        form.getCreateButton().addActionListener(e -> {
            try {
                String nombre = form.getNombre().getText();
                String pais = form.getPais().getText();
                String email = form.getEmail().getText();
                String telefono = form.getTelefono().getText();
                LocalDate fechaRegistro = form.getFecha().getDate();

                Proveedor p = new Proveedor(nombre, pais, email, telefono, fechaRegistro);

                getModel().get().addProveedor(p);

                loadTable();
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(form.getMainPanel(),
                        "SQL Error:\n" + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        });

        form.getDeleteButton().addActionListener(e -> {
            int row = form.getTable().getSelectedRow();
            if (row >= 0) {
                int id = (int) form.getTable().getValueAt(row, 0);
                try {
                    getModel().get().deleteProveedor(id);
                    loadTable();
                    ((MainController)getParent()).refreshTables();
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(form.getMainPanel(),
                            "Supplier deleting error:\n" + ex.getMessage(),
                            "SQL Error",
                            JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace();
                }
            } else {
                JOptionPane.showMessageDialog(form.getMainPanel(),
                        "Choose supplier to delete",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE);
            }
        });
    }
}
