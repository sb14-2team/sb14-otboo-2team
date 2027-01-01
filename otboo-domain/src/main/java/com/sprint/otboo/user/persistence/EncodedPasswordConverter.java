package com.sprint.otboo.user.persistence;

import com.sprint.otboo.common.AbstractAttributeConverter;
import com.sprint.otboo.user.domain.vo.EncodedPassword;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class EncodedPasswordConverter extends AbstractAttributeConverter<EncodedPassword, String> {

  public EncodedPasswordConverter() {
    super(EncodedPassword::value, EncodedPassword::new);
  }
}
