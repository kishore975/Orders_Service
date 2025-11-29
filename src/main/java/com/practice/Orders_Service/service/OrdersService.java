package com.practice.Orders_Service.service;

import java.util.List;

import com.practice.Orders_Service.model.Orders;

public interface OrdersService {
	
	public Orders addOrder(Orders order);
	
	public Orders updateOrder(Orders order);
	
	public String deleteOrder(int oId);
	
	public Orders getOrderById(int oId);
	
	public List<Orders> getAllOrdersByName(String oName);
	
	public List<Orders> getAllOrders();
	
	public List<Orders> getAllOrdersByCId(int cId);

}
