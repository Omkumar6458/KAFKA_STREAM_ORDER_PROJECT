package com.example.Kakfa.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Kakfa.Bean.Order;
import com.example.Kakfa.Service.OrderService;

@RestController
@RequestMapping("/order")
public class OrderController {

	@Autowired
	OrderService orderservice;
	
	@GetMapping("/all")
	public List<Order> getOrder()
	{
		return orderservice.getAllOrders();
	}
	
	 @PostMapping(value = "/create")
	  public Order createOrder(@RequestBody Order order) {

	    order=orderservice.createOrder(order);
	    return order;
	  }

	 
	 
	
}
