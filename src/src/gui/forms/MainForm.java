package src.gui.forms;

import javax.swing.*;

public class MainForm {
    private JPanel mainPanel;
    private JTabbedPane tabbedPane;
    private JPanel productsPanel;
    private JPanel clientsPanel;
    private JPanel suppliersPanel;

    private JFrame window;

    public MainForm() {
        window = new JFrame();
        window.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        window.add(mainPanel);
        window.setSize(800, 600);
        window.setVisible(true);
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
}
