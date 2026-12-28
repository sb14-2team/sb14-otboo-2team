package com.sprint.otboo.clothes.persistence;

import com.sprint.otboo.clothes.domain.vo.ClothesImageUrl;
import com.sprint.otboo.common.AbstractAttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class ClothesImageUrlConverter extends AbstractAttributeConverter<ClothesImageUrl, String> {

    public ClothesImageUrlConverter() {
        super(ClothesImageUrl::imageUrl, ClothesImageUrl::new);
    }
}
