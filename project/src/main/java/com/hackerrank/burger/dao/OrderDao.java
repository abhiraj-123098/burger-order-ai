package com.hackerrank.burger.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.hackerrank.burger.entity.OrderEntity;

@Repository
public interface OrderDao extends JpaRepository<OrderEntity, Integer> {

}
