package hsf.fucar.controller;

import hsf.fucar.dto.CarDto;
import hsf.fucar.entity.car.Car;
import hsf.fucar.service.CarProducerService;
import hsf.fucar.service.CarService;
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
@RequestMapping("/admin/cars")
public class AdminCarController {

    private final CarService carService;
    private final CarProducerService carProducerService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("cars", carService.findAll());
        return "admin/car/list";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("car", new CarDto());
        model.addAttribute("producers", carProducerService.findAll());
        return "admin/car/form";
    }

    @PostMapping
    public String store(@Valid @ModelAttribute("car") CarDto carDto, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("producers", carProducerService.findAll());
            return "admin/car/form";
        }

        carService.save(toEntity(carDto));
        return "redirect:/admin/cars";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Integer id, Model model) {
        Car car = carService.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        model.addAttribute("car", toDto(car));
        model.addAttribute("producers", carProducerService.findAll());
        return "admin/car/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Integer id,
                         @Valid @ModelAttribute("car") CarDto carDto,
                         BindingResult bindingResult,
                         Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("producers", carProducerService.findAll());
            return "admin/car/form";
        }

        carDto.setCarId(id);
        carService.save(toEntity(carDto));
        return "redirect:/admin/cars";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Integer id) {
        carService.deleteOrMarkUnavailable(id);
        return "redirect:/admin/cars";
    }

    private Car toEntity(CarDto carDto) {
        Car car = new Car();
        car.setCarId(carDto.getCarId());
        car.setCarName(carDto.getCarName());
        car.setCarModelYear(carDto.getCarModelYear());
        car.setColor(carDto.getColor());
        car.setCapacity(carDto.getCapacity());
        car.setDescription(carDto.getDescription());
        car.setImportDate(carDto.getImportDate());
        car.setRentPrice(carDto.getRentPrice());
        car.setStatus(carDto.getStatus());
        car.setCarProducer(carProducerService.findById(carDto.getProducerId())
                .orElseThrow(() -> new RuntimeException("Producer not found")));
        return car;
    }

    private CarDto toDto(Car car) {
        CarDto carDto = new CarDto();
        carDto.setCarId(car.getCarId());
        carDto.setCarName(car.getCarName());
        carDto.setCarModelYear(car.getCarModelYear());
        carDto.setColor(car.getColor());
        carDto.setCapacity(car.getCapacity());
        carDto.setDescription(car.getDescription());
        carDto.setImportDate(car.getImportDate());
        carDto.setRentPrice(car.getRentPrice());
        carDto.setStatus(car.getStatus());
        carDto.setProducerId(car.getCarProducer().getProducerId());
        return carDto;
    }
}
