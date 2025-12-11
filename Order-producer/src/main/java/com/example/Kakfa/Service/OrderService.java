package com.example.Kakfa.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.Kakfa.Bean.Order;
import com.example.Kakfa.repo.OrderCRUD;



import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;

@Service
public class OrderService {

    @Autowired
    private OrderCRUD orderCRUD;

    @Value("${order.topic.name}")
    private String topicName;

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    ObjectMapper om = new ObjectMapper();

    public Order createOrder(Order order) {
        order = orderCRUD.save(order);
        order.setStatus("CREATED");

        try {
            String message = om.writeValueAsString(order);
            kafkaTemplate.send(topicName, message);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return order;
    }

    public List<Order> getAllOrders() {
        return (List<Order>) orderCRUD.findAll();
    }
}
