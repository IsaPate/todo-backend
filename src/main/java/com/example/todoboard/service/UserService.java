package com.example.todoboard.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.todoboard.model.User;
import com.example.todoboard.model.dto.auth.UserResponse;
import com.example.todoboard.model.principal.UserPrincipal;
import com.example.todoboard.repo.UserRepo;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;

    private User getUserOrThrow(Integer id) {
        return userRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    public ResponseEntity<Void> deleteUser(UserPrincipal userPrincipal, Integer id) {
        if (!id.equals(userPrincipal.getUserId())) {
            User user = getUserOrThrow(id);
            this.userRepo.delete(user);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        return new ResponseEntity<>(HttpStatus.FORBIDDEN);
    }

    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<User> users = this.userRepo.findAll();
        List<UserResponse> usersResponse = users.stream().map(UserResponse::from).collect(Collectors.toList());
        return new ResponseEntity<>(usersResponse, HttpStatus.OK);
    }
}
