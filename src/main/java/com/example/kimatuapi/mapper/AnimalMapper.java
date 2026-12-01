package com.example.kimatuapi.mapper;

import com.example.kimatuapi.dto.Animal;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface AnimalMapper {
    @Select("SELECT id, title, content, created_at FROM animal ORDER BY id")
    List<Animal> findAll();
}
