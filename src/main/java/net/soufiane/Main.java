package net.soufiane;

import net.soufiane.model.AccountStatus;
import net.soufiane.model.AccountType;
import net.soufiane.model.BankAccount;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {



        //builder
        BankAccount bankAccount =  BankAccount.builder()
                .accountId(1L)
                .type(AccountType.CURRENT_ACCOUNT)
                .status(AccountStatus.CREATED)
                .currency("MAD")
                .balance(10000)
                .build();
        System.out.println(bankAccount);

        //constuctor avec parametres
        BankAccount account = new BankAccount(3L, 20000, "MAD", AccountType.CURRENT_ACCOUNT, AccountStatus.CREATED  );
        System.out.println(account);

        //constuctor sans parametres
        BankAccount account1 = new BankAccount();
        account1.setAccountId(2L);
        account1.setType(AccountType.CURRENT_ACCOUNT);
        account1.setStatus(AccountStatus.CREATED);
        account1.setCurrency("MAD");
        account1.setBalance(50000);
        System.out.println(account1);



    }


}