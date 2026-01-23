package com.fade.apibarbearia.controller;


import com.fade.apibarbearia.entities.User;
import com.fade.apibarbearia.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    private UserService userService;

    //função pra criar user apenas pra testes
    @PostMapping("/createuser")
    public User createUser(@Valid @RequestBody User user) {
        return userService.createUser(user);
    };
}
