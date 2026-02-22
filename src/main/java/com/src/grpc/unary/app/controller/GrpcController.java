package com.src.grpc.unary.app.controller;

import com.src.grpc.unary.app.dto.OrderResponse;
import com.src.grpc.unary.app.svc.GrpcOrderSvcImpl;
import com.src.grpc.unary.app.svc.OrderSvc;
import com.src.grpc.unary.service.model.OrderRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/grpc-svc")
public class GrpcController {
    @Autowired
    OrderSvc orderSvc;

    @Autowired
    GrpcOrderSvcImpl grpcOrderSvc;

    // http://localhost:8080/grpc-svc/hello
    @RequestMapping(value = "/hello", method = RequestMethod.GET)
    public String hello() {
        return "hello World";
    }

    @RequestMapping(value = "/findByOrderId/{id}", method = RequestMethod.GET)
    public OrderResponse findByOrderId(@PathVariable("id") String id) {
        return orderSvc.findByOrderId(Integer.valueOf(id));
    }


}
