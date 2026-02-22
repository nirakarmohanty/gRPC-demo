package com.src.grpc.unary.app.svc;

import com.src.grpc.unary.app.dao.OrderDao;
import com.src.grpc.unary.app.dao.OrderDaoImpl;
import com.src.grpc.unary.app.dto.OrderResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class OrderSvc {
    @Autowired
    private OrderDaoImpl orderDao;

    public OrderResponse findByOrderId(Integer id) {
        return orderDao.findByrderById(id);
    }
}
