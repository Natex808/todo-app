package com.ogrenci.todo_app.service;

import com.ogrenci.todo_app.exception.TodoNotFoundException;
import com.ogrenci.todo_app.model.Todo;
import com.ogrenci.todo_app.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Service katmanı: İş kuralları burada bulunur.
 * Veriye erişmek için Repository'yi kullanır.
 */
@Service
public class TodoService {

    private final TodoRepository todoRepository;

    // Spring, TodoRepository nesnesini otomatik olarak buraya verir (Dependency Injection)
    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public List<Todo> getAll() {
        return todoRepository.findAll();
    }

    public Todo getById(Long id) {
        return todoRepository.findById(id)
                .orElseThrow(() -> new TodoNotFoundException(id));
    }

    /** Yeni görev oluşturur: id verir, tarihi ekler, tamamlanmadı olarak başlatır. */
    public Todo create(String title, String description) {
        Todo todo = new Todo(
                todoRepository.nextId(),
                title.trim(),
                description == null ? "" : description.trim(),
                false,
                LocalDateTime.now()
        );
        return todoRepository.save(todo);
    }

    public Todo update(Long id, String title, String description) {
        Todo todo = getById(id);
        todo.setTitle(title.trim());
        todo.setDescription(description == null ? "" : description.trim());
        return todoRepository.save(todo);
    }

    /** Görevin tamamlandı durumunu tersine çevirir. */
    public Todo toggle(Long id) {
        Todo todo = getById(id);
        todo.setCompleted(!todo.isCompleted());
        return todoRepository.save(todo);
    }

    public void delete(Long id) {
        if (!todoRepository.deleteById(id)) {
            throw new TodoNotFoundException(id);
        }
    }
}