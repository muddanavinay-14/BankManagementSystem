package model;

import java.sql.Timestamp;

public class Transaction {
    private int transactionId;
    private long accountNo;
    private String transactionType, remarks;
    private double amount;
    private Timestamp transactionDate;

    public Transaction(long accountNo, String transactionType, double amount, String remarks) {
        this.accountNo = accountNo;
        this.transactionType = transactionType;
        this.amount = amount;
        this.remarks = remarks;
    }

    public long getAccountNo() { return accountNo; }
    public String getTransactionType() { return transactionType; }
    public double getAmount() { return amount; }
    public String getRemarks() { return remarks; }
}