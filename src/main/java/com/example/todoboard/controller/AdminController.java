package com.example.todoboard.controller;

import java.nio.file.attribute.UserPrincipal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.todoboard.model.dto.board.BoardResponse;
import com.example.todoboard.service.BoardService;

import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private BoardService boardService;

    @GetMapping("/users")
    public String getAllUsers() {
        return new String();
    }

    @DeleteMapping("/users/{id}")
    public void deleteUser() {
    }

    @DeleteMapping("/board/{id}")
    public void deleteBoard() {
    }

    @GetMapping("/boards")
    public ResponseEntity<List<BoardResponse>> getAllBoards(@AuthenticationPrincipal UserPrincipal userPrincipal) {
        return this.boardService.getBoards(userPrincipal);
    }
}
