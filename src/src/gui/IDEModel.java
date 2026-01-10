package src.gui;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class IDEModel implements Model {

    private Connection connection;

    public IDEModel(Connection connection) {
        this.connection = connection;
    }

    public List<Object[]> getAllIDEs() {
        List<Object[]> data = new ArrayList<>();

        String sql = "SELECT sp.id, sp.product_name, sp.developer," +
                "i.supported_language, i.support_plugins " +
                "FROM software_product sp " +
                "JOIN ide i ON sp.id = i.product_id";

        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                data.add(new Object[]{
                        rs.getInt("id"),
                        rs.getString("product_name"),
                        rs.getString("developer"),
                        rs.getString("supported_language"),
                        rs.getBoolean("support_plugins")
                });
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return data;
    }

    public void insertIDE(
            String name,
            String developer,
            LocalDate date,
            String licence,
            double size,
            String description,
            String language,
            boolean plugins) {

        try {

            String productSql = "INSERT INTO software_product" +
                    "(product_name, developer, launch_date, licence, size_mb, description)" +
                    "VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps =
                    connection.prepareStatement(productSql,
                            Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, name);
            ps.setString(2, developer);
            ps.setDate(3, Date.valueOf(date));
            ps.setString(4, licence);
            ps.setDouble(5, size);
            ps.setString(6, description);
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            keys.next();
            int productId = keys.getInt(1);

            String ideSql = "INSERT INTO ide (product_id, supported_language, support_plugins) " +
                    "VALUES (?, ?, ?)";

            PreparedStatement ps2 =
                    connection.prepareStatement(ideSql);
            ps2.setInt(1, productId);
            ps2.setString(2, language);
            ps2.setBoolean(3, plugins);
            ps2.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteIDE(int id) {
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
