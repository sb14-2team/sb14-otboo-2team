package com.sprint.otboo.clothes.domain.vo;

import com.sprint.otboo.clothes.domain.exception.InvalidAttributeDefinitionNameException;
import org.springframework.util.StringUtils;

public record AttributeDefinitionName(String name) {

    public AttributeDefinitionName {
        if (!StringUtils.hasText(name)) {
            throw InvalidAttributeDefinitionNameException.blank(name);
        }
    }

    public static AttributeDefinitionName from(String name) {
        return new AttributeDefinitionName(name);
    }
}
