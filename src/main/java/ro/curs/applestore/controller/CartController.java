package ro.curs.applestore.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ro.curs.applestore.dao.entity.Product;
import ro.curs.applestore.service.Cart;
import ro.curs.applestore.service.ProductService;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final Cart cart;
    private final ProductService productService;

    public CartController(Cart cart, ProductService productService) {
        this.cart = cart;
        this.productService = productService;
    }

    @GetMapping
    public String view() {
        return "cart/view";
    }

    @PostMapping("/add")
    public String add(@RequestParam Long productId,
                      @RequestParam(defaultValue = "1") int quantity,
                      RedirectAttributes flash) {

        if (quantity <= 0) {
            flash.addFlashAttribute("error", "Quantity must be at least 1");
            return "redirect:/cart";
        }

        Product product = productService.findById(productId);
        int requested = cart.getQuantity(productId) + quantity;

        if (requested > product.getQuantity()) {
            flash.addFlashAttribute("error",
                    "Only " + product.getQuantity() + " left of " + product.getName());
            return "redirect:/cart";
        }

        cart.add(product, quantity);
        flash.addFlashAttribute("message", product.getName() + " added to your cart");
        return "redirect:/cart";
    }

    @PostMapping("/update")
    public String update(@RequestParam Long productId,
                         @RequestParam int quantity,
                         RedirectAttributes flash) {

        Product product = productService.findById(productId);

        if (quantity > product.getQuantity()) {
            flash.addFlashAttribute("error",
                    "Only " + product.getQuantity() + " left of " + product.getName());
            return "redirect:/cart";
        }

        cart.update(productId, quantity);
        return "redirect:/cart";
    }

    @PostMapping("/remove")
    public String remove(@RequestParam Long productId) {
        cart.remove(productId);
        return "redirect:/cart";
    }

    @PostMapping("/clear")
    public String clear() {
        cart.clear();
        return "redirect:/cart";
    }
}
