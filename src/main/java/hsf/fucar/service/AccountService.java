package hsf.fucar.service;

import hsf.fucar.entity.account.Account;

import java.util.Optional;

public interface AccountService {
    Optional<Account> login(String accountName, String password);

    Optional<Account> findById(Integer id);

    Optional<Account> findByAccountName(String accountName);

    Optional<Account> findByEmail(String email);

    Account save(Account account);
}
