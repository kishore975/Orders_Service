package com.practice.Orders_Service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practice.Orders_Service.model.Orders;
import com.practice.Orders_Service.repository.OrdersRepo;

@Service
public class OrdersServiceImpl implements OrdersService {
	
	@Autowired
	private OrdersRepo ordersRepo;

	@Override
	public Orders addOrder(Orders order) {
		return ordersRepo.save(order);
	}

	@Override
	public Orders updateOrder(Orders order) {
		return ordersRepo.save(order);
	}

	@Override
	public String deleteOrder(int oId) {
		ordersRepo.deleteById(oId);
		if(ordersRepo.findById(oId) != null)
		return "Deleted.";
		else
		return "Failed to Delete.";
	}

	@Override
	public Orders getOrderById(int oId) {
		return ordersRepo.findById(oId).orElseThrow(() -> new RuntimeException("No Order found with Id : "+oId));
	}

	@Override
	public List<Orders> getAllOrdersByName(String oName) {
		return ordersRepo.findAllByOrderName(oName);
	}

	@Override
	public List<Orders> getAllOrders() {
		return ordersRepo.findAll();
	}

	@Override
	public List<Orders> getAllOrdersByCId(int cId) {
		return ordersRepo.findAllByCustomerId(cId);
	}
	
	

}
