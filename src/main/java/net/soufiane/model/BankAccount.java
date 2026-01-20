package net.soufiane.model;

import java.beans.Customizer;

public class BankAccount implements Cloneable {

    private Long accountId;
    private double balance;
    private String currency;
    private AccountType type;
    private AccountStatus status;

    private Customer customer;

    // Getters and setters


    public Long getAccountId() {
        return accountId;
    }

    public double getBalance() {
        return balance;
    }

    public String getCurrency() {
        return currency;
    }

    public AccountType getType() {
        return type;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public Customer getCustomer() {return customer;}

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public void setType(AccountType type) {
        this.type = type;
    }

    public void setStatus(AccountStatus status) {
        this.status = status;
    }

    public void setCustomer(Customer customer) {this.customer = customer;}

    public BankAccount() {
    }

    public BankAccount(Long accountId, double balance, String currency, AccountType type, AccountStatus status) {
        this.accountId = accountId;
        this.balance = balance;
        this.currency = currency;
        this.type = type;
        this.status = status;
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "accountId=" + accountId +
                ", balance=" + balance +
                ", currency='" + currency + '\'' +
                ", type=" + type +
                ", status=" + status +
                ", customer=" + customer +
                '}';
    }

    // Builder pattern
    public static AccountBuilder builder() {
        return new AccountBuilder();
    }

    public static class AccountBuilder {
        private BankAccount bankAccount = new BankAccount();

        public AccountBuilder accountId(Long id) {
            bankAccount.setAccountId(id);
            return this;
        }
        public AccountBuilder balance(double balance) {
            bankAccount.setBalance(balance);
            return this;
        }
        public AccountBuilder currency(String currency) {
            bankAccount.setCurrency(currency);
            return this;
        }
        public AccountBuilder type(AccountType type) {
            bankAccount.setType(type);
            return this;
        }
        public AccountBuilder status(AccountStatus status) {
            bankAccount.setStatus(status);
            return this;
        }
        public BankAccount build() {
            return this.bankAccount;
        }

    }

    @Override
    public BankAccount clone() throws CloneNotSupportedException {
        BankAccount clone = (BankAccount) super.clone();
        clone.setCustomer(this.getCustomer().clone());
        return clone;

    }
}
