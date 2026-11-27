package com.ogrenci.todo_app.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * İstemciden gelen veriyi taşır ve doğrulama kurallarını içerir.
 * (Validation bağımlılığı burada kullanılıyor.)
 */
public record TodoRequest(
        @NotBlank(message = "Başlık boş olamaz")
        @Size(max = 100, message = "Başlık en fazla 100 karakter olabilir")
        String title,

        @Size(max = 500, message = "Açıklama en fazla 500 karakter olabilir")
        String description
) {
}