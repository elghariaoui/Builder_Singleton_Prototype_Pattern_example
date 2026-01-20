package net.soufiane;

import net.soufiane.model.AccountType;
import net.soufiane.model.BankAccount;
import net.soufiane.repositroy.AccountRepositoryImpl;
import net.soufiane.util.JsonSerialiser;

import java.util.List;
import java.util.function.Predicate;

public class Main3 {
    public static void main(String[] args) {
        //Singleton Repository Instance
        AccountRepositoryImpl accountRepository  = AccountRepositoryImpl.getInstance();

        JsonSerialiser<BankAccount> bankAccountJsonSeraliser = new JsonSerialiser<>();

        for (int i = 0; i < 10; i++) {

            new Thread(() -> {
                accountRepository.populateData();
            }).start();
        }

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("========================");
        System.out.println("===FindAll Account========");
        System.out.println("========================");

        List<BankAccount> bankAccountList = accountRepository.findAll();

        bankAccountList.stream()
                .map(acc -> bankAccountJsonSeraliser.toJson(acc))
                .forEach(System.out::println);


    }
}
