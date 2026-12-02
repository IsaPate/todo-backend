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

import com.example.todoboard.model.dto.board.BoardResponse;
import com.example.todoboard.service.BoardService;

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
    public void deleteBoard(
            @PathVariable Integer id,
            @AuthenticationPrincipal UserPrincipal userPrincipal) {
        this.boardService.delete(id, userPrincipal);
    }

    @GetMapping("/boards")
    public ResponseEntity<List<BoardResponse>> getAllBoards(@AuthenticationPrincipal UserPrincipal userPrincipal) {
        return this.boardService.getBoards(userPrincipal);
    }
}
