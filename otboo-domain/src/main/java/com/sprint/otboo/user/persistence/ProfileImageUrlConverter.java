package com.sprint.otboo.user.persistence;

import com.sprint.otboo.common.AbstractAttributeConverter;
import com.sprint.otboo.user.domain.vo.ProfileImageUrl;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class ProfileImageUrlConverter extends AbstractAttributeConverter<ProfileImageUrl, String> {

  public ProfileImageUrlConverter() {
    super(ProfileImageUrl::value, ProfileImageUrl::new);
  }
}
