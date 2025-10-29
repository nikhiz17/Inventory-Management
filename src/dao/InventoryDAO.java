package dao;
import java.sql.*;
import java.util.*;
import model.Inventory;
import util.DBConnection;

public class InventoryDAO {

    // Add Item
    public boolean addInventory(Inventory item) {
        String sql = "INSERT INTO inventory(product_name, sku, category, quantity, supplier, price, location) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, item.getProductName());
            stmt.setString(2, item.getSku());
            stmt.setString(3, item.getCategory());
            stmt.setInt(4, item.getQuantity());
            stmt.setString(5, item.getSupplier());
            stmt.setDouble(6, item.getPrice());
            stmt.setString(7, item.getLocation());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Update Item
    public boolean updateInventory(Inventory item) {
        String sql = "UPDATE inventory SET product_name=?, category=?, quantity=?, supplier=?, price=?, location=? WHERE sku=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, item.getProductName());
            stmt.setString(2, item.getCategory());
            stmt.setInt(3, item.getQuantity());
            stmt.setString(4, item.getSupplier());
            stmt.setDouble(5, item.getPrice());
            stmt.setString(6, item.getLocation());
            stmt.setString(7, item.getSku());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete Item
    public boolean deleteInventory(String sku) {
        String sql = "DELETE FROM inventory WHERE sku=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, sku);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // View All
    public List<Inventory> getAllInventory() {
        List<Inventory> list = new ArrayList<>();
        String sql = "SELECT * FROM inventory";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Inventory item = new Inventory(
                        rs.getString("product_name"),
                        rs.getString("sku"),
                        rs.getString("category"),
                        rs.getInt("quantity"),
                        rs.getString("supplier"),
                        rs.getDouble("price"),
                        rs.getString("location")
                );
                item.setId(rs.getInt("id"));
                list.add(item);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
