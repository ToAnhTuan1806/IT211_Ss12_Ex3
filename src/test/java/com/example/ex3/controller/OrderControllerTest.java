package com.example.ex3.controller;

import com.example.ex3.model.Order;
import com.example.ex3.service.OrderService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private OrderService orderService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllOrders_ReturnHttp200AndJsonArray() throws Exception {
        List<Order> orders = List.of(
                new Order(1L, "Nguyen Van A", "Laptop", 1, 15000000.0),
                new Order(2L, "Tran Thi B", "Mouse", 2, 400000.0)
        );

        Mockito.when(orderService.getAllOrders()).thenReturn(orders);

        mockMvc.perform(get("/api/orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    void getOrderById_Found_ReturnHttp200() throws Exception {
        Order order = new Order(1L, "Nguyen Van A", "Laptop", 1, 15000000.0);

        Mockito.when(orderService.getOrderById(1L)).thenReturn(order);

        mockMvc.perform(get("/api/orders/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L));
    }

    @Test
    void getOrderById_NotFound_ReturnHttp404() throws Exception {
        Mockito.when(orderService.getOrderById(999L))
                .thenThrow(new RuntimeException("Không tìm thấy đơn hàng"));

        mockMvc.perform(get("/api/orders/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void addOrder_ReturnHttp201AndBodyContainsId() throws Exception {
        Order request = new Order(null, "Le Van C", "Keyboard", 1, 700000.0);
        Order response = new Order(3L, "Le Van C", "Keyboard", 1, 700000.0);

        Mockito.when(orderService.addOrder(any(Order.class))).thenReturn(response);

        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(3L));
    }
}