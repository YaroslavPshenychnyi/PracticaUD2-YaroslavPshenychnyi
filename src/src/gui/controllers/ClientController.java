package src.gui.controllers;

import src.app.Cliente;
import src.gui.Application;
import src.gui.Controller;
import src.gui.WrappedModel;
import src.gui.WrappedView;
import src.gui.forms.ClientForm;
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

public class ClientController extends Controller<WrappedModel<Application>, WrappedView<ClientForm>> {

    public ClientController(Controller<?, ?> parent, WrappedModel<Application> model) {
        super(parent, model, new WrappedView<ClientForm>(new ClientForm()));
        loadTable();
    }

    public void loadTable() {
        ClientForm form = getView().get();
        DefaultTableModel tableModel = (DefaultTableModel) form.getTable().getModel();
        tableModel.setRowCount(0);

        if (getModel().get() == null) return;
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
            if (getModel().get() == null) return;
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
            if (getModel().get() == null) return;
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

        TableModel model = getView().get().getTable().getModel();
        model.addTableModelListener(new TableModelListener() {
            @Override
            public void tableChanged(TableModelEvent e) {
                if (getModel().get() == null) return;
                if (e.getType() != TableModelEvent.UPDATE) return;

                int row = e.getFirstRow();
                int column = e.getColumn();

                if (row < 0 || column < 0) return;

                int id = (int) model.getValueAt(row, 0);
                try {
                    Cliente client = getModel().get().getClienteById(id);

                    Object value = model.getValueAt(row, column);
                    switch (column) {
                        case 1:
                            client.setNombre((String) value);
                            break;
                        case 2:
                            client.setEmail((String) value);
                            break;
                        case 3:
                            client.setTipo((String) value);
                            break;
                        case 4:
                            client.setFechaAlta(LocalDate.parse(model.getValueAt(row, column).toString()));
                            break;
                        case 5:
                            client.setActivo((Boolean) model.getValueAt(row, column));
                            break;
                    }

                    getModel().get().updateCliente(client);
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        });
    }
}
