package com.src.grpc.unary.app.dao;

import com.src.grpc.unary.app.dto.Order;
import com.src.grpc.unary.app.dto.OrderResponse;

public interface OrderDao {

    OrderResponse findByrderById(Integer id);
}
