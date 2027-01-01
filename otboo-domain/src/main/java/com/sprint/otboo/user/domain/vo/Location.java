package com.sprint.otboo.user.domain.vo;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.util.List;
import java.util.Objects;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

/** 위도·경도와 그로부터 계산한 기상청 격자 좌표, 행정 구역 이름. */
@Embeddable
public record Location(
    @Column(name = "latitude") Double latitude,
    @Column(name = "longitude") Double longitude,
    @Column(name = "grid_x") Integer gridX,
    @Column(name = "grid_y") Integer gridY,
    @JdbcTypeCode(SqlTypes.JSON) @Column(name = "location_names", columnDefinition = "json")
        List<String> locationNames) {

  public Location {
    Objects.requireNonNull(latitude, "위도는 필수입니다.");
    Objects.requireNonNull(longitude, "경도는 필수입니다.");
    Objects.requireNonNull(gridX, "격자 x 좌표는 필수입니다.");
    Objects.requireNonNull(gridY, "격자 y 좌표는 필수입니다.");
    if (!(latitude >= -90 && latitude <= 90)) {
      throw new IllegalArgumentException("위도는 -90 이상 90 이하여야 합니다.");
    }
    if (!(longitude >= -180 && longitude <= 180)) {
      throw new IllegalArgumentException("경도는 -180 이상 180 이하여야 합니다.");
    }
    locationNames = locationNames == null ? List.of() : List.copyOf(locationNames);
  }
}
