package com.sprint.otboo.clothes.application.provided;

import java.util.List;
import java.util.UUID;

public record ClothesInfo(UUID clothesId,
                          String name,
                          String imageUrl,
                          ClothesTypeInfo type,
                          List<AttributeDefinitionInfo> attributes) {

    public static ClothesInfo of(UUID clothesId,
                                 String name,
                                 String imageUrl,
                                 ClothesTypeInfo type,
                                 List<AttributeDefinitionInfo> attributes) {
        return new ClothesInfo(clothesId, name, imageUrl, type, attributes);
    }
}
