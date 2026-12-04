package com.example.kimatuapi.service;

import com.example.kimatuapi.dto.Animal;
import com.example.kimatuapi.exception.AnimalArgumentNotValidException;
import com.example.kimatuapi.exception.AnimalNotFoundException;
import com.example.kimatuapi.repository.AnimalRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AnimalService {

    private final AnimalRepository animalRepository;

    public AnimalService(AnimalRepository animalRepository) {
        this.animalRepository = animalRepository;
    }

    public List<Animal> findAll() {
        return animalRepository.findAll();
    }

    public void insert(Animal animal) {
        animalRepository.insert(animal);
    }

    public Animal findById(Integer id) {
        Animal animal = animalRepository.findById(id);

        if (animal == null) {
            throw new AnimalNotFoundException(id);
        }

        return animal;
    }

    public boolean delete(Integer id) {
        if (!animalRepository.delete(id)) {
            throw new AnimalNotFoundException(id);
        }

        return true;
    }

    @Transactional
    public Animal update(Animal animal, Integer id) {

        if (animal.getTitle() == null || animal.getTitle().isEmpty()) {
            throw new AnimalArgumentNotValidException("title is empty");
        }

        Animal targetAnimal = animalRepository.findById(id);

        if (targetAnimal == null) {
            throw new AnimalNotFoundException(id);
        }

        animal.setId(id);

        return animalRepository.update(animal);
    }
}
