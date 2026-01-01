package app;

import model.*;
import service.*;
import java.util.Scanner;

public class BankingSystemApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankingService service = new BankingServiceImpl();

        while (true) {
            System.out.println("\nBanking System");
            System.out.println("1. Add Customer");
            System.out.println("2. Add Account");
            System.out.println("3. Add Beneficiary");
            System.out.println("4. Add Transaction");
            System.out.println("5. Find Customer");
            System.out.println("6. List Accounts of Customer");
            System.out.println("7. List Transactions of Account");
            System.out.println("8. List Beneficiaries of Customer");
            System.out.println("9. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Customer ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Address: ");
                    String addr = sc.nextLine();
                    System.out.print("Contact: ");
                    String contact = sc.nextLine();
                    service.addCustomer(new Customer(id, name, addr, contact));
                }
                case 2 -> {
                    System.out.print("Account ID: ");
                    int aid = sc.nextInt();
                    System.out.print("Customer ID: ");
                    int cid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Type: ");
                    String type = sc.nextLine();
                    System.out.print("Balance: ");
                    double bal = sc.nextDouble();
                    service.addAccount(new Account(aid, cid, type, bal));
                }
                case 3 -> {
                    System.out.print("Beneficiary ID: ");
                    int bid = sc.nextInt();
                    System.out.print("Customer ID: ");
                    int cid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Account No: ");
                    String acc = sc.nextLine();
                    System.out.print("Bank: ");
                    String bank = sc.nextLine();
                    service.addBeneficiary(new Beneficiary(bid, cid, name, acc, bank));
                }
                case 4 -> {
                    System.out.print("Account ID: ");
                    int aid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Type (Deposit/Withdraw): ");
                    String type = sc.nextLine();
                    System.out.print("Amount: ");
                    double amt = sc.nextDouble();
                    service.addTransaction(new Transaction(aid, type, amt));
                }
                case 5 -> {
                    System.out.print("Customer ID: ");
                    int id = sc.nextInt();
                    System.out.println(service.findCustomerById(id));
                }
                case 6 -> {
                    System.out.print("Customer ID: ");
                    int id = sc.nextInt();
                    service.getAccountsByCustomerId(id).forEach(System.out::println);
                }
                case 7 -> {
                    System.out.print("Account ID: ");
                    int id = sc.nextInt();
                    service.getTransactionsByAccountId(id).forEach(System.out::println);
                }
                case 8 -> {
                    System.out.print("Customer ID: ");
                    int id = sc.nextInt();
                    service.getBeneficiariesByCustomerId(id).forEach(System.out::println);
                }
                case 9 -> {
                    System.out.println("Thank you!");
                    System.exit(0);
                }
            }
        }
    }
}