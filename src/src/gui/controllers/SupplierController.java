package src.gui.controllers;

import src.app.Proveedor;
import src.gui.Application;
import src.gui.Controller;
import src.gui.WrappedModel;
import src.gui.WrappedView;
import src.gui.forms.SupplierForm;

import javax.swing.*;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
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

        if (getModel().get() != null) {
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
    }

    public void initController() {
        SupplierForm form = getView().get();

        form.getCreateButton().addActionListener(e -> {
            if (getModel().get() != null) {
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
            }
        });

        form.getDeleteButton().addActionListener(e -> {
            if (getModel().get() == null) return;
            int row = form.getTable().getSelectedRow();
            if (row >= 0) {
                int id = (int) form.getTable().getValueAt(row, 0);
                try {
                    getModel().get().deleteProveedor(id);
                    loadTable();
                    ((MainController) getParent()).refreshTables();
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

        TableModel model = getView().get().getTable().getModel();
        model.addTableModelListener(new TableModelListener() {
            @Override
            public void tableChanged(TableModelEvent e) {
                if (e.getType() != TableModelEvent.UPDATE) return;

                int row = e.getFirstRow();
                int column = e.getColumn();

                if (row < 0 || column < 0) return;

                int id = (int) model.getValueAt(row, 0);
                try {
                    Proveedor proveedor = getModel().get().getProveedorById(id);

                    Object value = model.getValueAt(row, column);
                    switch (column) {
                        case 1:
                            proveedor.setNombre((String) value);
                            break;
                        case 2:
                            proveedor.setPais((String) value);
                            break;
                        case 3:
                            proveedor.setEmail((String) value);
                            break;
                        case 4:
                            proveedor.setTelefono((String) value);
                            break;
                        case 5:
                            proveedor.setFechaRegistro(LocalDate.parse(model.getValueAt(row, column).toString()));
                            break;
                    }

                    getModel().get().updateProveedor(proveedor);
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        });
    }
}
