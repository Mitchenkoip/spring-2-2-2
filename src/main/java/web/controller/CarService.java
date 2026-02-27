package web.controller;

import java.util.List;
import org.springframework.stereotype.Service;
import web.model.Car;

@Service
public class CarService {

    public CarService() {
        System.out.println("Car service created");
    }

    private List<Car> cars = List.of(
            new Car("BMW", "7", 2007),
            new Car("Audi", "6", 2010),
            new Car("Toyota", "Camry", 2017),
            new Car("Ford", "focus", 2020),
            new Car("Lada", "Granta", 2015)
    );

    public List<Car> getCars (int count) {
        if (count>= cars.size()) {
            return cars;
        }
        return cars.subList(0, count);
    }

}