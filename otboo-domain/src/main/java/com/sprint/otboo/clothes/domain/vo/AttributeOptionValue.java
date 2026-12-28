package com.sprint.otboo.clothes.domain.vo;

import com.sprint.otboo.clothes.domain.exception.InvalidAttributeOptionValueException;
import org.springframework.util.StringUtils;

public record AttributeOptionValue(String value) {

    public AttributeOptionValue {
        if (!StringUtils.hasText(value)) {
            throw InvalidAttributeOptionValueException.blank(value);
        }
    }

    public static AttributeOptionValue from(String value) {
        return new AttributeOptionValue(value);
    }
}
