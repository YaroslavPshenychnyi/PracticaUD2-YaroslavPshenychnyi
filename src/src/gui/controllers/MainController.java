package src.gui.controllers;

import src.Util;
import src.gui.Controller;
import src.gui.Model;
import src.gui.View;
import src.gui.forms.MainForm;
import src.gui.models.MainModel;
import src.gui.views.MainView;

import javax.swing.*;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MainController extends Controller<Model<String>, View<MainForm>> implements WindowListener {

    private Connection connection;

    public MainController() {
        super(new Model<String>(new String("Hello")), new View);

        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/software_db","root","");
        } catch (SQLException e) {
            e.printStackTrace();
        }

        this.getView().get().getWindow().addWindowListener(this);

    }

    @Override
    public void windowOpened(WindowEvent e) {

    }

    @Override
    public void windowClosing(WindowEvent e) {
        int resp = Util.mensajeConfirmacion("¿Desea cerrar la ventana?", "Salir");
        if (resp == JOptionPane.OK_OPTION) {
            try {
                connection.close();
            } catch (SQLException ex) {

            }
            System.exit(0);
        }
    }

    @Override
    public void windowClosed(WindowEvent e) {

    }

    @Override
    public void windowIconified(WindowEvent e) {

    }

    @Override
    public void windowDeiconified(WindowEvent e) {

    }

    @Override
    public void windowActivated(WindowEvent e) {

    }

    @Override
    public void windowDeactivated(WindowEvent e) {

    }
}
