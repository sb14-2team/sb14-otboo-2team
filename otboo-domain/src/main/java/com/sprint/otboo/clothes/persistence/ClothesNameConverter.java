package com.sprint.otboo.clothes.persistence;

import com.sprint.otboo.clothes.domain.vo.ClothesName;
import com.sprint.otboo.common.AbstractAttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class ClothesNameConverter extends AbstractAttributeConverter<ClothesName, String> {

    public ClothesNameConverter() {
        super(ClothesName::name, ClothesName::new);
    }
}
