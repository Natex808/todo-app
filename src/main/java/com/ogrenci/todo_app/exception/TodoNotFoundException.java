package com.ogrenci.todo_app.exception;

/** İstenen id'ye sahip görev bulunamadığında fırlatılır. */
public class TodoNotFoundException extends RuntimeException {

    public TodoNotFoundException(Long id) {
        super("Görev bulunamadı: id=" + id);
    }
}