package dao;

import model.Account;
import util.DBConnection;
import java.sql.*;

public class AccountDAO {

    public long createAccount(int customerId, String accountType, double initialDeposit) throws SQLException {
        String sql = "INSERT INTO account (customer_id, account_type, balance, status) VALUES (?, ?, ?, 'ACTIVE')";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, customerId);
            ps.setString(2, accountType);
            ps.setDouble(3, initialDeposit);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) return rs.getLong(1);
        }
        return -1;
    }

    public Account getAccount(long accountNo) throws SQLException {
        String sql = "SELECT * FROM account WHERE account_no = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, accountNo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Account(rs.getLong("account_no"), rs.getInt("customer_id"),
                        rs.getString("account_type"), rs.getDouble("balance"), rs.getString("status"));
            }
        }
        return null;
    }

    public void updateBalance(long accountNo, double newBalance, Connection con) throws SQLException {
        String sql = "UPDATE account SET balance = ? WHERE account_no = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, newBalance);
            ps.setLong(2, accountNo);
            ps.executeUpdate();
        }
    }
}