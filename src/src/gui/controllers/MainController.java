package src.gui.controllers;

import src.Util;
import src.gui.*;
import src.gui.forms.MainForm;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.sql.SQLException;

public class MainController extends Controller<WrappedModel<Application>, WrappedView<MainForm>> implements WindowListener {

    public MainController() {
        super(null, new WrappedModel<Application>(new Application()),
                new WrappedView<MainForm>(new MainForm()));

        this.getView().get().getWindow().addWindowListener(this);
    }

    public void initController() {
        MainForm view = getView().get();

        IDEController ic = new IDEController(this, getModel());
        FrameworkController frc = new FrameworkController(this, getModel());
        DevOpsToolsController dc = new DevOpsToolsController(this, getModel());

        ic.initController();
        frc.initController();
        dc.initController();

        view.getFrameworkContainer().add(frc.getView().get().getMainPanel(), BorderLayout.CENTER);
        view.getIdeContainer().add(ic.getView().get().getMainPanel(), BorderLayout.CENTER);
        view.getDevOpsContainer().add(dc.getView().get().getMainPanel(), BorderLayout.CENTER);

        addChild(ic);
        addChild(frc);
        addChild(dc);

        view.getWindow().setVisible(true);
    }

    @Override
    public void windowOpened(WindowEvent e) {

    }

    @Override
    public void windowClosing(WindowEvent e) {
        int resp = Util.mensajeConfirmacion("¿Desea cerrar la ventana?", "Salir");
        if (resp == JOptionPane.OK_OPTION) {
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
