package com.sprint.otboo.clothes.domain.exception;

import java.util.HashMap;
import java.util.Map;

public class InvalidAttributeDefinitionNameException extends ClothesException {

    private InvalidAttributeDefinitionNameException(String message, Map<String, Object> details) {
        super(message, null, details);
    }

    public static InvalidAttributeDefinitionNameException blank(String name) {
        Map<String, Object> details = new HashMap<>();
        details.put("name", name);
        return new InvalidAttributeDefinitionNameException("속성 정의 이름은 비어 있을 수 없습니다.", details);
    }
}
