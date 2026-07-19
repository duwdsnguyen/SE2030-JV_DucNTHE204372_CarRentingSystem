package hsf.fucar.controller;

import hsf.fucar.dto.CarProducerDto;
import hsf.fucar.entity.car.CarProducer;
import hsf.fucar.service.CarProducerService;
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
@RequestMapping("/admin/producers")
public class AdminCarProducerController {

    private final CarProducerService carProducerService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("producers", carProducerService.findAll());
        return "admin/producer/list";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("producer", new CarProducerDto());
        return "admin/producer/form";
    }

    @PostMapping
    public String store(@Valid @ModelAttribute("producer") CarProducerDto producerDto,
                        BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "admin/producer/form";
        }

        carProducerService.save(toEntity(producerDto));
        return "redirect:/admin/producers";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Integer id, Model model) {
        CarProducer producer = carProducerService.findById(id)
                .orElseThrow(() -> new RuntimeException("Producer not found"));

        model.addAttribute("producer", toDto(producer));
        return "admin/producer/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Integer id,
                         @Valid @ModelAttribute("producer") CarProducerDto producerDto,
                         BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "admin/producer/form";
        }

        producerDto.setProducerId(id);
        carProducerService.save(toEntity(producerDto));
        return "redirect:/admin/producers";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Integer id) {
        carProducerService.deleteById(id);
        return "redirect:/admin/producers";
    }

    private CarProducer toEntity(CarProducerDto producerDto) {
        CarProducer producer = new CarProducer();
        producer.setProducerId(producerDto.getProducerId());
        producer.setProducerName(producerDto.getProducerName());
        producer.setAddress(producerDto.getAddress());
        producer.setCountry(producerDto.getCountry());
        return producer;
    }

    private CarProducerDto toDto(CarProducer producer) {
        CarProducerDto producerDto = new CarProducerDto();
        producerDto.setProducerId(producer.getProducerId());
        producerDto.setProducerName(producer.getProducerName());
        producerDto.setAddress(producer.getAddress());
        producerDto.setCountry(producer.getCountry());
        return producerDto;
    }
}
