package net.soufiane.model;

public class BankDirector {

    public static BankAccount.AccountBuilder accountBuilder() {
        return new BankAccount.AccountBuilder();
    }
}
