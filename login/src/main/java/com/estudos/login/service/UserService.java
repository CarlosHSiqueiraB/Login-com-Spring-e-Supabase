package com.estudos.login.service;

import com.estudos.login.dto.RegisterDTO;
import com.estudos.login.model.User;
import com.estudos.login.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    public User register(RegisterDTO dto) {

        if (repository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email já cadastrado");
        }

        User user = new User();
        user.setEmail(dto.getEmail());
        user.setSenha(dto.getSenha());

        return repository.save(user);
    }
}