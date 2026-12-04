package com.example.todoboard.controller.third_party;

import org.springframework.web.bind.annotation.RestController;

import com.example.todoboard.model.Card;
import com.example.todoboard.model.ExternalTodoCards;
import com.example.todoboard.model.dto.CardResponse;
import com.example.todoboard.model.principal.UserPrincipal;
import com.example.todoboard.service.BoardService;
import com.example.todoboard.service.RestClientService;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api")
public class ExternalTodosController {

    @Autowired
    private BoardService boardService;

    @Autowired
    private RestClientService restClientService;

    @PostMapping("/external-todos/board/{boardId}")
    public ResponseEntity<List<CardResponse>> getExternalTodos(@PathVariable Integer boardId,
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            @RequestHeader("Authorization") String token,
            @RequestParam(defaultValue = "0") Integer skip) {

        try {

            List<ExternalTodoCards> cards = restClientService.getAllTodoCardsFromService(skip, token);

            List<Card> allCards = boardService.addBoardToCards(cards, boardId, userPrincipal);

            return new ResponseEntity<>(allCards.stream().map(CardResponse::from).collect(Collectors.toList()),
                    HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.NOT_MODIFIED);
    }

}
