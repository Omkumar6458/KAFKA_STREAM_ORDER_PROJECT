package com.example.Kakfa.repository;



import org.springframework.data.repository.CrudRepository;

import com.example.Kakfa.Bean.User;

public interface UserCRUD extends CrudRepository<User,Integer> {

}
