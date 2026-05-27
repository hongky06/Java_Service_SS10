package org.example.session10_baitap04.repository;

import org.example.session10_baitap04.model.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}