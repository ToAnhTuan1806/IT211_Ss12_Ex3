package com.example.ex3.service.impl;

import com.example.ex3.model.Order;
import com.example.ex3.service.OrderService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    private final List<Order> orders = new ArrayList<>();
    private Long nextId = 1L;

    public OrderServiceImpl() {
        orders.add(new Order(nextId++, "Nguyen Van A", "Laptop", 1, 15000000.0));
        orders.add(new Order(nextId++, "Tran Thi B", "Mouse", 2, 400000.0));
    }

    @Override
    public List<Order> getAllOrders() {
        return orders;
    }

    @Override
    public Order getOrderById(Long id) {
        return orders.stream()
                .filter(order -> order.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng có id = " + id));
    }

    @Override
    public Order addOrder(Order order) {
        order.setId(nextId++);
        orders.add(order);
        return order;
    }

    @Override
    public Order updateOrder(Long id, Order order) {
        Order existingOrder = getOrderById(id);

        existingOrder.setCustomerName(order.getCustomerName());
        existingOrder.setProduct(order.getProduct());
        existingOrder.setQuantity(order.getQuantity());
        existingOrder.setTotalAmount(order.getTotalAmount());

        return existingOrder;
    }

    @Override
    public void deleteOrder(Long id) {
        Order existingOrder = getOrderById(id);
        orders.remove(existingOrder);
    }
}
