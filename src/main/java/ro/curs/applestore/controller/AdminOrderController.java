package ro.curs.applestore.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ro.curs.applestore.dao.entity.Order;
import ro.curs.applestore.dao.entity.OrderStatus;
import ro.curs.applestore.service.OrderService;

import java.util.List;

@Controller
@RequestMapping("/admin/orders")
public class AdminOrderController {

    private final OrderService orderService;

    public AdminOrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public String list(Model model) {
        List<Order> orders = orderService.findAll();

        long pending = orders.stream()
                .filter(order ->order.getStatus() == OrderStatus.NEW)
                .count();
        model.addAttribute("orders", orders);
        model.addAttribute("pending", pending);
        return "admin/orders";
    }
    @PostMapping("/{id}/approve")
    public String approve(@PathVariable Long id, RedirectAttributes flash){
        try{
            orderService.approveOrder(id);
            flash.addFlashAttribute("message", "Order #" + id + " has been approved");
        }catch(IllegalStateException e){
            flash.addFlashAttribute("message", e.getMessage());
        }
        return "redirect:/admin/orders";
    }
    @PostMapping("/{id}/reject")
    public String reject(@PathVariable Long id, RedirectAttributes flash){
        try{
            orderService.rejectOrder(id);
            flash.addFlashAttribute("message", "Order #" + id +
                    " has been rejected and stock was restored");
        }catch(IllegalStateException e){
            flash.addFlashAttribute("message", e.getMessage());
        }
        return "redirect:/admin/orders";
    }
}
