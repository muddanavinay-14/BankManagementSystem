package main;

import dao.CustomerDAO;
import dao.AccountDAO;
import dao.TransactionDAO;
import exception.InsufficientBalanceException;
import model.Customer;
import service.BankService;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static CustomerDAO customerDAO = new CustomerDAO();
    static AccountDAO accountDAO = new AccountDAO();
    static TransactionDAO transactionDAO = new TransactionDAO();
    static BankService bankService = new BankService();

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Customer & Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Check Balance");
            System.out.println("6. Transaction History");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            try {

                switch (choice) {

                    case 1:
                        createAccount();
                        break;

                    case 2:
                        deposit();
                        break;

                    case 3:
                        withdraw();
                        break;

                    case 4:
                        transfer();
                        break;

                    case 5:
                        checkBalance();
                        break;

                    case 6:
                        history();
                        break;

                    case 7:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());

            }

        } while (choice != 7);

        sc.close();
    }

    static void createAccount() throws Exception {

        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Phone: ");
        String phone = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Address: ");
        String address = sc.nextLine();

        Customer customer = new Customer(0, name, phone, email, address);

        int customerId = customerDAO.addCustomer(customer);

        System.out.print("Account Type (SAVINGS/CURRENT): ");
        String accountType = sc.nextLine();

        System.out.print("Initial Deposit: ");
        double deposit = sc.nextDouble();

        long accountNo = accountDAO.createAccount(customerId, accountType, deposit);

        System.out.println("\nCustomer Created Successfully!");
        System.out.println("Account Number : " + accountNo);
    }

    static void deposit() throws Exception {

        System.out.print("Account Number: ");
        long accountNo = sc.nextLong();

        System.out.print("Amount: ");
        double amount = sc.nextDouble();

        bankService.deposit(accountNo, amount);
    }

    static void withdraw() throws Exception {

        System.out.print("Account Number: ");
        long accountNo = sc.nextLong();

        System.out.print("Amount: ");
        double amount = sc.nextDouble();

        try {

            bankService.withdraw(accountNo, amount);

        } catch (InsufficientBalanceException e) {

            System.out.println(e.getMessage());

        }
    }

    static void transfer() throws Exception {

        System.out.print("From Account Number: ");
        long fromAccount = sc.nextLong();

        System.out.print("To Account Number: ");
        long toAccount = sc.nextLong();

        System.out.print("Amount: ");
        double amount = sc.nextDouble();

        try {

            bankService.transfer(fromAccount, toAccount, amount);

        } catch (InsufficientBalanceException e) {

            System.out.println(e.getMessage());

        }
    }

    static void checkBalance() throws Exception {

        System.out.print("Account Number: ");
        long accountNo = sc.nextLong();

        double balance = bankService.checkBalance(accountNo);

        System.out.println("Current Balance : " + balance);
    }

    static void history() throws Exception {

        System.out.print("Account Number: ");
        long accountNo = sc.nextLong();

        transactionDAO.printHistory(accountNo);
    }
}
