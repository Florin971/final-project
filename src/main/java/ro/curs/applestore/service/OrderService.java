package ro.curs.applestore.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ro.curs.applestore.dao.OrderRepository;
import ro.curs.applestore.dao.entity.*;
import ro.curs.applestore.dto.CartItem;
import ro.curs.applestore.exception.ResourceNotFoundException;

import java.util.List;
@Service
@Transactional(readOnly = true)
public class OrderService {

    private final OrderRepository repository;
    private final ProductService productService;

    public OrderService(OrderRepository repository, ProductService productService) {
        this.repository = repository;
        this.productService = productService;

    }

    @Transactional
    public Order placeOrder(User user, Cart cart) {
        if(cart.isEmpty()) {
            throw new IllegalArgumentException("Cannot place order with empty cart.");
        }
        Order order = new Order(user);

        for(CartItem item : cart.getItems()) {
            Product product = productService.findById(item.getProductId());
            productService.loweringStock(product.getId(), item.getQuantity());

            OrderLine line = new OrderLine(product, item.getQuantity());
            line.setUnitPrice(item.getUnitPrice());
            order.addLine(line);
        }
        order.recalculateTotal();
        return repository.save(order);
    }
    public List<Order> findByUser(Long userId) {
        return repository.findByUserIdOrderByOrderDateDesc(userId);
    }
    public Order findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order ", id));
    }
    @Transactional
    public Order approveOrder(Long id) {
        Order order = findById(id);
        requireNew(order);

        order.setStatus(OrderStatus.PAID);
        return repository.save(order);
    }
    @Transactional
    public Order rejectOrder(Long id) {
        Order order = findById(id);
        requireNew(order);

        for(OrderLine line : order.getLines()) {
            productService.increaseStock(line.getProduct().getId(), line.getQuantity());
        }
        order.setStatus(OrderStatus.CANCELED);
        return repository.save(order);
    }
    private void requireNew(Order order) {
        if(order.getStatus() != OrderStatus.NEW){
            throw new IllegalStateException("Order #" + order.getId() + "was already processed.");
        }
    }
    public List<Order> findAll() {
        return repository.findAllByOrderByOrderDateDesc();
    }
}
