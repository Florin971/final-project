package ro.curs.applestore.config;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import ro.curs.applestore.service.Cart;

@ControllerAdvice
public class GlobalModelAttributes {

    private final Cart cart;

    public GlobalModelAttributes(Cart cart) {
        this.cart = cart;
    }
@ModelAttribute("cart")
    public Cart getCart(){
        return cart;
}

}
