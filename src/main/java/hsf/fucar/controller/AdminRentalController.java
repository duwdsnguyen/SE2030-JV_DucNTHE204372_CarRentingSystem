package hsf.fucar.controller;

import hsf.fucar.entity.car.Car;
import hsf.fucar.entity.rental.CarRental;
import hsf.fucar.enums.CarStatus;
import hsf.fucar.enums.RentalStatus;
import hsf.fucar.service.CarRentalService;
import hsf.fucar.service.CarService;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@AllArgsConstructor
@Controller
@RequestMapping("/admin/rentals")
public class AdminRentalController {

    private final CarRentalService carRentalService;
    private final CarService carService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("rentals", carRentalService.findAll());
        return "admin/rental/list";
    }

    @PostMapping("/{id}/approve")
    public String approve(@PathVariable Integer id) {
        CarRental rental = carRentalService.findById(id)
                .orElseThrow(() -> new RuntimeException("Rental not found"));

        rental.setStatus(RentalStatus.ACTIVE);
        carRentalService.save(rental);
        syncCarStatus(rental);
        return "redirect:/admin/rentals";
    }

    @PostMapping("/{id}/reject")
    public String reject(@PathVariable Integer id) {
        CarRental rental = carRentalService.findById(id)
                .orElseThrow(() -> new RuntimeException("Rental not found"));

        rental.setStatus(RentalStatus.REJECTED);
        carRentalService.save(rental);
        syncCarStatus(rental);
        return "redirect:/admin/rentals";
    }

    @PostMapping("/{id}/approve-return")
    public String approveReturn(@PathVariable Integer id) {
        CarRental rental = carRentalService.findById(id)
                .orElseThrow(() -> new RuntimeException("Rental not found"));

        rental.setStatus(RentalStatus.COMPLETED);
        carRentalService.save(rental);
        syncCarStatus(rental);
        return "redirect:/admin/rentals";
    }

    @PostMapping("/{id}/not-received")
    public String notReceived(@PathVariable Integer id) {
        CarRental rental = carRentalService.findById(id)
                .orElseThrow(() -> new RuntimeException("Rental not found"));

        rental.setStatus(RentalStatus.ACTIVE);
        carRentalService.save(rental);
        syncCarStatus(rental);
        return "redirect:/admin/rentals";
    }

    @GetMapping("/report")
    public String report(@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
                         Model model) {
        model.addAttribute("rentals", startDate == null || endDate == null
                ? carRentalService.findAll()
                : carRentalService.report(startDate, endDate));
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);
        return "admin/rental/report";
    }

    private void syncCarStatus(CarRental rental) {
        CarStatus carStatus = switch (rental.getStatus()) {
            case PENDING, REJECTED -> CarStatus.AVAILABLE;
            case ACTIVE, RETURNING -> CarStatus.RENTED;
            case COMPLETED -> CarStatus.AVAILABLE;
        };
        setCarStatus(rental.getCar(), carStatus);
    }

    private void setCarStatus(Car car, CarStatus status) {
        car.setStatus(status);
        carService.save(car);
    }
}