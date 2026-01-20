package net.soufiane;

import net.soufiane.model.AccountStatus;
import net.soufiane.model.AccountType;
import net.soufiane.model.BankAccount;
import net.soufiane.model.Customer;

public class Main4 {
    public static void main(String[] args) {

        //prototype pattern
        BankAccount bankAccount1 = new BankAccount();
        bankAccount1.setAccountId(1L);
        bankAccount1.setBalance(5000);
        bankAccount1.setCurrency("USD");
        bankAccount1.setType(AccountType.SAVING_ACCOUNT);
        bankAccount1.setStatus(AccountStatus.CREATED);
        Customer customer = new Customer();
        customer.setCustomerId(1L);
        customer.setName("Soufiane");
        customer.setEmail("soufiane@gmail.com");
        bankAccount1.setCustomer(customer);


        System.out.println("account1 : " + bankAccount1 + " memory address: " + bankAccount1.hashCode());


        //without cloning
        BankAccount bankAccount2 = new BankAccount();
        bankAccount2.setAccountId(bankAccount1.getAccountId());
        bankAccount2.setBalance(bankAccount1.getBalance());
        bankAccount2.setCurrency(bankAccount1.getCurrency());
        bankAccount2.setType(bankAccount1.getType());
        bankAccount2.setStatus(bankAccount1.getStatus());
        bankAccount2.setCustomer(bankAccount1.getCustomer());
        System.out.println("account2 : " + bankAccount2+ " memory address: " + bankAccount2.hashCode());
        //cloning

        BankAccount bankAccount3 = null;
        try {
            bankAccount3 = bankAccount1.clone();
            System.out.println("account3 : " + bankAccount3 + " memory address: " + bankAccount3.hashCode());
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }

        //modification
        System.out.println("===After Modification===");
        bankAccount1.getCustomer().setName("Diego");
        bankAccount1.getCustomer().setEmail("diego@gmail.com");

        System.out.println("account1 : " + bankAccount1+ " memory address: " + bankAccount1.hashCode());
        System.out.println("account3 : " + bankAccount3 + " memory address: " + bankAccount3.hashCode());



    }
}
