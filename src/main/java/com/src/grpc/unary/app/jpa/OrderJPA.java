package com.src.grpc.unary.app.jpa;

import com.src.grpc.unary.app.dto.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrderJPA extends JpaRepository<Order, Integer> {
    //Find By Author Name
    Optional<Order> findById(Long id);
}
