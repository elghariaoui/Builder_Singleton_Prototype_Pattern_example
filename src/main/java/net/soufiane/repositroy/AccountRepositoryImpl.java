package net.soufiane.repositroy;

import net.soufiane.model.AccountStatus;
import net.soufiane.model.AccountType;
import net.soufiane.model.BankAccount;
import net.soufiane.model.BankDirector;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class AccountRepositoryImpl implements AccountRepository {

    //singleton pattern
    private static final AccountRepositoryImpl accountRepository ;

    static {
        System.out.println("********** Singleton instantiation **********");
        accountRepository = new AccountRepositoryImpl();
    }

    public  static AccountRepositoryImpl getInstance() {
       return accountRepository;
    }

    //private constructor to not allow instantiation from outside
    private AccountRepositoryImpl() {}

    Map<Long, BankAccount> banckAccountMap = new HashMap<>();
    private long accountCount = 0;
    @Override
    public synchronized BankAccount save(BankAccount account) {
        Long accountId ;

        // verrouillage de l'objet courant pour la section critique
        //synchronized (this) {
        //    accountId=++accountCount;// critical zone - should be synchronized in multithreaded env
            //account.setAccountId(accountId);
            //banckAccountMap.put(accountId, account);
        //}
        accountId=++accountCount;// critical zone - should be synchronized in multithreaded env
        account.setAccountId(accountId);
        banckAccountMap.put(accountId, account);

        return account;
    }

    @Override
    public List<BankAccount> findAll() {

        return banckAccountMap.values().stream().toList();
    }

    @Override
    public Optional<BankAccount> findById(Long id) {
        if (banckAccountMap.containsKey(id))
            return Optional.of(banckAccountMap.get(id));
        else
            return Optional.empty();
    }

    @Override
    public List<BankAccount> searchAccounts(Predicate<BankAccount> predicate) {

        return banckAccountMap.values().stream().filter(predicate).collect(Collectors.toList());

    }

    @Override
    public BankAccount update(BankAccount account) {

        banckAccountMap.put(account.getAccountId(), account);
        return account;
    }

    @Override
    public void deleteById(Long id) {

        banckAccountMap.remove(id);
    }

    public void populateData() {
        for (int i = 0; i < 10; i++){
            BankAccount account = BankDirector.accountBuilder()
                    .type(Math.random()>0.5 ? AccountType.CURRENT_ACCOUNT:AccountType.SAVING_ACCOUNT)
                    .status(Math.random()>0.5 ? AccountStatus.CREATED:AccountStatus.ACTIVATED)
                    .currency(Math.random()>0.5 ? "MAD":"USD")
                    .balance(10000+Math.random()*10000)
                    .build();

            save(account);

        }
        System.out.println("********** Populate data **********");
        System.out.println(Thread.currentThread().getName());
        System.out.println("Account count : "+accountCount);
        System.out.println("Accounts size : "+banckAccountMap.size());


    }
}
