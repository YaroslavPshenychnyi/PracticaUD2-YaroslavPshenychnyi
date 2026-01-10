package src.gui;

import src.gui.forms.FrameworkForm;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FrameworkModel extends Model<FrameworkModel> {

    private Connection connection;

    public FrameworkModel(Connection connection) {
        this.connection = connection;
    }

    public List<Object[]> getAllFrameworks() {
        List<Object[]> data = new ArrayList<>();

        String sql = "SELECT sp.id, sp.product_name, sp.developer," +
                "f.support_language, f.current_version " +
                "FROM software_product sp " +
                "JOIN framework f ON sp.id = f.product_id";

        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                data.add(new Object[]{
                        rs.getInt("id"),
                        rs.getString("product_name"),
                        rs.getString("developer"),
                        rs.getString("support_language"),
                        rs.getString("current_version")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return data;
    }

    public void insertFramework(String name, String developer, LocalDate date,
                                String licence, double size, String desc,
                                String language, String version) {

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
                    "INSERT INTO framework VALUES (?, ?, ?)");
            ps2.setInt(1, id);
            ps2.setString(2, language);
            ps2.setString(3, version);
            ps2.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteFramework(int id) {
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

