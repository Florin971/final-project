package ro.curs.applestore.controller;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ro.curs.applestore.dao.entity.Order;
import ro.curs.applestore.dao.entity.User;
import ro.curs.applestore.exception.InsufficientStockException;
import ro.curs.applestore.exception.ResourceNotFoundException;
import ro.curs.applestore.service.Cart;
import ro.curs.applestore.service.OrderService;
import ro.curs.applestore.service.UserService;

import java.security.Principal;
@Controller
public class OrderController {

    private final OrderService orderService;
    private final UserService userService;
    private final Cart cart;

    public OrderController(OrderService orderService, UserService userService, Cart cart) {
        this.orderService = orderService;
        this.userService = userService;
        this.cart = cart;
    }

    @PostMapping("/checkout")
    public String checkout(Principal p, RedirectAttributes flash) {
        if (cart.isEmpty()) {
            flash.addFlashAttribute("error", "Your cart is empty");
            return "redirect:/cart";
        }
        User user = userService.findByEmail(p.getName());

        try {
            Order order = orderService.placeOrder(user, cart);
            cart.clear();
            flash.addFlashAttribute("message",
                    "Order #" + order.getId() + "was placed successfully");
            return "redirect:/orders";

        } catch (InsufficientStockException e) {
            flash.addFlashAttribute("error", e.getMessage());
            return "redirect:/cart";
        }

    }

    @GetMapping("/orders")
    public String list(Principal principal, Model model) {
       User user = userService.findByEmail(principal.getName());
       model.addAttribute("orders", orderService.findByUser(user.getId()));
       return "orders/list";
    }

    @GetMapping("/orders/{id}")
    public String detail(@PathVariable Long id, Principal p, Model model) {
        Order order = orderService.findById(id);
        User user = userService.findByEmail(p.getName());

        if(!order.getUser().getId().equals(user.getId())) {
            throw new ResourceNotFoundException("Order ", id);
        }
        model.addAttribute("order", order);
        return "orders/detail";
    }
}
