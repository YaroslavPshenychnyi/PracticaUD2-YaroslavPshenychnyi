package src.gui.controllers;

import src.Settings;
import src.gui.Application;
import src.gui.Controller;
import src.gui.WrappedModel;
import src.gui.WrappedView;
import src.gui.forms.SettingsForm;

import javax.swing.*;
import java.io.IOException;
import java.sql.SQLException;

public class SettingsController extends Controller<WrappedModel<Application>, WrappedView<SettingsForm>> {

    public SettingsController(Controller<?, ?> parent, WrappedModel<Application> model) {
        super(parent, model, new WrappedView<>(new SettingsForm()));
    }

    public void initController() {
        SettingsForm view = getView().get();

        view.getSavePropertiesButton().addActionListener(e -> {
            Settings.saveProperties(
                    view.getIp().getText().trim(),
                    view.getPort().getText().trim(),
                    view.getDBName().getText().trim(),
                    view.getUsername().getText().trim(),
                    view.getPassword().getText().trim()
            );

            JOptionPane.showMessageDialog(
                    view.getMainPanel(),
                    "Settings saved successfully"
            );
        });

        view.getRefreshDatabaseButton().addActionListener(e -> {
            try {
                Application app = getModel().get();
                if (app == null) {
                    app = new Application();
                    getModel().set(app);
                }

                app.connectToDB();

                ((MainController) getParent()).refreshTables();

                JOptionPane.showMessageDialog(
                        view.getMainPanel(),
                        "Database connection refreshed"
                );

            } catch (SQLException ex) {
                getModel().set(null);
                ((MainController) getParent()).refreshTables();

                JOptionPane.showMessageDialog(
                        view.getMainPanel(),
                        "Cannot connect to database:\n" + ex.getMessage(),
                        "Connection error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        view.getCreateDatabaseButton().addActionListener(e -> {
            try {
                Application app = getModel().get();
                if (app == null) {
                    app = new Application();
                    getModel().set(app);
                }

                app.connectToServer();
                app.getDB().createDatabase(Settings.getDbname());
                app.connectToDB();

                ((MainController) getParent()).refreshTables();

                JOptionPane.showMessageDialog(
                        view.getMainPanel(),
                        "Database created successfully"
                );

            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(
                        view.getMainPanel(),
                        "Error creating database:\n" + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        view.getDeleteDatabaseButton().addActionListener(e -> {
            int result = JOptionPane.showConfirmDialog(
                    view.getMainPanel(),
                    "Are you sure you want to delete the database?",
                    "Confirm",
                    JOptionPane.YES_NO_OPTION
            );

            if (result != JOptionPane.YES_OPTION) return;

            try {
                Application app = getModel().get();
                if (app == null) {
                    app = new Application();
                    getModel().set(app);
                }

                app.connectToServer();
                app.getDB().deleteDatabase(Settings.getDbname());

                getModel().set(null);
                ((MainController) getParent()).refreshTables();

                JOptionPane.showMessageDialog(
                        view.getMainPanel(),
                        "Database deleted successfully"
                );

            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(
                        view.getMainPanel(),
                        "Error deleting database:\n" + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        view.getIp().setText(Settings.getIp());
        view.getPort().setText(Settings.getPort());
        view.getDBName().setText(Settings.getDbname());
        view.getUsername().setText(Settings.getUser());
        view.getPassword().setText(Settings.getPassword());
    }
}
