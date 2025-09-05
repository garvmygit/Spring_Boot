package com.example.shop.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.shop.model.OrderEntity;
public interface OrderRepository extends JpaRepository<OrderEntity, Long> {}
