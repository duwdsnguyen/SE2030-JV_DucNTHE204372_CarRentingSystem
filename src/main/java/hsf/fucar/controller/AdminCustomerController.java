package hsf.fucar.controller;

import hsf.fucar.dto.CustomerDto;
import hsf.fucar.entity.customer.Customer;
import hsf.fucar.service.AccountService;
import hsf.fucar.service.CustomerService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@AllArgsConstructor
@Controller
@RequestMapping("/admin/customers")
public class AdminCustomerController {

    private final CustomerService customerService;
    private final AccountService accountService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("customers", customerService.findAll());
        return "admin/customer/list";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Integer id, Model model) {
        Customer customer = customerService.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        model.addAttribute("customer", toDto(customer));
        return "admin/customer/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Integer id,
                         @Valid @ModelAttribute("customer") CustomerDto customerDto,
                         BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return "admin/customer/form";
        }

        customerDto.setCustomerId(id);
        customerService.save(toEntity(customerDto));
        return "redirect:/admin/customers";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Integer id) {
        customerService.deleteById(id);
        return "redirect:/admin/customers";
    }

    private Customer toEntity(CustomerDto customerDto) {
        Customer customer = new Customer();
        customer.setCustomerId(customerDto.getCustomerId());
        customer.setFullName(customerDto.getFullName());
        customer.setMobile(customerDto.getMobile());
        customer.setBirthday(customerDto.getBirthday());
        customer.setIdentityCard(customerDto.getIdentityCard());
        customer.setLicenceNumber(customerDto.getLicenceNumber());
        customer.setLicenceDate(customerDto.getLicenceDate());
        customer.setAccount(accountService.findById(customerDto.getAccountId())
                .orElseThrow(() -> new RuntimeException("Account not found")));
        return customer;
    }

    private CustomerDto toDto(Customer customer) {
        CustomerDto customerDto = new CustomerDto();
        customerDto.setCustomerId(customer.getCustomerId());
        customerDto.setFullName(customer.getFullName());
        customerDto.setMobile(customer.getMobile());
        customerDto.setBirthday(customer.getBirthday());
        customerDto.setIdentityCard(customer.getIdentityCard());
        customerDto.setLicenceNumber(customer.getLicenceNumber());
        customerDto.setLicenceDate(customer.getLicenceDate());
        customerDto.setAccountId(customer.getAccount().getAccountId());
        return customerDto;
    }
}
