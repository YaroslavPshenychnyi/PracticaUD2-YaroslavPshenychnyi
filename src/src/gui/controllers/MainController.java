package src.gui.controllers;

import src.Util;
import src.gui.*;
import src.gui.forms.MainForm;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.IOException;
import java.sql.SQLException;

public class MainController extends Controller<WrappedModel<Application>, WrappedView<MainForm>> implements WindowListener {

    private IDEController ic;
    private FrameworkController frc;
    private DevOpsToolsController dc;
    private ClientController cc;
    private SupplierController sc;
    private SettingsController scp;

    public MainController(){
        super(null, new WrappedModel<Application>(new Application()),
                new WrappedView<MainForm>(new MainForm()));
        try {
            getModel().get().connectToDB();
        } catch (SQLException ignored) {
            getModel().set(null);
        }
        this.getView().get().getWindow().addWindowListener(this);
    }

    public void initController() {
        MainForm view = getView().get();

        ic = new IDEController(this, getModel());
        frc = new FrameworkController(this, getModel());
        dc = new DevOpsToolsController(this, getModel());
        cc = new ClientController(this, getModel());
        sc = new SupplierController(this, getModel());
        scp = new SettingsController(this, getModel());

        ic.initController();
        frc.initController();
        dc.initController();
        cc.initController();
        sc.initController();
        scp.initController();

        view.getFrameworkContainer().add(frc.getView().get().getMainPanel(), BorderLayout.CENTER);
        view.getIdeContainer().add(ic.getView().get().getMainPanel(), BorderLayout.CENTER);
        view.getDevOpsContainer().add(dc.getView().get().getMainPanel(), BorderLayout.CENTER);
        view.getSuppliersContainer().add(sc.getView().get().getMainPanel(), BorderLayout.CENTER);
        view.getClientsContainer().add(cc.getView().get().getMainPanel(), BorderLayout.CENTER);
        view.getSettingsContainer().add(scp.getView().get().getMainPanel(), BorderLayout.CENTER);

        addChild(ic);
        addChild(frc);
        addChild(dc);
        addChild(sc);
        addChild(cc);
        addChild(scp);

        view.getWindow().setVisible(true);
    }

    public void refreshTables() {
        ic.loadTable();
        frc.loadTable();
        dc.loadTable();
        sc.loadTable();
        cc.loadTable();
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
