package com.sprint.otboo.user.persistence;

import com.sprint.otboo.common.AbstractAttributeConverter;
import com.sprint.otboo.user.domain.vo.TemperatureSensitivity;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class TemperatureSensitivityConverter
    extends AbstractAttributeConverter<TemperatureSensitivity, Integer> {

  public TemperatureSensitivityConverter() {
    super(TemperatureSensitivity::value, TemperatureSensitivity::new);
  }
}
