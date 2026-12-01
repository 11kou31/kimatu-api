package com.example.kimatuapi.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class Animal {
    private long id;
    private String title;
    private String content;
    private LocalDate createdAt;
}
