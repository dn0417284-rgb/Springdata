package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.support.JpaRepositoryFactory;
import org.springframework.stereotype.Service;

import com.example.demo.model.User;
import com.example.demo.responsitory.UserResponsitory;

@Service
public class UserService {

    @Autowired
    private UserResponsitory userRepository;

    // REGISTER
    public String register(User user) {

        User existing = userRepository.findByEmail(user.getEmail());

        if (existing!=null) {
        	System.out.println("user tồn tại");
            return "User đã tồn tại";
        }

        userRepository.save(user);
        return "Đăng ký thành công";
    }

    // LOGIN
    public User login(String email, String password) {
        User user = userRepository.findByEmail(email);

        if (user==null) {
            return null;
        }

        if (!user.getPassword().equals(password)) {
            return null;
        }

        return user;
    }

    // GET LIST USER
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}







