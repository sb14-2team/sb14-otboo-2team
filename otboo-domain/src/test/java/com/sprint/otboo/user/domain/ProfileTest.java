package com.sprint.otboo.user.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.sprint.otboo.user.domain.vo.Location;
import com.sprint.otboo.user.domain.vo.ProfileImageUrl;
import com.sprint.otboo.user.domain.vo.TemperatureSensitivity;
import com.sprint.otboo.user.domain.vo.UserId;
import com.sprint.otboo.user.provided.Gender;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class ProfileTest {

  private final UserId userId = UserId.of(UUID.randomUUID());

  @Nested
  @DisplayName("생성")
  class Create {

    @Test
    @DisplayName("새 프로필은 온도 민감도만 기본값 3을 가진다")
    void create() {
      // when
      Profile profile = Profile.create(userId);

      // then
      assertThat(profile.getUserId()).isEqualTo(userId);
      assertThat(profile.getTemperatureSensitivity()).isEqualTo(TemperatureSensitivity.of(3));
      assertThat(profile.getGender()).isNull();
      assertThat(profile.getBirthDate()).isNull();
      assertThat(profile.getLocation()).isNull();
      assertThat(profile.getProfileImageUrl()).isNull();
    }

    @Test
    @DisplayName("사용자 없이 프로필을 만들 수 없다")
    void withoutUser() {
      // when & then
      assertThatThrownBy(() -> Profile.create(null)).isInstanceOf(NullPointerException.class);
    }
  }

  @Nested
  @DisplayName("정보 수정")
  class Update {

    private final Profile profile = Profile.create(userId);
    private final LocalDate birthDate = LocalDate.of(1995, 11, 22);
    private final Location location = new Location(37.5, 127.0, 60, 127, List.of("서울특별시"));
    private final TemperatureSensitivity sensitivity = TemperatureSensitivity.of(5);

    @Test
    @DisplayName("전달한 항목을 모두 수정한다")
    void update() {
      // when
      profile.update(Gender.MALE, birthDate, location, sensitivity);

      // then
      assertThat(profile.getGender()).isEqualTo(Gender.MALE);
      assertThat(profile.getBirthDate()).isEqualTo(birthDate);
      assertThat(profile.getLocation()).isEqualTo(location);
      assertThat(profile.getTemperatureSensitivity()).isEqualTo(sensitivity);
    }

    @Test
    @DisplayName("null로 전달한 항목은 기존 값을 유지한다")
    void updateWithNull() {
      // given
      profile.update(Gender.MALE, birthDate, location, sensitivity);

      // when
      profile.update(null, null, null, null);

      // then
      assertThat(profile.getGender()).isEqualTo(Gender.MALE);
      assertThat(profile.getBirthDate()).isEqualTo(birthDate);
      assertThat(profile.getLocation()).isEqualTo(location);
      assertThat(profile.getTemperatureSensitivity()).isEqualTo(sensitivity);
    }
  }

  @Nested
  @DisplayName("프로필 이미지 변경")
  class ChangeProfileImage {

    private final Profile profile = Profile.create(userId);
    private final ProfileImageUrl imageUrl = ProfileImageUrl.of("https://example.com/woody.png");

    @Test
    @DisplayName("프로필 이미지를 변경한다")
    void change() {
      // when
      profile.changeProfileImage(imageUrl);

      // then
      assertThat(profile.getProfileImageUrl()).isEqualTo(imageUrl);
    }

    @Test
    @DisplayName("null을 전달하면 프로필 이미지를 제거한다")
    void remove() {
      // given
      profile.changeProfileImage(imageUrl);

      // when
      profile.changeProfileImage(null);

      // then
      assertThat(profile.getProfileImageUrl()).isNull();
    }
  }
}
