package com.sprint.otboo.weather.domain.vo;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public record Grid(
    @Column(name = "grid_x", nullable = false) int x,
    @Column(name = "grid_y", nullable = false) int y) {

  private static final double EARTH_RADIUS_KM = 6371.00877;
  private static final double GRID_SIZE_KM = 5.0;
  private static final double STANDARD_LATITUDE_1 = Math.toRadians(30.0);
  private static final double STANDARD_LATITUDE_2 = Math.toRadians(60.0);
  private static final double ORIGIN_LATITUDE = Math.toRadians(38.0);
  private static final double ORIGIN_LONGITUDE = Math.toRadians(126.0);
  private static final int ORIGIN_X = 43;
  private static final int ORIGIN_Y = 136;

  private static final int MAX_X = 149;
  private static final int MAX_Y = 253;

  private static final double CONE =
      Math.log(Math.cos(STANDARD_LATITUDE_1) / Math.cos(STANDARD_LATITUDE_2))
          / Math.log(tanOf(STANDARD_LATITUDE_2) / tanOf(STANDARD_LATITUDE_1));
  private static final double SCALE =
      (EARTH_RADIUS_KM / GRID_SIZE_KM)
          * Math.pow(tanOf(STANDARD_LATITUDE_1), CONE)
          * Math.cos(STANDARD_LATITUDE_1)
          / CONE;
  private static final double ORIGIN_DISTANCE = distanceFromPole(ORIGIN_LATITUDE);

  public Grid {
    if (x < 1 || x > MAX_X || y < 1 || y > MAX_Y) {
      throw new IllegalArgumentException("기상청 예보 범위를 벗어난 위치입니다. x=" + x + ", y=" + y);
    }
  }

  public static Grid from(double latitude, double longitude) {
    double distance = distanceFromPole(Math.toRadians(latitude));
    double angle = (Math.toRadians(longitude) - ORIGIN_LONGITUDE) * CONE;

    int x = (int) Math.floor(distance * Math.sin(angle) + ORIGIN_X + 0.5);
    int y = (int) Math.floor(ORIGIN_DISTANCE - distance * Math.cos(angle) + ORIGIN_Y + 0.5);
    return new Grid(x, y);
  }

  private static double distanceFromPole(double latitude) {
    return SCALE / Math.pow(tanOf(latitude), CONE);
  }

  private static double tanOf(double latitude) {
    return Math.tan(Math.PI / 4 + latitude / 2);
  }
}
