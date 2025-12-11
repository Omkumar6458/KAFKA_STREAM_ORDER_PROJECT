package com.example.Kakfa.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.Kakfa.Bean.User;
import com.example.Kakfa.repo.UserCRUD;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserCRUD userCRUD;


    @GetMapping("/all")
    public List<User> getAllUser() {
      List<User> users = (List<User>) userCRUD.findAll();
      return users;
    }
    
    @PostMapping("/create")
    public User saveUser(@RequestBody User user) {
        return userCRUD.save(user);
    }
}
