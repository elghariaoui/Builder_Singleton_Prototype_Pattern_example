package net.soufiane;

import net.soufiane.model.AccountType;
import net.soufiane.model.BankAccount;
import net.soufiane.repositroy.AccountRepositoryImpl;
import net.soufiane.util.JsonSerialiser;

import java.util.List;
import java.util.function.Predicate;

public class Main2 {
    public static void main(String[] args) {
        //Singleton Repository Instance
        AccountRepositoryImpl accountRepository  = AccountRepositoryImpl.getInstance();

        JsonSerialiser<BankAccount> bankAccountJsonSeraliser = new JsonSerialiser<>();
        accountRepository.populateData();

        //accountRepository.findAll().forEach(System.out::println);
        List<BankAccount> bankAccounts = accountRepository.findAll();
        bankAccounts.stream()
                .map(acc -> bankAccountJsonSeraliser.toJson(acc))
                .forEach(System.out::println);

        System.out.println("========================");
        System.out.println("===findAccount by Id====");
        System.out.println("========================");

        BankAccount account = accountRepository.findById(1L).orElse(null);
        if (account != null)
            System.out.println(bankAccountJsonSeraliser.toJson(account));


        System.out.println("========================");
        System.out.println("===Search Account========");
        System.out.println("========================");

        List<BankAccount> bankAccountList = accountRepository.searchAccounts(new Predicate<BankAccount>() {
            @Override
            public boolean test(BankAccount account) {
                return account.getType().equals(AccountType.CURRENT_ACCOUNT);
            }
        });

        bankAccountList.stream()
                .map(acc -> bankAccountJsonSeraliser.toJson(acc))
                .forEach(System.out::println);


    }
}
