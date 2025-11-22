package web.dao;

import web.model.Car;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CarDaoImp implements CarDao {

    public CarDaoImp() {
        System.out.println("=== CarDaoImp created ===");
    }

    private final List<Car> cars;

    {
        cars = new ArrayList<>();
        cars.add(new Car("Audi", "A6", 2019));
        cars.add(new Car("Mazda", "Z3", 2020));
        cars.add(new Car("Dodge", "B4", 2021));
        cars.add(new Car("BMW", "X5", 2022));
        cars.add(new Car("Honda", "C3", 2023));
    }

    @Override
    public List<Car> getAllCars() {
        return cars;
    }

    @Override
    public List<Car> getCars(int count) {
        if (count >= 5) {
            return cars;
        }
        return cars.subList(0, count);
    }
}
