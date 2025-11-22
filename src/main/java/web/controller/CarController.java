//package web.controller;
//
//import org.springframework.web.bind.annotation.ResponseBody;
//import web.service.CarService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//
//@Controller
//public class CarController {
//
//    private final CarService carService;
//
//    @Autowired
//    public CarController(CarService carService) {
//        this.carService = carService;
//    }
//
//    @GetMapping("/cars")
//    public String showCars(@RequestParam(value = "count", required = false) Integer count, Model model) {
//        model.addAttribute("cars", carService.getCars(count));
//        return "cars"; //
//
//    }
//
//}

package web.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ResponseBody;
import web.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CarController {

    private static final Logger logger = LoggerFactory.getLogger(CarController.class);
    private final CarService carService;

    @Autowired
    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping("/cars")
    public String showCars(@RequestParam(value = "count", required = false) Integer count, Model model) {
        logger.info("=== CarController: /cars endpoint called ===");
        logger.info("Count parameter: {}", count);

        try {
            var cars = carService.getCars(count);
            logger.info("Retrieved {} cars", cars.size());
            model.addAttribute("cars", cars);
            logger.info("Returning view: cars");
            return "cars";
        } catch (Exception e) {
            logger.error("Error in showCars: ", e);
            return "error";
        }
    }

    @GetMapping("/test")
    @ResponseBody
    public String test() {
        logger.info("=== Test endpoint called ===");
        return "Контроллер работает! CarService: " + (carService != null ? "OK" : "NULL");
    }
}