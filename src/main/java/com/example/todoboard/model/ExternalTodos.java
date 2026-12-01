package com.example.todoboard.model;

import java.util.List;

public record ExternalTodos(
        List<ExternalTodoCards> todos) {

}
