package dao;

import java.sql.*;

public class TransactionDAO {

    public void logTransaction(long accountNo, String type, double amount, String remarks, Connection con) throws SQLException {
        String sql = "INSERT INTO transactions (account_no, transaction_type, amount, remarks) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, accountNo);
            ps.setString(2, type);
            ps.setDouble(3, amount);
            ps.setString(4, remarks);
            ps.executeUpdate();
        }
    }

    public void printHistory(long accountNo) throws SQLException {
        String sql = "SELECT * FROM transactions WHERE account_no = ? ORDER BY transaction_date DESC";
        try (Connection con = util.DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, accountNo);
            ResultSet rs = ps.executeQuery();
            System.out.println("\n--- Transaction History ---");
            while (rs.next()) {
                System.out.printf("%d | %s | %.2f | %s | %s%n",
                        rs.getInt("transaction_id"), rs.getString("transaction_type"),
                        rs.getDouble("amount"), rs.getTimestamp("transaction_date"),
                        rs.getString("remarks"));
            }
        }
    }
}