package src;

import src.gui.*;
import src.gui.controllers.MainController;
import src.products.DevOpsTool;
import src.products.Framework;
import src.products.IDE;

public class Main {
    public static void main(String[] args) {
        ObjectSerializer.registerCreator("IDE", IDE::new);
        ObjectSerializer.registerCreator("Framework", Framework::new);
        ObjectSerializer.registerCreator("DevOpsTool", DevOpsTool::new);
        Application application = new Application(new MainController());
    }
}