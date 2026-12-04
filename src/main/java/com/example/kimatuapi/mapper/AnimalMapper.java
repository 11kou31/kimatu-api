package com.example.kimatuapi.mapper;

import com.example.kimatuapi.dto.Animal;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface AnimalMapper {
    @Select("SELECT id, title, content, created_at FROM animal ORDER BY id")
    List<Animal> findAll();

    @Insert("INSERT INTO animal (title, content) VALUES (#{title}, #{content})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Animal animal);

    @Select("SELECT id, title, content, created_at FROM animal WHERE id = #{id}")
    Animal findById(Integer id);

    @Delete("DELETE FROM animal WHERE id = #{id}")
    int delete(Integer id);

    @Update("UPDATE animal SET title = #{title}, content = #{content} WHERE id = #{id}")
    int update(Animal animal);
}
