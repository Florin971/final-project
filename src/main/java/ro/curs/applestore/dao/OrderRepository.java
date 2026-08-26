package ro.curs.applestore.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import ro.curs.applestore.dao.entity.Order;
import ro.curs.applestore.dao.entity.OrderStatus;

import java.awt.print.Pageable;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUserIdOrderByOrderDateDesc(Long userId);

    List<Order> findByStatusOrderByOrderDateAsc(OrderStatus status);

    List<Order> findAllByOrderByOrderDateDesc();
}
