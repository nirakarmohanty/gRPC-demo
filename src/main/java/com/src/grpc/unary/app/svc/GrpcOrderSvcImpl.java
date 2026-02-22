package com.src.grpc.unary.app.svc;

import com.src.grpc.unary.app.dto.OrderResponse;
import com.src.grpc.unary.service.model.Order;
import com.src.grpc.unary.service.model.OrderServiceGrpc;
import io.grpc.stub.annotations.GrpcGenerated;
import net.devh.boot.grpc.server.service.GrpcService;
import org.springframework.beans.factory.annotation.Autowired;

@GrpcService
public class GrpcOrderSvcImpl extends OrderServiceGrpc.OrderServiceImplBase {

    @Autowired
    private OrderSvc orderSvc;

    @Override
    public void getOrder(com.src.grpc.unary.service.model.OrderRequest request,
                         io.grpc.stub.StreamObserver<com.src.grpc.unary.service.model.OrderResponse> responseObserver) {
        System.out.println("Received request for order id: " + request.getId());

        OrderResponse byOrderId = orderSvc.findByOrderId(request.getId());
        Order orderBuildObject = Order.newBuilder()
                .setId(Integer.parseInt(byOrderId.getOrderId()))
                .setPrice(Double.parseDouble(byOrderId.getOrderPrice()))
                .setName(byOrderId.getOrderName()).build();

        com.src.grpc.unary.service.model.OrderResponse build =
                com.src.grpc.unary.service.model.OrderResponse.newBuilder()
                        .setId(Integer.valueOf(byOrderId.getOrderId()))
                        .setName(byOrderId.getOrderName())
                        .setPrice(Double.parseDouble(byOrderId.getOrderPrice())).build();
        responseObserver.onNext(build);
        responseObserver.onCompleted();

    }

}
