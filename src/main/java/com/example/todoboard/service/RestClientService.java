package com.example.todoboard.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.example.todoboard.model.Board;
import com.example.todoboard.model.Card;
import com.example.todoboard.model.ExternalTodoCards;
import com.example.todoboard.model.ExternalTodos;
import com.example.todoboard.model.principal.UserPrincipal;

import org.springframework.transaction.annotation.Transactional;

@Service
public class RestClientService {

    @Autowired
    private BoardService boardService;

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

    @Transactional
    public List<Card> addBoardToCards(List<ExternalTodoCards> todos, Integer boardId, UserPrincipal userPrincipal) {

        Board board = boardService.getEntityBoard(boardId, userPrincipal.getUserId());

        List<Card> cards = todos.stream().map(
                c -> {
                    return Card.setCardFromExternalTodos(c, board);
                }).collect(Collectors.toList());

        return get(board, userPrincipal, cards);
    }

    private List<Card> get(Board board, UserPrincipal userPrincipal, List<Card> cardsResponse) {

        List<Card> cardsFromBoard = board.getCards();

        cardsFromBoard.addAll(cardsResponse);

        for (int i = 0; i < cardsFromBoard.size(); i++) {

            cardsFromBoard.get(i).setPosition(i);
        }
        return cardsFromBoard;
    }
}
