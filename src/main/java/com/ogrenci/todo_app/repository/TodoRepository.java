package com.ogrenci.todo_app.repository;

import com.ogrenci.todo_app.model.Todo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Repository katmanı: Görevleri JSON dosyasına yazar ve oradan okur.
 */
@Repository
public class TodoRepository {

    private final Path dataFile;
    private final JsonMapper jsonMapper;

    public TodoRepository(@Value("${todo.data-file}") String dataFilePath, JsonMapper jsonMapper) {
        this.dataFile = Path.of(dataFilePath);
        this.jsonMapper = jsonMapper;
        createFileIfMissing();
    }

    /** İlk çalıştırmada data klasörünü ve boş bir JSON dizisi ([]) oluşturur. */
    private void createFileIfMissing() {
        try {
            if (dataFile.getParent() != null) {
                Files.createDirectories(dataFile.getParent());
            }
            if (Files.notExists(dataFile)) {
                Files.writeString(dataFile, "[]");
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Veri dosyası oluşturulamadı: " + dataFile, e);
        }
    }

    /** Dosyadaki tüm görevleri okur. */
    public synchronized List<Todo> findAll() {
        try {
            String json = Files.readString(dataFile);
            return jsonMapper.readValue(json, new TypeReference<List<Todo>>() {});
        } catch (IOException e) {
            throw new UncheckedIOException("Veri dosyası okunamadı: " + dataFile, e);
        }
    }

    public synchronized Optional<Todo> findById(Long id) {
        return findAll().stream()
                .filter(todo -> todo.getId().equals(id))
                .findFirst();
    }

    /** Görev yeniyse ekler, aynı id'li görev varsa günceller. */
    public synchronized Todo save(Todo todo) {
        List<Todo> todos = new ArrayList<>(findAll());
        todos.removeIf(t -> t.getId().equals(todo.getId()));
        todos.add(todo);
        todos.sort(Comparator.comparing(Todo::getId));
        writeAll(todos);
        return todo;
    }

    /** Görevi siler; bulunduysa true döner. */
    public synchronized boolean deleteById(Long id) {
        List<Todo> todos = new ArrayList<>(findAll());
        boolean removed = todos.removeIf(t -> t.getId().equals(id));
        if (removed) {
            writeAll(todos);
        }
        return removed;
    }

    /** Yeni görev için id üretir: en büyük id + 1. */
    public synchronized long nextId() {
        return findAll().stream()
                .mapToLong(Todo::getId)
                .max()
                .orElse(0L) + 1;
    }

    /** Listeyi okunaklı JSON olarak dosyaya yazar. */
    private void writeAll(List<Todo> todos) {
        try {
            String json = jsonMapper.writerWithDefaultPrettyPrinter().writeValueAsString(todos);
            Files.writeString(dataFile, json);
        } catch (IOException e) {
            throw new UncheckedIOException("Veri dosyasına yazılamadı: " + dataFile, e);
        }
    }
}