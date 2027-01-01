package com.sprint.otboo.user.domain;

import com.sprint.otboo.common.BaseUpdatableEntity;
import com.sprint.otboo.user.domain.vo.Location;
import com.sprint.otboo.user.domain.vo.ProfileImageUrl;
import com.sprint.otboo.user.domain.vo.TemperatureSensitivity;
import com.sprint.otboo.user.domain.vo.UserId;
import com.sprint.otboo.user.provided.Gender;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.time.LocalDate;
import java.util.Objects;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/** 사용자의 부가 정보. 이름은 {@link User}가 관리한다. */
@Entity
@Table(
    name = "profiles",
    uniqueConstraints = @UniqueConstraint(name = "uk_profiles_user_id", columnNames = "user_id"))
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Profile extends BaseUpdatableEntity {

  @Column(name = "user_id", nullable = false, updatable = false)
  private UserId userId;

  @Enumerated(EnumType.STRING)
  @Column(name = "gender", length = 20)
  private Gender gender;

  @Column(name = "birth_date")
  private LocalDate birthDate;

  private Location location;

  @Column(name = "temperature_sensitivity", nullable = false)
  private TemperatureSensitivity temperatureSensitivity;

  @Column(name = "profile_image_url", length = 2048)
  private ProfileImageUrl profileImageUrl;

  private Profile(UserId userId) {
    this.userId = Objects.requireNonNull(userId, "사용자는 필수입니다.");
    this.temperatureSensitivity = TemperatureSensitivity.defaultValue();
  }

  public static Profile create(UserId userId) {
    return new Profile(userId);
  }

  /** null로 전달된 항목은 기존 값을 유지한다. */
  public void update(
      Gender gender,
      LocalDate birthDate,
      Location location,
      TemperatureSensitivity temperatureSensitivity) {
    if (temperatureSensitivity != null) {
      this.temperatureSensitivity = temperatureSensitivity;
    }
    if (gender != null) {
      this.gender = gender;
    }
    if (birthDate != null) {
      this.birthDate = birthDate;
    }
    if (location != null) {
      this.location = location;
    }
  }

  /** null을 전달하면 프로필 이미지를 제거한다. */
  public void changeProfileImage(ProfileImageUrl profileImageUrl) {
    this.profileImageUrl = profileImageUrl;
  }
}
