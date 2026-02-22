package com.src.grpc.unary.app.dao;

import com.src.grpc.unary.app.dto.Order;
import com.src.grpc.unary.app.dto.OrderResponse;
import com.src.grpc.unary.app.jpa.OrderJPA;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class OrderDaoImpl implements OrderDao {
    @Autowired
    private OrderJPA orderJPA;

    @Override
    public OrderResponse findByrderById(Integer id) {
        Optional<Order> byOrderId = orderJPA.findById(id);
        OrderResponse orderResponse = new OrderResponse();
        if (byOrderId.isPresent()) {
            Order order = byOrderId.get();
            orderResponse.setOrderId(String.valueOf(order.getId()));
            orderResponse.setOrderName(order.getName());
            orderResponse.setOrderPrice(String.valueOf(order.getPrice()));
        }

        return orderResponse;
    }
}
