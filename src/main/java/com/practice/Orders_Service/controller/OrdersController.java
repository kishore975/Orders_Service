package com.practice.Orders_Service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practice.Orders_Service.model.Orders;
import com.practice.Orders_Service.service.OrdersService;

@RestController
@RequestMapping("/api/orders")
public class OrdersController {
	
	@Autowired
	private OrdersService ordersService;
	
	@GetMapping("/testing")
	public String doTest() {
		return "Tested..";
	}
	
	@PostMapping("/adding")
	public ResponseEntity<Orders> addOrder(@RequestBody Orders order){
		return new ResponseEntity<Orders>(ordersService.addOrder(order), HttpStatus.CREATED);
	}
	
	@PutMapping("/updating")
	public ResponseEntity<Orders> updateOrder(@RequestBody Orders order){
		return new ResponseEntity<Orders>(ordersService.updateOrder(order), HttpStatus.OK);
	}
	
	@DeleteMapping("/deleting/id/{oId}")
	public ResponseEntity<String> deleteOrder(@PathVariable int oId){
		return new ResponseEntity<String>(ordersService.deleteOrder(oId), HttpStatus.OK);
	}
	
	@GetMapping("/fetch/{oId}")
	public ResponseEntity<Orders> getOrderById(@PathVariable int oId){
		return new ResponseEntity<Orders>(ordersService.getOrderById(oId), HttpStatus.OK);
	}
	
	@GetMapping("/getAll/{oName}")
	public ResponseEntity<List<Orders>> getOrderByName(@PathVariable String oName){
		return new ResponseEntity<List<Orders>>(ordersService.getAllOrdersByName(oName), HttpStatus.OK);
	}
	
	@GetMapping("/fetching/all")
	public ResponseEntity<List<Orders>> getAllOrders(){
		return new ResponseEntity<List<Orders>>(ordersService.getAllOrders(), HttpStatus.OK);
	}
	
	@GetMapping("/allbyCid/{cId}")
	public ResponseEntity<List<Orders>> getAllOrdersByCustId(@PathVariable int cId){
		return new ResponseEntity<List<Orders>>(ordersService.getAllOrdersByCId(cId), HttpStatus.OK);
	}
	
	 
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
