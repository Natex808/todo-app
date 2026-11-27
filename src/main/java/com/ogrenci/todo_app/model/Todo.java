package com.ogrenci.todo_app.model;

import java.time.LocalDateTime;

/**
 * Model katmanı: Bir yapılacak işi (görevi) temsil eder.
 * Bu sınıfın nesneleri JSON'a çevrilip todos.json dosyasına yazılır.
 */
public class Todo {

    private Long id;                  // Görevin benzersiz numarası
    private String title;             // Başlık, örn. "Raporu bitir"
    private String description;       // Açıklama (isteğe bağlı)
    private boolean completed;        // Tamamlandı mı?
    private LocalDateTime createdAt;  // Oluşturulma zamanı

    // JSON'dan nesne üretilirken kullanılan boş constructor
    public Todo() {
    }

    public Todo(Long id, String title, String description, boolean completed, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.completed = completed;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}