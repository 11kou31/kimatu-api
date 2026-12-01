package com.example.kimatuapi.controller;

import com.example.kimatuapi.dto.Animal;
import com.example.kimatuapi.service.AnimalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/animals")
public class AnimalController {
    private final AnimalService animalService;

    public AnimalController(AnimalService animalService) {
        this.animalService = animalService;
    }

    @GetMapping
    public ResponseEntity<List<Animal>> findAllAnimals() {
        List<Animal> animals = animalService.getAnimals();
        return ResponseEntity.ok(animals);
    }


}
