package hsf.fucar.controller;

import hsf.fucar.dto.RegisterDto;
import hsf.fucar.entity.account.Account;
import hsf.fucar.entity.customer.Customer;
import hsf.fucar.service.AccountService;
import hsf.fucar.service.CustomerService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@AllArgsConstructor
@Controller
@RequestMapping("/auth")
public class AuthController {
    private final AccountService accountService;
    private final CustomerService customerService;

    @GetMapping("/login")
    public String loginPage() {
        return "auth/login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String accountName,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {
        return accountService.login(accountName, password)
                .map(account -> {
                    session.setAttribute("account", account);
                    return "Admin".equalsIgnoreCase(account.getRole())
                            ? "redirect:/admin/cars"
                            : "redirect:/customer/cars";
                })
                .orElseGet(() -> {
                    model.addAttribute("error", "Invalid account name or password");
                    return "auth/login";
                });
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/auth/login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("register", new RegisterDto());
        return "auth/register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("register") RegisterDto registerDto,
                           BindingResult bindingResult) {
        if (accountService.findByAccountName(registerDto.getAccountName()).isPresent()) {
            bindingResult.rejectValue("accountName", "duplicate", "Account name already exists");
        }
        if (accountService.findByEmail(registerDto.getEmail()).isPresent()) {
            bindingResult.rejectValue("email", "duplicate", "Email already exists");
        }
        if (bindingResult.hasErrors()) {
            return "auth/register";
        }

        Account account = accountService.save(toAccount(registerDto));
        customerService.save(toCustomer(registerDto, account));
        return "redirect:/auth/login";
    }

    private Account toAccount(RegisterDto registerDto) {
        Account account = new Account();
        account.setAccountName(registerDto.getAccountName());
        account.setEmail(registerDto.getEmail());
        account.setPassword(registerDto.getPassword());
        account.setRole("Customer");
        return account;
    }

    private Customer toCustomer(RegisterDto registerDto, Account account) {
        Customer customer = new Customer();
        customer.setFullName(registerDto.getFullName());
        customer.setMobile(registerDto.getMobile());
        customer.setBirthday(registerDto.getBirthday());
        customer.setIdentityCard(registerDto.getIdentityCard());
        customer.setLicenceNumber(registerDto.getLicenceNumber());
        customer.setLicenceDate(registerDto.getLicenceDate());
        customer.setAccount(account);
        return customer;
    }
}
