package com.example.kimatuapi.repository;

import com.example.kimatuapi.dto.Animal;
import com.example.kimatuapi.mapper.AnimalMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AnimalRepository {
    private final AnimalMapper animalMapper;

    public AnimalRepository(AnimalMapper animalMapper){
        this.animalMapper = animalMapper;
    }

    public List<Animal> findAll(){
        return animalMapper.findAll();
    }
}
