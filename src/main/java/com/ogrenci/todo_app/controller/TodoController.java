package com.ogrenci.todo_app.controller;

import com.ogrenci.todo_app.dto.TodoRequest;
import com.ogrenci.todo_app.model.Todo;
import com.ogrenci.todo_app.service.TodoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller katmanı: HTTP isteklerini karşılar, JSON yanıt döner.
 *
 * GET    /api/todos              -> tüm görevler
 * GET    /api/todos/{id}         -> tek görev
 * POST   /api/todos              -> yeni görev
 * PUT    /api/todos/{id}         -> görevi güncelle
 * PATCH  /api/todos/{id}/toggle  -> tamamlandı durumunu değiştir
 * DELETE /api/todos/{id}         -> görevi sil
 */
@RestController
@RequestMapping("/api/todos")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping
    public List<Todo> getAll() {
        return todoService.getAll();
    }

    @GetMapping("/{id}")
    public Todo getById(@PathVariable("id") Long id) {
        return todoService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Todo create(@Valid @RequestBody TodoRequest request) {
        return todoService.create(request.title(), request.description());
    }

    @PutMapping("/{id}")
    public Todo update(@PathVariable("id") Long id, @Valid @RequestBody TodoRequest request) {
        return todoService.update(id, request.title(), request.description());
    }

    @PatchMapping("/{id}/toggle")
    public Todo toggle(@PathVariable("id") Long id) {
        return todoService.toggle(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id) {
        todoService.delete(id);
    }
}