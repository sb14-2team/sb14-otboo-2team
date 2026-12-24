package com.sprint.otboo.notification.persistence;

import com.sprint.otboo.common.AbstractAttributeConverter;
import com.sprint.otboo.notification.domain.vo.Content;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class ContentConverter extends AbstractAttributeConverter<Content, String> {

  public ContentConverter() {
    super(Content::value, Content::new);
  }
}
