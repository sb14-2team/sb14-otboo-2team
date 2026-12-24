package com.sprint.otboo.feed.persistence;

import com.sprint.otboo.common.AbstractAttributeConverter;
import com.sprint.otboo.feed.domain.vo.WeatherId;
import jakarta.persistence.Converter;
import java.util.UUID;

@Converter(autoApply = true)
public class WeatherIdConverter extends AbstractAttributeConverter<WeatherId, UUID> {

  public WeatherIdConverter() {
    super(WeatherId::value, WeatherId::new);
  }
}
