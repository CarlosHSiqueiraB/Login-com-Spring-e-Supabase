package com.estudos.login.controller;

import com.estudos.login.dto.RegisterDTO;
import com.estudos.login.model.User;
import com.estudos.login.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public User register(@RequestBody RegisterDTO dto) {
        return service.register(dto);
    }
}