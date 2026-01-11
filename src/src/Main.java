package src;

import src.gui.Application;
import src.gui.controllers.MainController;

import java.io.IOException;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        Settings.initProperties();
        MainController mainController = new MainController();
        mainController.initController();
    }
}