package ro.curs.applestore.dao.entity;

import jakarta.persistence.*;


    @Entity
    @Table(name = "order_lines")
    public class OrderLine {
        @Id
        private Long id;

        @ManyToOne
        @JoinColumn(name = "order_id", nullable = false)
        private Order order;

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public Order getOrder() {
            return order;
        }

        public void setOrder(Order order) {
            this.order = order;
        }
    }
