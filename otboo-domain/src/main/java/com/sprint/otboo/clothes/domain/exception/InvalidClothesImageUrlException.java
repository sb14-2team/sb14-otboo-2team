package com.sprint.otboo.clothes.domain.exception;

import java.util.HashMap;
import java.util.Map;

public class InvalidClothesImageUrlException extends ClothesException {

    private InvalidClothesImageUrlException(String message, Map<String, Object> details) {
        super(message, null, details);
    }

    public static InvalidClothesImageUrlException blank(String url) {
        Map<String, Object> details = new HashMap<>();
        details.put("url", url);
        return new InvalidClothesImageUrlException("이미지 URL은 비어 있을 수 없습니다.", details);
    }
}
