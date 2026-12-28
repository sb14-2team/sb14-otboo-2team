package com.sprint.otboo.clothes.domain.exception;

import java.util.HashMap;
import java.util.Map;

public class InvalidAttributeOptionValueException extends ClothesException {

    private InvalidAttributeOptionValueException(String message, Map<String, Object> details) {
        super(message, null, details);
    }

    public static InvalidAttributeOptionValueException blank(String value) {
        Map<String, Object> details = new HashMap<>();
        details.put("value", value);
        return new InvalidAttributeOptionValueException("속성 옵션 값은 비어 있을 수 없습니다.", details);
    }
}
