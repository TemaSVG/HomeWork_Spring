package HomeWork_Spring.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import HomeWork_Spring.model.Basket;

@Service
@SessionScope
public class BasketService {
    private Basket basket = new Basket();
  
    public void addToBasket(List<Integer> productIds) {
        basket.getProducts().addAll(productIds);
    }

    public List<Integer> getBasket() {
       return basket.getProducts();
    }
}
