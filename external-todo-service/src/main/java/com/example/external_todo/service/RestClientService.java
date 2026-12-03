package com.example.external_todo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.example.external_todo.model.dto.ExternalTodoCards;
import com.example.external_todo.model.dto.ExternalTodos;

@Service
public class RestClientService {

    // @Autowired
    // private BoardService boardService;

    @Autowired
    private RestClient restClient;

    public List<ExternalTodoCards> getAllTodoCards(Integer skip) {
        ExternalTodos cards = restClient
                .get()
                .uri(uriBuilder -> uriBuilder.path("/todos").queryParam("limit", 10)
                        .queryParam("skip", skip)
                        .queryParam("select", "todo")
                        .build())
                .retrieve()
                .body(ExternalTodos.class);

        return cards.todos();
    }

}
