package hsf.fucar.service.impl;

import hsf.fucar.entity.account.Account;
import hsf.fucar.repository.AccountRepository;
import hsf.fucar.service.AccountService;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.Optional;

@AllArgsConstructor
@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    @Override
    public Optional<Account> login(String accountName, String password){
        return accountRepository.findByAccountNameAndPassword(accountName,password);
    }

    @Override
    public Optional<Account> findById(Integer id) {
        return accountRepository.findById(id);
    }

    @Override
    public Optional<Account> findByAccountName(String accountName) {
        return accountRepository.findByAccountName(accountName);
    }

    @Override
    public Optional<Account> findByEmail(String email) {
        return accountRepository.findByEmail(email);
    }

    @Override
    public Account save(Account account){
        return accountRepository.save(account);
    }
}
