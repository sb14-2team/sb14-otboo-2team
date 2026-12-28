package com.sprint.otboo.clothes.application.provided;

import java.util.List;
import java.util.Set;
import java.util.UUID;

public interface ClothesReader {

    default List<ClothesInfo> getAllById(UUID clothesId) {
        return List.of(
                ClothesInfo.of(
                        UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "string",
                        "string",
                        ClothesTypeInfo.TOP,
                        List.of(
                                AttributeDefinitionInfo.of(
                                        UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                                        "string",
                                        Set.of("string"),
                                        "string"))));
    }
}
