package com.practice.Orders_Service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.practice.Orders_Service.model.Orders;

@Repository
public interface OrdersRepo extends JpaRepository<Orders, Integer> {
	
	public List<Orders> findAllByOrderName(String oName);
	
	public List<Orders> findAllByCustomerId(int cId);

}
