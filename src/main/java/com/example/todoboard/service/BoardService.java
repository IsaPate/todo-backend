package com.example.todoboard.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.example.todoboard.model.Board;
import com.example.todoboard.model.Card;
import com.example.todoboard.model.ExternalTodoCards;
import com.example.todoboard.model.User;
import com.example.todoboard.model.dto.board.BoardRequest;
import com.example.todoboard.model.dto.board.BoardResponse;
import com.example.todoboard.model.principal.UserPrincipal;
import com.example.todoboard.repo.BoardRepo;
import com.example.todoboard.repo.UserRepo;

@Service
public class BoardService {
    @Autowired
    private BoardRepo boardRepo;

    @Autowired
    private UserRepo userRepo;

    private User getUserOrThrow(UserPrincipal userPrincipal) {
        return userRepo.findById(userPrincipal.getUserId())
                .orElseThrow(() -> new UsernameNotFoundException("Not found"));

    }

    public Board getEntityBoard(int id, int userId) {
        return this.boardRepo.findBoardByIdAndUserId(id, userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Board not found"));
    }

    @Transactional(readOnly = true)
    public BoardResponse getBoardById(int id, UserPrincipal userPrincipal) {
        User user = getUserOrThrow(userPrincipal);

        Board board = this.getEntityBoard(id, user.getId());
        return BoardResponse.from(board);
    }

    @Transactional(readOnly = true)
    public ResponseEntity<List<BoardResponse>> getBoards(UserPrincipal userPrincipal) {

        try {
            User user = getUserOrThrow(userPrincipal);

            List<Board> boards = this.boardRepo.findBoardsByUserId(user.getId());
            // Sort.by(Sort.Direction.ASC, "id"
            return new ResponseEntity<>(boards.stream()
                    .map(BoardResponse::from)
                    .collect(Collectors.toList()), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.NOT_FOUND);
    }

    public BoardResponse create(BoardRequest boardRequest, UserPrincipal userPrincipal) {
        User user = getUserOrThrow(userPrincipal);

        Board board = new Board();
        board.setName(boardRequest.name());
        board.setUser(user);
        Board saved = this.boardRepo.save(board);
        return BoardResponse.from(saved);
    }

    @Transactional
    public BoardResponse update(int id, BoardRequest boardRequest, UserPrincipal userPrincipal) {
        User user = getUserOrThrow(userPrincipal);

        Board finded = this.getEntityBoard(id, user.getId());
        finded.setName(boardRequest.name());
        // Board updated = this.boardRepo.save(finded);
        return BoardResponse.from(finded);
    }

    public ResponseEntity<Void> delete(int boardId, UserPrincipal userPrincipal) {
        User user = getUserOrThrow(userPrincipal);

        Board board = this.getEntityBoard(boardId, user.getId());
        this.boardRepo.delete(board);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }

    @Transactional
    public List<Card> addBoardToCards(List<ExternalTodoCards> todos, Integer boardId, UserPrincipal userPrincipal) {

        Board board = getEntityBoard(boardId, userPrincipal.getUserId());

        List<Card> cards = todos.stream().map(
                c -> {
                    return Card.setCardFromExternalTodos(c, board);
                }).collect(Collectors.toList());

        return getUpdatedCardList(board, userPrincipal, cards);
    }

    private List<Card> getUpdatedCardList(Board board, UserPrincipal userPrincipal, List<Card> cardsResponse) {

        List<Card> cardsFromBoard = board.getCards();

        cardsFromBoard.addAll(cardsResponse);

        for (int i = 0; i < cardsFromBoard.size(); i++) {

            cardsFromBoard.get(i).setPosition(i);
        }
        return cardsFromBoard;
    }

    @Transactional(readOnly = true)
    public ResponseEntity<List<BoardResponse>> getAllBoards() {
        List<Board> boards = this.boardRepo.findAll();
        List<BoardResponse> boardsResponse = boards.stream().map(BoardResponse::from).collect(Collectors.toList());
        return new ResponseEntity<>(boardsResponse, HttpStatus.OK);
    }

    public ResponseEntity<Void> deleteAnyBoard(Integer boardId) {
        Board b = this.boardRepo.findById(boardId).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Board not found"));
        this.boardRepo.delete(b);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }
}
