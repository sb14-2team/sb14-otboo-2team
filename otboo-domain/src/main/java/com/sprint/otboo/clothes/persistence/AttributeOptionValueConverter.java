package com.sprint.otboo.clothes.persistence;

import com.sprint.otboo.clothes.domain.vo.AttributeOptionValue;
import com.sprint.otboo.common.AbstractAttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class AttributeOptionValueConverter
        extends AbstractAttributeConverter<AttributeOptionValue, String> {

    public AttributeOptionValueConverter() {
        super(AttributeOptionValue::value, AttributeOptionValue::new);
    }
}
