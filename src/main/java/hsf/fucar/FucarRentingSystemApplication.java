package hsf.fucar;

import hsf.fucar.entity.account.Account;
import hsf.fucar.repository.AccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class FucarRentingSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(FucarRentingSystemApplication.class, args);
	}

	@Bean
	CommandLineRunner seedAdmin(AccountRepository accountRepository) {
		return args -> accountRepository.findByAccountName("admin")
				.orElseGet(() -> {
					Account admin = new Account();
					admin.setAccountName("admin");
					admin.setEmail("admin@example.com");
					admin.setPassword("admin");
					admin.setRole("Admin");
					return accountRepository.save(admin);
				});
	}

}
