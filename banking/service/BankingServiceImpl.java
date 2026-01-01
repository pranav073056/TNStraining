package service;

import model.*;
import java.util.*;

public class BankingServiceImpl implements BankingService {

    private Map<Integer, Customer> customers = new HashMap<>();
    private Map<Integer, Account> accounts = new HashMap<>();
    private List<Transaction> transactions = new ArrayList<>();
    private List<Beneficiary> beneficiaries = new ArrayList<>();

    public void addCustomer(Customer customer) {
        customers.put(customer.getCustomerID(), customer);
    }

    public void addAccount(Account account) {
        accounts.put(account.getAccountID(), account);
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
        Account acc = accounts.get(transaction.getAccountID());

        if (transaction.getType().equalsIgnoreCase("Deposit")) {
            acc.setBalance(acc.getBalance() + transaction.getAmount());
        } else {
            acc.setBalance(acc.getBalance() - transaction.getAmount());
        }
    }

    public void addBeneficiary(Beneficiary beneficiary) {
        beneficiaries.add(beneficiary);
    }

    public Customer findCustomerById(int id) {
        return customers.get(id);
    }

    public List<Account> getAccountsByCustomerId(int customerId) {
        List<Account> list = new ArrayList<>();
        for (Account a : accounts.values())
            if (a.getCustomerID() == customerId)
                list.add(a);
        return list;
    }

    public List<Transaction> getTransactionsByAccountId(int accountId) {
        List<Transaction> list = new ArrayList<>();
        for (Transaction t : transactions)
            if (t.getAccountID() == accountId)
                list.add(t);
        return list;
    }

    public List<Beneficiary> getBeneficiariesByCustomerId(int customerId) {
        List<Beneficiary> list = new ArrayList<>();
        for (Beneficiary b : beneficiaries)
            if (b.getCustomerID() == customerId)
                list.add(b);
        return list;
    }
}