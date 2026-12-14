
package com.example.order;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;

@RestController
public class OrderController {

    private final RestClient restClient;
    private final OrderRepository orderRepository;

    public OrderController(
            RestClient restClient,
            OrderRepository orderRepository) {

        this.restClient = restClient;
        this.orderRepository = orderRepository;
    }

    @PostMapping("/orders")
    public String order(
            @RequestParam String customer,
            @RequestParam String item) {

        Double price;

        try {
            price = restClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/menu/price")
                            .queryParam("item", item)
                            .build())
                    .retrieve()
                    .body(Double.class);

        } catch (HttpClientErrorException.NotFound e) {
            return "Error: not on the menu";
        }

        if (price == null) {
            return "Error: price unavailable";
        }

        OrderEntity newOrder = new OrderEntity(customer, item, price);

        orderRepository.save(newOrder);

        return "Order for " + item
                + " costs " + price + " EGP";
    }

    @GetMapping("/orders")
    public List<OrderEntity> getOrders() {
        return orderRepository.findAll();
    }
}
