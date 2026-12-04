
package com.example.kimatuapi.controller;

import com.example.kimatuapi.dto.Animal;
import com.example.kimatuapi.service.AnimalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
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
        List<Animal> animals = animalService.findAll();

        return ResponseEntity.ok(animals);
    }

    @PostMapping
    public ResponseEntity<Animal> createAnimal(
            @RequestBody Animal animal,
            UriComponentsBuilder uriBuilder) {

        animalService.insert(animal);

        URI location = uriBuilder.path("/api/animals/{id}")
                .buildAndExpand(animal.getId())
                .toUri();

        return ResponseEntity.created(location).body(animal);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Animal> findById(@PathVariable Integer id) {
        Animal animal = animalService.findById(id);

        return ResponseEntity.ok(animal);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        animalService.delete(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Animal> update(
            @PathVariable Integer id,
            @RequestBody Animal animal) {

        animalService.update(animal, id);

        return ResponseEntity.ok(animal);
    }
}
