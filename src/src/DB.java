package src;

import src.app.*;

import java.sql.*;
import java.util.ArrayList;

public class DB {

    private Connection connection;

    public DB(Connection connection) {
        this.connection = connection;
    }

    public Connection getConnection() {
        return connection;
    }

    public void addCliente(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO cliente (nombre, email, tipo, fecha_alta, activo) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getEmail());
            ps.setString(3, cliente.getTipo());
            ps.setDate(4, Date.valueOf(cliente.getFechaAlta()));
            ps.setBoolean(5, cliente.isActivo());
            ps.executeUpdate();
        }
    }

    public ArrayList<Cliente> getAllClientes() throws SQLException {
        ArrayList<Cliente> list = new ArrayList<>();
        try (ResultSet rs = connection.createStatement().executeQuery("SELECT * FROM cliente")) {
            while (rs.next()) {
                list.add(new Cliente(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("email"),
                        rs.getString("tipo"),
                        rs.getDate("fecha_alta").toLocalDate(),
                        rs.getBoolean("activo")
                ));
            }
        }
        return list;
    }

    public ArrayList<Cliente> findClienteByName(String nombre) throws SQLException {
        ArrayList<Cliente> list = new ArrayList<>();
        String sql = "SELECT * FROM cliente WHERE nombre LIKE ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, "%" + nombre + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Cliente(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("email"),
                            rs.getString("tipo"),
                            rs.getDate("fecha_alta").toLocalDate(),
                            rs.getBoolean("activo")
                    ));
                }
            }
        }
        return list;
    }

    public Cliente getClienteById(int id) throws SQLException {
        String sql = "SELECT * FROM cliente WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Cliente(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("email"),
                            rs.getString("tipo"),
                            rs.getDate("fecha_alta").toLocalDate(),
                            rs.getBoolean("activo")
                    );
                }
            }
        }
        return null;
    }

    public void updateCliente(Cliente cliente) throws SQLException {
        String sql = "UPDATE cliente SET nombre=?, email=?, tipo=?, fecha_alta=?, activo=? WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getEmail());
            ps.setString(3, cliente.getTipo());
            ps.setDate(4, Date.valueOf(cliente.getFechaAlta()));
            ps.setBoolean(5, cliente.isActivo());
            ps.setInt(6, cliente.getId());
            ps.executeUpdate();
        }
    }

    public void deleteCliente(int clienteId) throws SQLException {
        connection.setAutoCommit(false);
        try {
            try (PreparedStatement ps1 = connection.prepareStatement(
                    "DELETE FROM cliente_producto WHERE cliente_id = ?")) {
                ps1.setInt(1, clienteId);
                ps1.executeUpdate();
            }

            try (PreparedStatement ps2 = connection.prepareStatement(
                    "DELETE FROM cliente WHERE id = ?")) {
                ps2.setInt(1, clienteId);
                ps2.executeUpdate();
            }

            connection.commit();
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }
    }

    public void addProveedor(Proveedor proveedor) throws SQLException {
        String sql = "INSERT INTO proveedor (nombre, pais, email, telefono, fecha_registro) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, proveedor.getNombre());
            ps.setString(2, proveedor.getPais());
            ps.setString(3, proveedor.getEmail());
            ps.setString(4, proveedor.getTelefono());
            ps.setDate(5, Date.valueOf(proveedor.getFechaRegistro()));
            ps.executeUpdate();
        }
    }

    public ArrayList<Proveedor> getAllProveedores() throws SQLException {
        ArrayList<Proveedor> list = new ArrayList<>();
        try (ResultSet rs = connection.createStatement().executeQuery("SELECT * FROM proveedor")) {
            while (rs.next()) {
                list.add(new Proveedor(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("pais"),
                        rs.getString("email"),
                        rs.getString("telefono"),
                        rs.getDate("fecha_registro").toLocalDate()
                ));
            }
        }
        return list;
    }

    public ArrayList<Proveedor> findProveedorByName(String nombre) throws SQLException {
        ArrayList<Proveedor> list = new ArrayList<>();
        String sql = "SELECT * FROM proveedor WHERE nombre LIKE ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, "%" + nombre + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Proveedor(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("pais"),
                            rs.getString("email"),
                            rs.getString("telefono"),
                            rs.getDate("fecha_registro").toLocalDate()
                    ));
                }
            }
        }
        return list;
    }

    public Proveedor getProveedorById(int id) throws SQLException {
        String sql = "SELECT * FROM proveedor WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Proveedor(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("pais"),
                            rs.getString("email"),
                            rs.getString("telefono"),
                            rs.getDate("fecha_registro").toLocalDate()
                    );
                }
            }
        }
        return null;
    }

    public void updateProveedor(Proveedor proveedor) throws SQLException {
        String sql = "UPDATE proveedor SET nombre=?, pais=?, email=?, telefono=?, fecha_registro=? WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, proveedor.getNombre());
            ps.setString(2, proveedor.getPais());
            ps.setString(3, proveedor.getEmail());
            ps.setString(4, proveedor.getTelefono());
            ps.setDate(5, Date.valueOf(proveedor.getFechaRegistro()));
            ps.setInt(6, proveedor.getId());
            ps.executeUpdate();
        }
    }

    public void deleteProveedor(int proveedorId) throws SQLException {
        connection.setAutoCommit(false);
        try {
            String[] types = {"IDE", "FRAMEWORK", "DEVOPS_TOOL"};
            for (String type : types) {
                String deleteClienteProducto = "DELETE cp FROM cliente_producto cp " +
                        "JOIN " + type.toLowerCase() + " p ON cp.producto_id = p.id " +
                        "WHERE cp.tipo_producto = ? AND p.proveedor_id = ?";
                try (PreparedStatement ps = connection.prepareStatement(deleteClienteProducto)) {
                    ps.setString(1, type);
                    ps.setInt(2, proveedorId);
                    ps.executeUpdate();
                }

                String deleteProducts = "DELETE FROM " + type.toLowerCase() + " WHERE proveedor_id=?";
                try (PreparedStatement ps = connection.prepareStatement(deleteProducts)) {
                    ps.setInt(1, proveedorId);
                    ps.executeUpdate();
                }
            }

            try (PreparedStatement ps = connection.prepareStatement("DELETE FROM proveedor WHERE id=?")) {
                ps.setInt(1, proveedorId);
                ps.executeUpdate();
            }

            connection.commit();
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }
    }

    public void addIDE(IDE ide) throws SQLException {
        String sql = "INSERT INTO ide (product_name, developer, launch_date, licence, size_mb, description, " +
                "supported_language, support_plugins, proveedor_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, ide.getProductName());
            ps.setString(2, ide.getDeveloper());
            ps.setDate(3, Date.valueOf(ide.getLaunchDate()));
            ps.setString(4, ide.getLicence());
            ps.setDouble(5, ide.getSizeMB());
            ps.setString(6, ide.getDescription());
            ps.setString(7, ide.getSupportedLanguage());
            ps.setBoolean(8, ide.isSupportPlugins());
            ps.setInt(9, ide.getProveedorId());
            ps.executeUpdate();
        }
    }

    public ArrayList<IDE> getAllIDEs() throws SQLException {
        ArrayList<IDE> list = new ArrayList<>();
        try (ResultSet rs = connection.createStatement().executeQuery("SELECT * FROM ide")) {
            while (rs.next()) {
                list.add(new IDE(
                        rs.getInt("id"),
                        rs.getString("product_name"),
                        rs.getString("developer"),
                        rs.getDate("launch_date").toLocalDate(),
                        rs.getString("licence"),
                        rs.getDouble("size_mb"),
                        rs.getString("description"),
                        rs.getString("supported_language"),
                        rs.getBoolean("support_plugins"),
                        rs.getInt("proveedor_id")
                ));
            }
        }
        return list;
    }

    public ArrayList<IDE> findIDEByName(String name) throws SQLException {
        ArrayList<IDE> list = new ArrayList<>();
        String sql = "SELECT * FROM ide WHERE product_name LIKE ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, "%" + name + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new IDE(
                            rs.getInt("id"),
                            rs.getString("product_name"),
                            rs.getString("developer"),
                            rs.getDate("launch_date").toLocalDate(),
                            rs.getString("licence"),
                            rs.getDouble("size_mb"),
                            rs.getString("description"),
                            rs.getString("supported_language"),
                            rs.getBoolean("support_plugins"),
                            rs.getInt("proveedor_id")
                    ));
                }
            }
        }
        return list;
    }

    public IDE getIDEById(int id) throws SQLException {
        String sql = "SELECT * FROM ide WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new IDE(
                            rs.getInt("id"),
                            rs.getString("product_name"),
                            rs.getString("developer"),
                            rs.getDate("launch_date").toLocalDate(),
                            rs.getString("licence"),
                            rs.getDouble("size_mb"),
                            rs.getString("description"),
                            rs.getString("supported_language"),
                            rs.getBoolean("support_plugins"),
                            rs.getInt("proveedor_id")
                    );
                }
            }
        }
        return null;
    }

    public void updateIDE(IDE ide) throws SQLException {
        String sql = "UPDATE ide SET product_name=?, developer=?, launch_date=?, licence=?, size_mb=?, " +
                "description=?, supported_language=?, support_plugins=?, proveedor_id=? WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, ide.getProductName());
            ps.setString(2, ide.getDeveloper());
            ps.setDate(3, Date.valueOf(ide.getLaunchDate()));
            ps.setString(4, ide.getLicence());
            ps.setDouble(5, ide.getSizeMB());
            ps.setString(6, ide.getDescription());
            ps.setString(7, ide.getSupportedLanguage());
            ps.setBoolean(8, ide.isSupportPlugins());
            ps.setInt(9, ide.getProveedorId());
            ps.setInt(10, ide.getId());
            ps.executeUpdate();
        }
    }

    public void deleteIDE(int ideId) throws SQLException {
        connection.setAutoCommit(false);
        try {
            try (PreparedStatement ps1 = connection.prepareStatement(
                    "DELETE FROM cliente_producto WHERE tipo_producto='IDE' AND producto_id=?")) {
                ps1.setInt(1, ideId);
                ps1.executeUpdate();
            }
            try (PreparedStatement ps2 = connection.prepareStatement("DELETE FROM ide WHERE id=?")) {
                ps2.setInt(1, ideId);
                ps2.executeUpdate();
            }
            connection.commit();
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }
    }

    public void addFramework(Framework f) throws SQLException {
        String sql = "INSERT INTO framework (product_name, developer, launch_date, licence, size_mb, " +
                "description, support_language, current_version, proveedor_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, f.getProductName());
            ps.setString(2, f.getDeveloper());
            ps.setDate(3, Date.valueOf(f.getLaunchDate()));
            ps.setString(4, f.getLicence());
            ps.setDouble(5, f.getSizeMB());
            ps.setString(6, f.getDescription());
            ps.setString(7, f.getSupportLanguage());
            ps.setString(8, f.getCurrentVersion());
            ps.setInt(9, f.getProveedorId());
            ps.executeUpdate();
        }
    }

    public ArrayList<Framework> getAllFrameworks() throws SQLException {
        ArrayList<Framework> list = new ArrayList<>();
        try (ResultSet rs = connection.createStatement().executeQuery("SELECT * FROM framework")) {
            while (rs.next()) {
                list.add(new Framework(
                        rs.getInt("id"),
                        rs.getString("product_name"),
                        rs.getString("developer"),
                        rs.getDate("launch_date").toLocalDate(),
                        rs.getString("licence"),
                        rs.getDouble("size_mb"),
                        rs.getString("description"),
                        rs.getString("support_language"),
                        rs.getString("current_version"),
                        rs.getInt("proveedor_id")
                ));
            }
        }
        return list;
    }

    public ArrayList<Framework> findFrameworkByName(String name) throws SQLException {
        ArrayList<Framework> list = new ArrayList<>();
        String sql = "SELECT * FROM framework WHERE product_name LIKE ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, "%" + name + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Framework(
                            rs.getInt("id"),
                            rs.getString("product_name"),
                            rs.getString("developer"),
                            rs.getDate("launch_date").toLocalDate(),
                            rs.getString("licence"),
                            rs.getDouble("size_mb"),
                            rs.getString("description"),
                            rs.getString("support_language"),
                            rs.getString("current_version"),
                            rs.getInt("proveedor_id")
                    ));
                }
            }
        }
        return list;
    }

    public Framework getFrameworkById(int id) throws SQLException {
        String sql = "SELECT * FROM framework WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Framework(
                            rs.getInt("id"),
                            rs.getString("product_name"),
                            rs.getString("developer"),
                            rs.getDate("launch_date").toLocalDate(),
                            rs.getString("licence"),
                            rs.getDouble("size_mb"),
                            rs.getString("description"),
                            rs.getString("support_language"),
                            rs.getString("current_version"),
                            rs.getInt("proveedor_id")
                    );
                }
            }
        }
        return null;
    }

    public void updateFramework(Framework f) throws SQLException {
        String sql = "UPDATE framework SET product_name=?, developer=?, launch_date=?, licence=?, size_mb=?, " +
                "description=?, support_language=?, current_version=?, proveedor_id=? WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, f.getProductName());
            ps.setString(2, f.getDeveloper());
            ps.setDate(3, Date.valueOf(f.getLaunchDate()));
            ps.setString(4, f.getLicence());
            ps.setDouble(5, f.getSizeMB());
            ps.setString(6, f.getDescription());
            ps.setString(7, f.getSupportLanguage());
            ps.setString(8, f.getCurrentVersion());
            ps.setInt(9, f.getProveedorId());
            ps.setInt(10, f.getId());
            ps.executeUpdate();
        }
    }

    public void deleteFramework(int frameworkId) throws SQLException {
        connection.setAutoCommit(false);
        try {
            try (PreparedStatement ps1 = connection.prepareStatement(
                    "DELETE FROM cliente_producto WHERE tipo_producto='FRAMEWORK' AND producto_id=?")) {
                ps1.setInt(1, frameworkId);
                ps1.executeUpdate();
            }
            try (PreparedStatement ps2 = connection.prepareStatement(
                    "DELETE FROM framework WHERE id=?")) {
                ps2.setInt(1, frameworkId);
                ps2.executeUpdate();
            }
            connection.commit();
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }
    }

    public void addDevopsTool(DevOpsTool d) throws SQLException {
        String sql = "INSERT INTO devops_tool (product_name, developer, launch_date, licence, size_mb, " +
                "description, categoria, cloud_based, proveedor_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, d.getProductName());
            ps.setString(2, d.getDeveloper());
            ps.setDate(3, Date.valueOf(d.getLaunchDate()));
            ps.setString(4, d.getLicence());
            ps.setDouble(5, d.getSizeMB());
            ps.setString(6, d.getDescription());
            ps.setString(7, d.getCategoria());
            ps.setBoolean(8, d.isCloudBased());
            ps.setInt(9, d.getProveedorId());
            ps.executeUpdate();
        }
    }

    public ArrayList<DevOpsTool> getAllDevopsTools() throws SQLException {
        ArrayList<DevOpsTool> list = new ArrayList<>();
        try (ResultSet rs = connection.createStatement().executeQuery("SELECT * FROM devops_tool")) {
            while (rs.next()) {
                list.add(new DevOpsTool(
                        rs.getInt("id"),
                        rs.getString("product_name"),
                        rs.getString("developer"),
                        rs.getDate("launch_date").toLocalDate(),
                        rs.getString("licence"),
                        rs.getDouble("size_mb"),
                        rs.getString("description"),
                        rs.getString("categoria"),
                        rs.getBoolean("cloud_based"),
                        rs.getInt("proveedor_id")
                ));
            }
        }
        return list;
    }

    public ArrayList<DevOpsTool> findDevopsToolByName(String name) throws SQLException {
        ArrayList<DevOpsTool> list = new ArrayList<>();
        String sql = "SELECT * FROM devops_tool WHERE product_name LIKE ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, "%" + name + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new DevOpsTool(
                            rs.getInt("id"),
                            rs.getString("product_name"),
                            rs.getString("developer"),
                            rs.getDate("launch_date").toLocalDate(),
                            rs.getString("licence"),
                            rs.getDouble("size_mb"),
                            rs.getString("description"),
                            rs.getString("categoria"),
                            rs.getBoolean("cloud_based"),
                            rs.getInt("proveedor_id")
                    ));
                }
            }
        }
        return list;
    }

    public DevOpsTool getDevopsToolById(int id) throws SQLException {
        String sql = "SELECT * FROM devops_tool WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new DevOpsTool(
                            rs.getInt("id"),
                            rs.getString("product_name"),
                            rs.getString("developer"),
                            rs.getDate("launch_date").toLocalDate(),
                            rs.getString("licence"),
                            rs.getDouble("size_mb"),
                            rs.getString("description"),
                            rs.getString("categoria"),
                            rs.getBoolean("cloud_based"),
                            rs.getInt("proveedor_id")
                    );
                }
            }
        }
        return null;
    }

    public void updateDevopsTool(DevOpsTool d) throws SQLException {
        String sql = "UPDATE devops_tool SET product_name=?, developer=?, launch_date=?, licence=?, size_mb=?, " +
                "description=?, categoria=?, cloud_based=?, proveedor_id=? WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, d.getProductName());
            ps.setString(2, d.getDeveloper());
            ps.setDate(3, Date.valueOf(d.getLaunchDate()));
            ps.setString(4, d.getLicence());
            ps.setDouble(5, d.getSizeMB());
            ps.setString(6, d.getDescription());
            ps.setString(7, d.getCategoria());
            ps.setBoolean(8, d.isCloudBased());
            ps.setInt(9, d.getProveedorId());
            ps.setInt(10, d.getId());
            ps.executeUpdate();
        }
    }

    public void deleteDevopsTool(int devopsId) throws SQLException {
        connection.setAutoCommit(false);
        try {
            try (PreparedStatement ps1 = connection.prepareStatement(
                    "DELETE FROM cliente_producto WHERE tipo_producto='DEVOPS' AND producto_id=?")) {
                ps1.setInt(1, devopsId);
                ps1.executeUpdate();
            }
            try (PreparedStatement ps2 = connection.prepareStatement(
                    "DELETE FROM devops_tool WHERE id=?")) {
                ps2.setInt(1, devopsId);
                ps2.executeUpdate();
            }
            connection.commit();
        } catch (SQLException e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }
    }

    public void createDatabase(String dbName) throws SQLException {
        if (connection == null || connection.isClosed()) {
            throw new SQLException("No connection available to create database");
        }

        Statement stmt = null;
        try {
            stmt = connection.createStatement();

            stmt.executeUpdate(
                    "CREATE DATABASE IF NOT EXISTS `" + dbName + "` " +
                            "CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci"
            );

            stmt.executeUpdate("USE `" + dbName + "`");

            stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS proveedor (" +
                            "id INT AUTO_INCREMENT PRIMARY KEY," +
                            "nombre VARCHAR(100) NOT NULL," +
                            "pais VARCHAR(50)," +
                            "email VARCHAR(100)," +
                            "telefono VARCHAR(30)," +
                            "fecha_registro DATE" +
                            ")"
            );

            stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS cliente (" +
                            "id INT AUTO_INCREMENT PRIMARY KEY," +
                            "nombre VARCHAR(100) NOT NULL," +
                            "email VARCHAR(100)," +
                            "tipo ENUM('EMPRESA','INDIVIDUAL')," +
                            "fecha_alta DATE," +
                            "activo BOOLEAN" +
                            ")"
            );

            stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS ide (" +
                            "id INT AUTO_INCREMENT PRIMARY KEY," +
                            "product_name VARCHAR(100)," +
                            "developer VARCHAR(100)," +
                            "launch_date DATE," +
                            "licence VARCHAR(50)," +
                            "size_mb DECIMAL(8,2)," +
                            "description VARCHAR(500)," +
                            "supported_language ENUM('JAVA','PYTHON','C++','MULTI')," +
                            "support_plugins BOOLEAN," +
                            "proveedor_id INT," +
                            "FOREIGN KEY (proveedor_id) REFERENCES proveedor(id)" +
                            ")"
            );

            stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS framework (" +
                            "id INT AUTO_INCREMENT PRIMARY KEY," +
                            "product_name VARCHAR(100)," +
                            "developer VARCHAR(100)," +
                            "launch_date DATE," +
                            "licence VARCHAR(50)," +
                            "size_mb DECIMAL(8,2)," +
                            "description VARCHAR(500)," +
                            "support_language ENUM('JAVA','PYTHON','PHP','MULTI')," +
                            "current_version VARCHAR(20)," +
                            "proveedor_id INT," +
                            "FOREIGN KEY (proveedor_id) REFERENCES proveedor(id)" +
                            ")"
            );

            stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS devops_tool (" +
                            "id INT AUTO_INCREMENT PRIMARY KEY," +
                            "product_name VARCHAR(100)," +
                            "developer VARCHAR(100)," +
                            "launch_date DATE," +
                            "licence VARCHAR(50)," +
                            "size_mb DECIMAL(8,2)," +
                            "description VARCHAR(500)," +
                            "categoria ENUM('CI/CD','MONITORING','AUTOMATION')," +
                            "cloud_based BOOLEAN," +
                            "proveedor_id INT," +
                            "FOREIGN KEY (proveedor_id) REFERENCES proveedor(id)" +
                            ")"
            );

            stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS cliente_producto (" +
                            "id INT AUTO_INCREMENT PRIMARY KEY," +
                            "cliente_id INT NOT NULL," +
                            "tipo_producto ENUM('IDE','FRAMEWORK','DEVOPS') NOT NULL," +
                            "producto_id INT NOT NULL," +
                            "fecha_compra DATE," +
                            "precio DECIMAL(8,2)," +
                            "FOREIGN KEY (cliente_id) REFERENCES cliente(id)" +
                            ")"
            );

        } finally {
            if (stmt != null) {
                stmt.close();
            }
        }
    }

    public void deleteDatabase(String dbName) throws SQLException {
        if (connection == null || connection.isClosed()) {
            throw new SQLException("No connection available to delete database");
        }

        String sql = "DROP DATABASE IF EXISTS `" + dbName + "`";

        try (Statement stmt = connection.createStatement()) {
            stmt.executeUpdate(sql);
        }
    }


}


