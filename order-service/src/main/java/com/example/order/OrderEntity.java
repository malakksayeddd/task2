
package com.example.order;

import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String customer;

    @Column(nullable = false)
    private String item;

    @Column(nullable = false)
    private Double price;

    public OrderEntity() {
    }

    public OrderEntity(String customer, String item, Double price) {
        this.customer = customer;
        this.item = item;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public String getCustomer() {
        return customer;
    }

    public String getItem() {
        return item;
    }

    public Double getPrice() {
        return price;
    }
}
