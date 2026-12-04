package com.example.kimatuapi.exception;

public class AnimalNotFoundException extends RuntimeException {

    public AnimalNotFoundException(Integer id) {
        super("指定された動物のIDが見つかりません：" + id);
    }
}
