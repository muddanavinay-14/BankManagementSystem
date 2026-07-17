package model;

public class Account {
    private long accountNo;
    private int customerId;
    private String accountType, status;
    private double balance;

    public Account(long accountNo, int customerId, String accountType, double balance, String status) {
        this.accountNo = accountNo;
        this.customerId = customerId;
        this.accountType = accountType;
        this.balance = balance;
        this.status = status;
    }

    public long getAccountNo() { return accountNo; }
    public int getCustomerId() { return customerId; }
    public String getAccountType() { return accountType; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    public String getStatus() { return status; }
}