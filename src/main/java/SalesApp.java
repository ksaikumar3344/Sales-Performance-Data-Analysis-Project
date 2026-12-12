import java.sql.*;
import java.nio.file.*;
import java.io.*;
import java.math.BigDecimal;
import java.util.Scanner;

public class SalesApp {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        System.out.print("MySQL username: ");
        String user = input.nextLine();
        Console console = System.console();
        String password;
        if (console != null) password = new String(console.readPassword("MySQL password: "));
        else { System.out.print("MySQL password (visible): "); password = input.nextLine(); }
        try (Connection db = DriverManager.getConnection("jdbc:mysql://localhost:3306/sales_analysis", user, password)) {
            importSales(db);
            report(db, "Total revenue", "SELECT SUM(quantity * unit_price) AS revenue FROM sales");
            report(db, "Total units", "SELECT SUM(quantity) AS units FROM sales");
            report(db, "Top products by units", "SELECT product, SUM(quantity) AS units FROM sales GROUP BY product ORDER BY units DESC, product LIMIT 5");
            report(db, "Regional revenue", "SELECT region, SUM(quantity * unit_price) AS revenue FROM sales GROUP BY region ORDER BY revenue DESC");
            report(db, "Category revenue", "SELECT category, SUM(quantity * unit_price) AS revenue FROM sales GROUP BY category ORDER BY revenue DESC");
            report(db, "Monthly revenue", "SELECT DATE_FORMAT(sale_date, '%Y-%m') AS month, SUM(quantity * unit_price) AS revenue FROM sales GROUP BY month ORDER BY month");
        }
    }
    static void importSales(Connection db) throws Exception {
        String sql = "INSERT INTO sales VALUES (?, ?, ?, ?, ?, ?, ?) ON DUPLICATE KEY UPDATE sale_id = sale_id";
        db.setAutoCommit(false);
        try (BufferedReader reader = Files.newBufferedReader(Paths.get("data/sales.csv"));
             PreparedStatement stmt = db.prepareStatement(sql)) {
            reader.readLine();
            String line;
            while ((line = reader.readLine()) != null) {
                String[] a = line.split(",", -1);
                if (a.length != 7) throw new IOException("Invalid CSV row: " + line);
                stmt.setInt(1, Integer.parseInt(a[0]));
                stmt.setDate(2, Date.valueOf(a[1]));
                stmt.setString(3, a[2]);
                stmt.setString(4, a[3]);
                stmt.setString(5, a[4]);
                stmt.setInt(6, Integer.parseInt(a[5]));
                stmt.setBigDecimal(7, new BigDecimal(a[6]));
                stmt.addBatch();
            }
            stmt.executeBatch();
            db.commit();
        } catch (Exception e) { db.rollback(); throw e; }
        finally { db.setAutoCommit(true); }
    }
    static void report(Connection db, String title, String sql) throws SQLException {
        System.out.println("\n--- " + title + " ---");
        try (Statement stmt = db.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            int columns = rs.getMetaData().getColumnCount();
            while (rs.next()) {
                for (int i = 1; i <= columns; i++) {
                    if (i > 1) System.out.print(" | ");
                    System.out.print(rs.getString(i));
                }
                System.out.println();
            }
        }
    }
}
