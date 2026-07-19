package hsf.fucar.controller;

import hsf.fucar.dto.CustomerDto;
import hsf.fucar.dto.CustomerRentalDto;
import hsf.fucar.dto.ReviewDto;
import hsf.fucar.entity.account.Account;
import hsf.fucar.entity.car.Car;
import hsf.fucar.entity.customer.Customer;
import hsf.fucar.entity.rental.CarRental;
import hsf.fucar.entity.review.Review;
import hsf.fucar.enums.CarStatus;
import hsf.fucar.enums.RentalStatus;
import hsf.fucar.service.CarRentalService;
import hsf.fucar.service.CarService;
import hsf.fucar.service.CustomerService;
import hsf.fucar.service.ReviewService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@Controller
@RequestMapping("/customer")
public class CustomerController {

    private final CustomerService customerService;
    private final CarService carService;
    private final CarRentalService carRentalService;
    private final ReviewService reviewService;

    @GetMapping("/cars")
    public String cars(Model model) {
        model.addAttribute("cars", carService.findByStatus(CarStatus.AVAILABLE));
        return "customer/car/list";
    }

    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {
        Customer customer = currentCustomer(session);
        if (customer == null) {
            return "redirect:/auth/login";
        }

        model.addAttribute("customer", toDto(customer));
        return "customer/profile";
    }

    @PostMapping("/profile")
    public String updateProfile(HttpSession session,
                                @Valid @ModelAttribute("customer") CustomerDto customerDto,
                                BindingResult bindingResult) {
        Customer customer = currentCustomer(session);
        if (customer == null) {
            return "redirect:/auth/login";
        }

//        System.out.println("DEBUG fullName: " + customerDto.getFullName());

        if (bindingResult.hasErrors()) {
            return "customer/profile";
        }

        customerDto.setCustomerId(customer.getCustomerId());
        customerService.save(toEntity(customerDto, customer.getAccount()));
        return "redirect:/customer/profile";
    }

    @GetMapping("/rentals")
    public String history(HttpSession session, Model model) {
        Customer customer = currentCustomer(session);
        if (customer == null) {
            return "redirect:/auth/login";
        }

        model.addAttribute("rentals", carRentalService.findByCustomerId(customer.getCustomerId()));
        return "customer/rental/history";
    }

    @GetMapping("/rentals/create")
    public String createRental(@RequestParam(required = false) Integer carId,
                               HttpSession session, Model model) {
        Customer customer = currentCustomer(session);
        if (customer == null) return "redirect:/auth/login";

        CustomerRentalDto rentalDto = new CustomerRentalDto();
        if (carId != null) {
            rentalDto.setCarId(carId);  // setCarId thay vì setCarIds
        }
        model.addAttribute("rental", rentalDto);
        model.addAttribute("cars", carService.findByStatus(CarStatus.AVAILABLE));
        return "customer/rental/form";
    }

    @PostMapping("/rentals")
    public String storeRental(HttpSession session,
                              @Valid @ModelAttribute("rental") CustomerRentalDto rentalDto,
                              BindingResult bindingResult,
                              Model model) {
        Customer customer = currentCustomer(session);
        if (customer == null) return "redirect:/auth/login";

        if (bindingResult.hasErrors()) {
            model.addAttribute("cars", carService.findByStatus(CarStatus.AVAILABLE));
            return "customer/rental/form";
        }

        Car car = carService.findById(rentalDto.getCarId())
                .orElseThrow(() -> new RuntimeException("Car not found"));

        if (car.getStatus() != CarStatus.AVAILABLE) {
            model.addAttribute("cars", carService.findByStatus(CarStatus.AVAILABLE));
            model.addAttribute("error", "Car is no longer available");
            return "customer/rental/form";
        }

        CarRental rental = new CarRental();
        rental.setCustomer(customer);
        rental.setCar(car);
        rental.setPickupDate(rentalDto.getPickupDate());
        rental.setReturnDate(rentalDto.getReturnDate());
        rental.setRentPrice(car.getRentPrice());
        rental.setStatus(RentalStatus.PENDING);
        carRentalService.save(rental);

        return "redirect:/customer/rentals";
    }

    @PostMapping("/rentals/{id}/return")
    public String returnCar(@PathVariable Integer id, HttpSession session) {
        Customer customer = currentCustomer(session);
        if (customer == null) return "redirect:/auth/login";

        CarRental rental = carRentalService.findById(id)
                .orElseThrow(() -> new RuntimeException("Rental not found"));

        if (!rental.getCustomer().getCustomerId().equals(customer.getCustomerId())) {
            return "redirect:/customer/rentals";
        }
        if (rental.getStatus() != RentalStatus.ACTIVE) {
            return "redirect:/customer/rentals";
        }

        rental.setStatus(RentalStatus.RETURNING);
        carRentalService.save(rental);
        return "redirect:/customer/rentals";
    }

    @GetMapping("/reviews/create")
    public String createReview(@RequestParam Integer carRenId, HttpSession session, Model model) {
        Customer customer = currentCustomer(session);
        if (customer == null) return "redirect:/auth/login";

        CarRental rental = carRentalService.findById(carRenId)
                .orElseThrow(() -> new RuntimeException("Rental not found"));

        if (!rental.getCustomer().getCustomerId().equals(customer.getCustomerId())
                || rental.getStatus() != RentalStatus.COMPLETED) {
            return "redirect:/customer/rentals";
        }

        ReviewDto reviewDto = new ReviewDto();
        reviewDto.setCarRenId(carRenId);
        model.addAttribute("review", reviewDto);
        return "customer/review/form";
    }

    @PostMapping("/reviews")
    public String storeReview(HttpSession session,
                              @Valid @ModelAttribute("review") ReviewDto reviewDto,
                              BindingResult bindingResult) {
        Customer customer = currentCustomer(session);
        if (customer == null) {
            return "redirect:/auth/login";
        }
        if (bindingResult.hasErrors()) {
            return "customer/review/form";
        }

        CarRental rental = carRentalService.findById(reviewDto.getCarRenId())
                .orElseThrow(() -> new RuntimeException("Rental not found"));
        if (!rental.getCustomer().getCustomerId().equals(customer.getCustomerId())) {
            return "redirect:/customer/rentals";
        }

        Review review = reviewService.findByCarRentalId(rental.getCarRenId()).orElseGet(Review::new);
        review.setCarRental(rental);
        review.setReviewStar(reviewDto.getReviewStar());
        review.setComment(reviewDto.getComment());
        reviewService.save(review);
        return "redirect:/customer/rentals";
    }

    private Customer currentCustomer(HttpSession session) {
        Account account = (Account) session.getAttribute("account");
        if (account == null) {
            return null;
        }
        return customerService.findByAccountId(account.getAccountId()).orElse(null);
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

    private Customer toEntity(CustomerDto customerDto, Account account) {
        Customer customer = new Customer();
        customer.setCustomerId(customerDto.getCustomerId());
        customer.setFullName(customerDto.getFullName());
        customer.setMobile(customerDto.getMobile());
        customer.setBirthday(customerDto.getBirthday());
        customer.setIdentityCard(customerDto.getIdentityCard());
        customer.setLicenceNumber(customerDto.getLicenceNumber());
        customer.setLicenceDate(customerDto.getLicenceDate());
        customer.setAccount(account);
        return customer;
    }
}
