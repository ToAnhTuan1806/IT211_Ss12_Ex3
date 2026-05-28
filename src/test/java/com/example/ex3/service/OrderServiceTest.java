package com.example.ex3.service;

import com.example.ex3.model.Order;
import com.example.ex3.service.impl.OrderServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    private OrderServiceImpl orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderServiceImpl();
    }

    @Test
    void getAllOrders_ReturnNonEmptyList() {
        List<Order> orders = orderService.getAllOrders();

        assertThat(orders).isNotEmpty();
    }

    @Test
    void getOrderById_Found() {
        Order order = orderService.getOrderById(1L);

        assertThat(order).isNotNull();
        assertThat(order.getId()).isEqualTo(1L);
    }

    @Test
    void getOrderById_NotFound_ThrowException() {
        assertThatThrownBy(() -> orderService.getOrderById(999L))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Không tìm thấy đơn hàng");
    }

    @Test
    void addOrder_Success() {
        Order order = new Order(null, "Le Van C", "Keyboard", 1, 700000.0);

        Order createdOrder = orderService.addOrder(order);

        assertThat(createdOrder.getId()).isNotNull();
        assertThat(createdOrder.getCustomerName()).isEqualTo("Le Van C");
    }

    @Test
    void updateOrder_Success() {
        Order updateOrder = new Order(null, "Updated Name", "Monitor", 1, 3000000.0);

        Order result = orderService.updateOrder(1L, updateOrder);

        assertThat(result.getCustomerName()).isEqualTo("Updated Name");
        assertThat(result.getProduct()).isEqualTo("Monitor");
        assertThat(result.getTotalAmount()).isEqualTo(3000000.0);
    }

    @Test
    void deleteOrder_RemovesElement() {
        int beforeSize = orderService.getAllOrders().size();

        orderService.deleteOrder(1L);

        int afterSize = orderService.getAllOrders().size();

        assertThat(afterSize).isEqualTo(beforeSize - 1);
    }
}