package com.example.Microshopx_core_service.repository;

import com.example.Microshopx_core_service.Entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    List<OrderItem> findByOrderId(Long orderId);

    List<OrderItem> findByOrderStatus(String orderStatus);

    List<OrderItem> findByOrderIdIn(List<Long> orderIds);
}
