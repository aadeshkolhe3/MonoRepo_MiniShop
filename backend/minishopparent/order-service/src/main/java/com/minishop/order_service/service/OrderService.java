
package com.minishop.order_service.service;

import java.util.List;

import com.minishop.order_service.client.ProductClient;
import com.minishop.order_service.client.ProductResponse;
import com.minishop.order_service.model.Order;
import com.minishop.order_service.repository.OrderRepository;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductClient productClient;

    public OrderService(OrderRepository orderRepository,
                        ProductClient productClient) {
        this.orderRepository = orderRepository;
        this.productClient = productClient;
    }

    // Create Order
    public Order createOrder(Order order) {

        if (order.getQuantity() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Quantity must be greater than zero");
        }

        ProductResponse product =
                productClient.getProductById(order.getProductId());

        if (product == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Product not found");
        }

        if (product.getQuantity() < order.getQuantity()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Insufficient product quantity");
        }

        order.setProductName(product.getName());
        order.setPrice(product.getPrice());
        order.setTotalPrice(product.getPrice() * order.getQuantity());
        order.setStatus("PLACED");

        return orderRepository.save(order);
    }

    // Get All Orders
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // Get Order By ID
    public Order getOrderById(String id) {

        return orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Order not found"));
    }

    // Update Order
    public Order updateOrder(String id, Order order) {

        Order existingOrder = getOrderById(id);

        if (order.getQuantity() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Quantity must be greater than zero");
        }

        ProductResponse product =
                productClient.getProductById(order.getProductId());

        if (product == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Product not found");
        }

        if (product.getQuantity() < order.getQuantity()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Insufficient product quantity");
        }

        existingOrder.setProductId(product.getId());
        existingOrder.setProductName(product.getName());
        existingOrder.setCustomerName(order.getCustomerName());
        existingOrder.setQuantity(order.getQuantity());
        existingOrder.setPrice(product.getPrice());
        existingOrder.setTotalPrice(
                product.getPrice() * order.getQuantity());

        return orderRepository.save(existingOrder);
    }

    // Delete Order
    public void deleteOrder(String id) {

        if (!orderRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Order not found");
        }

        orderRepository.deleteById(id);
    }
}
