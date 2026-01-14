package HomeWork_Spring.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import HomeWork_Spring.service.BasketService;

@RestController
@RequestMapping("/store/order")
public class BasketController {
    
    @Autowired
    private BasketService basketService;

    @PostMapping("/add")
    public void addToBasket(@RequestParam List<Integer> productId) {
        basketService.addToBasket(productId);
    }
    
    @GetMapping("/get")
    public List<Integer> getBasket() {
        return basketService.getBasket();
    }
}
