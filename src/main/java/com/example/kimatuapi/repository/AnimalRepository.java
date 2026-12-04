package com.example.kimatuapi.repository;

import com.example.kimatuapi.dto.Animal;
import com.example.kimatuapi.exception.AnimalNotFoundException;
import com.example.kimatuapi.mapper.AnimalMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AnimalRepository {

    private final AnimalMapper animalMapper;

    public AnimalRepository(AnimalMapper animalMapper) {
        this.animalMapper = animalMapper;
    }

    public List<Animal> findAll() {
        return animalMapper.findAll();
    }

    public void insert(Animal animal) {
        animalMapper.insert(animal);
    }

    public Animal findById(Integer id) {
        return animalMapper.findById(id);
    }

    public boolean delete(Integer id) {
        return animalMapper.delete(id) == 1;
    }

    public Animal update(Animal animal) {
        if (animalMapper.update(animal) == 0) {
            throw new AnimalNotFoundException(animal.getId());
        }

        return animal;
    }
}
