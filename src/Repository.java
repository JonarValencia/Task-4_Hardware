import java.sql.*;
import java.util.ArrayList;

class Repository {
    private static final String URL = "jdbc:sqlite:hardware.db";

    public Repository() {
        initializeDatabase();
    }

    private void initializeDatabase() {
        String sql = "CREATE TABLE IF NOT EXISTS hardware_tables (" +
                     "ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                     "Brand TEXT, " +
                     "Spec INTEGER, " +
                     "Type TEXT)";
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) { System.out.println(e.getMessage()); }
    }
    
    public void clearTable() {
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("DELETE FROM hardware_tables");
            stmt.executeUpdate("DELETE FROM sqlite_sequence WHERE name='hardware_tables'");
        } catch (SQLException e) { System.out.println(e.getMessage()); }
    }

    public void insertHardware(String brand, int spec, String type) {
        String sql = "INSERT INTO hardware_tables(Brand, Spec, Type) VALUES(?,?,?)";
        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, brand);
            pstmt.setInt(2, spec);
            pstmt.setString(3, type);
            pstmt.executeUpdate();
        } catch (SQLException e) { System.out.println(e.getMessage()); }
    }

    public ArrayList<Hardware> getAllHardware() {
        ArrayList<Hardware> list = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM hardware_tables")) {
            while (rs.next()) {
                if (rs.getString("Type").equalsIgnoreCase("Laptop")) {
                    list.add(new Laptop(rs.getString("Brand"), rs.getInt("Spec")));
                } else {
                    list.add(new Phone(rs.getString("Brand"), rs.getInt("Spec")));
                }
            }
        } catch (SQLException e) { System.out.println(e.getMessage()); }
        return list;
    }
}