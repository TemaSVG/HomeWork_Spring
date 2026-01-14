package HomeWork_Spring.model;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.context.annotation.SessionScope;

import lombok.Data;

@Data
public class Basket {
    private List<Integer> products = new ArrayList<>();
}
