package com.example.todoboard.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.example.todoboard.model.ExternalTodoCards;
import com.example.todoboard.model.ExternalTodos;

@Service
public class RestClientService {

    @Autowired
    private BoardService boardService;

    @Autowired
    private RestClient restClient;

    public List<ExternalTodoCards> getAllTodoCardsFromService(Integer skip, String token) {
        ExternalTodos cards = restClient
                .get()
                .header("Authorization", token)
                .retrieve()
                .body(ExternalTodos.class);

        return cards.todos();
    }

}
