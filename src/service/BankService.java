package service;

import dao.AccountDAO;
import dao.TransactionDAO;
import exception.InsufficientBalanceException;
import model.Account;

import java.sql.Connection;
import java.sql.SQLException;

public class BankService {
    private AccountDAO accountDAO = new AccountDAO();
    private TransactionDAO transactionDAO = new TransactionDAO();

    public void deposit(long accountNo, double amount) throws SQLException {
        Connection con = null;
        try {
            con = util.DBConnection.getConnection();
            con.setAutoCommit(false);

            Account acc = accountDAO.getAccount(accountNo);
            double newBalance = acc.getBalance() + amount;

            accountDAO.updateBalance(accountNo, newBalance, con);
            transactionDAO.logTransaction(accountNo, "DEPOSIT", amount, "Cash Deposit", con);

            con.commit();
            System.out.println("Deposit successful. New balance: " + newBalance);
        } catch (Exception e) {
            if (con != null) con.rollback();
            throw e;
        } finally {
            if (con != null) con.setAutoCommit(true);
        }
    }

    public void withdraw(long accountNo, double amount) throws SQLException, InsufficientBalanceException {
        Connection con = null;
        try {
            con = util.DBConnection.getConnection();
            con.setAutoCommit(false);

            Account acc = accountDAO.getAccount(accountNo);
            if (acc.getBalance() < amount) {
                throw new InsufficientBalanceException("Insufficient balance for withdrawal.");
            }

            double newBalance = acc.getBalance() - amount;
            accountDAO.updateBalance(accountNo, newBalance, con);
            transactionDAO.logTransaction(accountNo, "WITHDRAW", amount, "Cash Withdrawal", con);

            con.commit();
            System.out.println("Withdrawal successful. New balance: " + newBalance);
        } catch (Exception e) {
            if (con != null) con.rollback();
            throw e;
        } finally {
            if (con != null) con.setAutoCommit(true);
        }
    }

    public void transfer(long fromAccount, long toAccount, double amount) throws SQLException, InsufficientBalanceException {
        Connection con = null;
        try {
            con = util.DBConnection.getConnection();
            con.setAutoCommit(false);

            Account from = accountDAO.getAccount(fromAccount);
            Account to = accountDAO.getAccount(toAccount);

            if (from.getBalance() < amount) {
                throw new InsufficientBalanceException("Insufficient balance for transfer.");
            }

            accountDAO.updateBalance(fromAccount, from.getBalance() - amount, con);
            accountDAO.updateBalance(toAccount, to.getBalance() + amount, con);

            transactionDAO.logTransaction(fromAccount, "TRANSFER_OUT", amount, "To A/C " + toAccount, con);
            transactionDAO.logTransaction(toAccount, "TRANSFER_IN", amount, "From A/C " + fromAccount, con);

            con.commit();
            System.out.println("Transfer successful.");
        } catch (Exception e) {
            if (con != null) con.rollback();
            throw e;
        } finally {
            if (con != null) con.setAutoCommit(true);
        }
    }

    public double checkBalance(long accountNo) throws SQLException {
        return accountDAO.getAccount(accountNo).getBalance();
    }
}