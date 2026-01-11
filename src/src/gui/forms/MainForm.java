package src.gui.forms;

import javax.swing.*;

public class MainForm {
    private JPanel mainPanel;
    private JTabbedPane tabbedPane;
    private JPanel productsPanel;
    private JPanel clientsPanel;
    private JPanel suppliersPanel;
    private JTabbedPane tabbedPane1;
    private JPanel IDEPanel;
    private JPanel frameworkPanel;
    private JPanel devOpsPanel;
    private JPanel ideContainer;
    private JPanel frameworkContainer;
    private JPanel devOpsContainer;
    private JPanel suppliersContainer;
    private JPanel clientsContainer;
    private JPanel settingsPanel;
    private JPanel settingsContainer;

    private JFrame window;

    public MainForm() {
        window = new JFrame();
        window.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        window.add(mainPanel);
        window.setSize(800, 600);
    }

    public JPanel getIdeContainer() {
        return ideContainer;
    }

    public JPanel getFrameworkContainer() {
        return frameworkContainer;
    }

    public JPanel getDevOpsContainer() {
        return devOpsContainer;
    }

    public JPanel getSuppliersContainer() {
        return suppliersContainer;
    }

    public JPanel getClientsContainer() {
        return clientsContainer;
    }

    public JFrame getWindow() {
        return window;
    }

    public JPanel getMainPanel() {
        return mainPanel;
    }

    public JTabbedPane getTabbedPane() {
        return tabbedPane;
    }

    public JPanel getProductsPanel() {
        return productsPanel;
    }

    public JPanel getClientsPanel() {
        return clientsPanel;
    }

    public JPanel getSuppliersPanel() {
        return suppliersPanel;
    }

    public JPanel getSettingsContainer() {
        return settingsContainer;
    }
}
