package com.example.external_todo.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.external_todo.model.dto.ExternalTodoCards;

import com.example.external_todo.service.RestClientService;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api")
public class ExternalTodosController {

    @Autowired
    private RestClientService restClientService;

    @GetMapping("")
    public ResponseEntity<List<ExternalTodoCards>> getExternalTodos(
            @RequestHeader("Authorization") @RequestParam(defaultValue = "0") Integer skip) {

        try {

            List<ExternalTodoCards> cards = restClientService.getAllTodoCards(skip);
            return new ResponseEntity<>(cards, HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.NOT_MODIFIED);
    }

}
