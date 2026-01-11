package src.gui;

import src.DB;
import src.app.*;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Properties;

public class Application {

    private DB db;
    private Connection connection;
    private Properties properties;

    private String ip;
    private String port;
    private String dbname;
    private String user;
    private String password;

    public Application() {
        this.properties = new Properties();
        this.connection = null;

        reloadProperties();
        connectToDB();

        this.db = new DB(this.connection);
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
            this.connection = DriverManager.getConnection(
                    "jdbc:mysql://" + ip + ":" + port + "/" + dbname,
                    user,
                    password
            );
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void addCliente(Cliente cliente) throws SQLException {
        db.addCliente(cliente);
    }

    public ArrayList<Cliente> getAllClientes() throws SQLException {
        return db.getAllClientes();
    }

    public ArrayList<Cliente> findClienteByName(String nombre) throws SQLException {
        return db.findClienteByName(nombre);
    }

    public Cliente getClienteById(int id) throws SQLException {
        return db.getClienteById(id);
    }

    public void updateCliente(Cliente cliente) throws SQLException {
        db.updateCliente(cliente);
    }

    public void deleteCliente(int id) throws SQLException {
        db.deleteCliente(id);
    }


    public void addProveedor(Proveedor proveedor) throws SQLException {
        db.addProveedor(proveedor);
    }

    public ArrayList<Proveedor> getAllProveedores() throws SQLException {
        return db.getAllProveedores();
    }

    public ArrayList<Proveedor> findProveedorByName(String nombre) throws SQLException {
        return db.findProveedorByName(nombre);
    }

    public Proveedor getProveedorById(int id) throws SQLException {
        return db.getProveedorById(id);
    }

    public void updateProveedor(Proveedor proveedor) throws SQLException {
        db.updateProveedor(proveedor);
    }

    public void deleteProveedor(int id) throws SQLException {
        db.deleteProveedor(id);
    }

    public void addIDE(IDE ide) throws SQLException {
        db.addIDE(ide);
    }

    public ArrayList<IDE> getAllIDEs() throws SQLException {
        return db.getAllIDEs();
    }

    public ArrayList<IDE> findIDEByName(String name) throws SQLException {
        return db.findIDEByName(name);
    }

    public IDE getIDEById(int id) throws SQLException {
        return db.getIDEById(id);
    }

    public void updateIDE(IDE ide) throws SQLException {
        db.updateIDE(ide);
    }

    public void deleteIDE(int id) throws SQLException {
        db.deleteIDE(id);
    }

    public void addFramework(Framework framework) throws SQLException {
        db.addFramework(framework);
    }

    public ArrayList<Framework> getAllFrameworks() throws SQLException {
        return db.getAllFrameworks();
    }

    public ArrayList<Framework> findFrameworkByName(String name) throws SQLException {
        return db.findFrameworkByName(name);
    }

    public Framework getFrameworkById(int id) throws SQLException {
        return db.getFrameworkById(id);
    }

    public void updateFramework(Framework framework) throws SQLException {
        db.updateFramework(framework);
    }

    public void deleteFramework(int id) throws SQLException {
        db.deleteFramework(id);
    }


    public void addDevOpsTool(DevOpsTool tool) throws SQLException {
        db.addDevopsTool(tool);
    }

    public ArrayList<DevOpsTool> getAllDevOpsTools() throws SQLException {
        return db.getAllDevopsTools();
    }

    public ArrayList<DevOpsTool> findDevOpsToolByName(String name) throws SQLException {
        return db.findDevopsToolByName(name);
    }

    public DevOpsTool getDevOpsToolById(int id) throws SQLException {
        return db.getDevopsToolById(id);
    }

    public void updateDevOpsTool(DevOpsTool tool) throws SQLException {
        db.updateDevopsTool(tool);
    }

    public void deleteDevOpsTool(int id) throws SQLException {
        db.deleteDevopsTool(id);
    }
}
