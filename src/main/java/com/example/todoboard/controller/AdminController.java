package com.example.todoboard.controller;

import com.example.todoboard.model.principal.UserPrincipal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.todoboard.model.dto.auth.UserResponse;
import com.example.todoboard.model.dto.board.BoardResponse;
import com.example.todoboard.service.BoardService;
import com.example.todoboard.service.UserService;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private UserService usersService;

    @Autowired
    private BoardService boardService;

    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return usersService.getAllUsers();
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUser(@AuthenticationPrincipal UserPrincipal userPrincipal,
            @PathVariable Integer id) {
        return this.usersService.deleteUser(userPrincipal.getUserId(), id);
    }

    @DeleteMapping("/boards/{id}")
    public ResponseEntity<Void> deleteBoard(
            @PathVariable Integer id,
            @AuthenticationPrincipal UserPrincipal userPrincipal) {
        return this.boardService.delete(id, userPrincipal);
    }

    @GetMapping("/boards")
    public ResponseEntity<List<BoardResponse>> getAllBoards(@AuthenticationPrincipal UserPrincipal userPrincipal) {
        return this.boardService.getAllBoards();
    }
}
