package com.sprint.otboo.directmessage.persistence;

import com.sprint.otboo.common.AbstractAttributeConverter;
import com.sprint.otboo.directmessage.domain.vo.MessageContent;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class MessageContentConverter extends AbstractAttributeConverter<MessageContent, String> {
  public MessageContentConverter() {
    super(MessageContent::value, MessageContent::new);
  }
}
