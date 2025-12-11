package com.example.Kakfa.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.Kakfa.Bean.Order;



@Repository
public interface OrderCRUD extends CrudRepository<Order,Integer> {

}