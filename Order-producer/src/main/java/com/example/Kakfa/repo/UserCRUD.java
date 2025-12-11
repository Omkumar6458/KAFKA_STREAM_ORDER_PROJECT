package com.example.Kakfa.repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.Kakfa.Bean.User;

@Repository
public interface UserCRUD extends CrudRepository<User,Integer> {

}
