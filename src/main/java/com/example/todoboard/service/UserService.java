package com.example.todoboard.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.todoboard.model.User;
import com.example.todoboard.model.dto.auth.UserResponse;
import com.example.todoboard.repo.UserRepo;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;

    public ResponseEntity<Void> deleteUser(Integer userPrincipalId, Integer id) {
        try {
            if (id != userPrincipalId) {
                this.userRepo.deleteById(id);
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);
    }

    public ResponseEntity<List<UserResponse>> getAllUsers() {
        try {
            List<User> users = this.userRepo.findAll();
            List<UserResponse> usersResponse = users.stream().map(UserResponse::from).collect(Collectors.toList());
            return new ResponseEntity<>(usersResponse, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.OK);

    }
}
