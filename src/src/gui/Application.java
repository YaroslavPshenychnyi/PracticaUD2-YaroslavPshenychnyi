package src.gui;

import src.products.DevOpsTool;
import src.products.Framework;
import src.products.IDE;
import src.products.SoftwareProduct;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Properties;

public class Application {
    private ArrayList<SoftwareProduct> allProducts;
    private ArrayList<IDE> allIDEs;
    private ArrayList<Framework> allFrameworks;
    private ArrayList<DevOpsTool> allDevOpsTools;

    private Connection connection;
    private Properties properties;

    private String ip;
    private String port;
    private String dbname;
    private String user;
    private String password;

    public Application() {
        this.allProducts = new ArrayList<>();
        this.allIDEs = new ArrayList<>();
        this.allFrameworks = new ArrayList<>();
        this.allDevOpsTools = new ArrayList<>();
        this.properties = new Properties();
        this.connection = null;

        reloadProperties();
        connectToDB();
    }

    public void reloadProperties() {
        try {
            this.properties.load(new FileInputStream("config.properties"));
            ip = this.properties.getProperty("ip");
            port = this.properties.getProperty("port");
            dbname = this.properties.getProperty("dbname");
            user = this.properties.getProperty("user");
            password = this.properties.getProperty("password");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void connectToDB() {
        if (this.connection != null) {
            try {
                this.connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        try {
            this.connection = DriverManager.getConnection("jdbc:mysql://" + ip + ":" + port + "/" + dbname, user, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
