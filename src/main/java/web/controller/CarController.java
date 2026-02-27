package web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cars")
public class CarController {

    private final CarService service;

    public CarController(CarService service) {
        this.service = service;
    }

    @GetMapping
    public String getCars(
            @RequestParam(value = "count", required = false, defaultValue = "5")
            int count,
            Model model) {

        System.out.println("COUNT "+count);

        model.addAttribute("cars", service.getCars(count));
        return "cars";
    }
}
