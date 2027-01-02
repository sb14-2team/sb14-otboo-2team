package com.sprint.otboo.directmessage.persistence;

import com.sprint.otboo.common.AbstractAttributeConverter;
import com.sprint.otboo.directmessage.domain.vo.DmKey;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class DmKeyConverter extends AbstractAttributeConverter<DmKey, String> {
  public DmKeyConverter() {
    super(DmKey::value, DmKey::new);
  }
}
