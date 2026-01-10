package src.gui;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DevOpsToolsModel implements Model {

    private Connection connection;

    public DevOpsToolsModel(Connection connection) {
        this.connection = connection;
    }

    public List<Object[]> getAllDevOpsTools() {
        List<Object[]> data = new ArrayList<>();

        String sql = "SELECT sp.id, sp.product_name, sp.developer," +
                "d.categoria, d.cloud_based " +
                "FROM software_product sp " +
                "JOIN devops_tool d ON sp.id = d.product_id";

        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                data.add(new Object[]{
                        rs.getInt("id"),
                        rs.getString("product_name"),
                        rs.getString("developer"),
                        rs.getString("categoria"),
                        rs.getBoolean("cloud_based")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return data;
    }

    public void insertDevOps(String name, String developer, LocalDate date,
                             String licence, double size, String desc,
                             String category, boolean cloud) {

        try {
            String productSql = "INSERT INTO software_product" +
                    "(product_name, developer, launch_date, licence, size_mb, description)" +
                    "VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = connection.prepareStatement(
                    productSql, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, name);
            ps.setString(2, developer);
            ps.setDate(3, Date.valueOf(date));
            ps.setString(4, licence);
            ps.setDouble(5, size);
            ps.setString(6, desc);
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            keys.next();
            int id = keys.getInt(1);

            PreparedStatement ps2 = connection.prepareStatement(
                    "INSERT INTO devops_tool VALUES (?, ?, ?)");
            ps2.setInt(1, id);
            ps2.setString(2, category);
            ps2.setBoolean(3, cloud);
            ps2.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteDevOps(int id) {
        try {
            PreparedStatement ps =
                    connection.prepareStatement(
                            "DELETE FROM software_product WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

