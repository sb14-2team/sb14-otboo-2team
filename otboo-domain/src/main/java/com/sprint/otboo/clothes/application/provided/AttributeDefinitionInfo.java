package com.sprint.otboo.clothes.application.provided;

import java.util.Set;
import java.util.UUID;

public record AttributeDefinitionInfo(UUID definitionId,
                                      String definitionName,
                                      Set<String> selectableValues,
                                      String value) {

    public static AttributeDefinitionInfo of(UUID definitionId,
                                             String definitionName,
                                             Set<String> selectableValues,
                                             String value) {
        return new AttributeDefinitionInfo(definitionId, definitionName, selectableValues, value);
    }
}
