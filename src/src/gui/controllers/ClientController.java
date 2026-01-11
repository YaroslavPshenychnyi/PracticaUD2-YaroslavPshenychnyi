package src.gui.controllers;

import src.app.Cliente;
import src.gui.Application;
import src.gui.Controller;
import src.gui.WrappedModel;
import src.gui.WrappedView;
import src.gui.forms.ClientForm;
import src.gui.forms.SupplierForm;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class ClientController extends Controller<WrappedModel<Application>, WrappedView<ClientForm>> {

    public ClientController(Controller<?, ?> parent, WrappedModel<Application> model) {
        super(parent, model, new WrappedView<ClientForm>(new ClientForm()));
        loadTable();
    }

    public void loadTable() {
        ClientForm form = getView().get();
        DefaultTableModel tableModel = (DefaultTableModel) form.getTable().getModel();
        tableModel.setRowCount(0);

        try {
            ArrayList<Cliente> clientes = getModel().get().getAllClientes();
            for (Cliente c : clientes) {
                Object[] row = new Object[]{
                        c.getId(),
                        c.getNombre(),
                        c.getEmail(),
                        c.getTipo(),
                        c.getFechaAlta(),
                        c.isActivo()
                };
                tableModel.addRow(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(form.getMainPanel(),
                    "Clients loading error:\n" + e.getMessage(),
                    "SQL Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public void initController() {
        ClientForm form = getView().get();

        form.getCreateButton().addActionListener(e -> {
            try {
                String nombre = form.getNombre().getText();
                String email = form.getEmail().getText();
                String tipo = form.getTipo().getSelectedItem().toString();
                LocalDate fechaAlta = form.getFecha().getDate();
                boolean activo = form.getActivo().isSelected();

                Cliente c = new Cliente(nombre, email, tipo, fechaAlta, activo);
                getModel().get().addCliente(c);

                loadTable();
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(form.getMainPanel(),
                        "Error client writing:\n" + ex.getMessage(),
                        "SQL Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        form.getDeleteButton().addActionListener(e -> {
            int row = form.getTable().getSelectedRow();
            if (row >= 0) {
                int id = (int) form.getTable().getValueAt(row, 0);
                try {
                    getModel().get().deleteCliente(id);
                    loadTable();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(form.getMainPanel(),
                            "Deleting Error:\n" + ex.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(form.getMainPanel(),
                        "Choose client for delete",
                        "Warning",
                        JOptionPane.WARNING_MESSAGE);
            }
        });
    }
}
