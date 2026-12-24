package com.sprint.otboo.notification.persistence;

import com.sprint.otboo.common.AbstractAttributeConverter;
import com.sprint.otboo.notification.domain.vo.Title;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class TitleConverter extends AbstractAttributeConverter<Title, String> {

  public TitleConverter() {
    super(Title::value, Title::new);
  }
}
