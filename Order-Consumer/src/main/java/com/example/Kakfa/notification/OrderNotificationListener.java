package com.example.Kakfa.notification;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.Kakfa.Bean.Order;
import com.example.Kakfa.Bean.User;
import com.example.Kakfa.repository.OrderCRUD;
import com.example.Kakfa.repository.UserCRUD;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class OrderNotificationListener {
 
	ObjectMapper om = new ObjectMapper();
	
	
	
	@Autowired
	OrderCRUD orderCRUD;
	
	
	@Autowired 
	UserCRUD userCRUD;
	
	
	@KafkaListener(topics ="order-topic", groupId ="foo")
	public void processOrder(String orderString)
	{
		System.out.println("recieving order " + orderString);
		
		
		try {
			Order order = om.readValue(orderString,Order.class);
			User user = userCRUD.findById(order.getUserId()).get();
			
			
			if(user.getBalance() > order.getOrderAmount())
			{
				order.setStatus("SUCCESS");
				user.setBalance(user.getBalance() - order.getOrderAmount());
				userCRUD.save(user);
			}
			orderCRUD.save(order);
			
		} catch(JsonProcessingException e)
		{
			e.printStackTrace();
		}
		
	}

}
