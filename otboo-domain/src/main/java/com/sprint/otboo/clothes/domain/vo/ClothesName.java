package com.sprint.otboo.clothes.domain.vo;

import com.sprint.otboo.clothes.domain.exception.InvalidClothesNameException;
import org.springframework.util.StringUtils;

public record ClothesName(String name) {

    public ClothesName {
        if (!StringUtils.hasText(name)) {
            throw InvalidClothesNameException.blank(name);
        }
    }

    public static ClothesName from(String name) {
        return new ClothesName(name);
    }
}
