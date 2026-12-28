package com.sprint.otboo.clothes.domain.exception;

import com.sprint.otboo.common.DomainException;
import java.util.Map;
import lombok.Getter;

@Getter
public abstract class ClothesException extends DomainException {

  protected ClothesException(String message, Throwable cause, Map<String, Object> details) {
    super(message, cause, details);
  }
}
