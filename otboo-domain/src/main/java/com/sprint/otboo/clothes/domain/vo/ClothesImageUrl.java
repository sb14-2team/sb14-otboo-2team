package com.sprint.otboo.clothes.domain.vo;

import com.sprint.otboo.clothes.domain.exception.InvalidClothesImageUrlException;
import org.springframework.util.StringUtils;

public record ClothesImageUrl(String imageUrl) {

    public ClothesImageUrl {
        if (!StringUtils.hasText(imageUrl)) {
            throw InvalidClothesImageUrlException.blank(imageUrl);
        }
    }

    public static ClothesImageUrl from(String imageUrl) {
        return new ClothesImageUrl(imageUrl);
    }
}
