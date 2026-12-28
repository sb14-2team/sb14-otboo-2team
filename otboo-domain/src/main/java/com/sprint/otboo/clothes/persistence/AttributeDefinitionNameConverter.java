package com.sprint.otboo.clothes.persistence;

import com.sprint.otboo.clothes.domain.vo.AttributeDefinitionName;
import com.sprint.otboo.common.AbstractAttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class AttributeDefinitionNameConverter
        extends AbstractAttributeConverter<AttributeDefinitionName, String> {

    public AttributeDefinitionNameConverter() {
        super(AttributeDefinitionName::name, AttributeDefinitionName::new);
    }
}
