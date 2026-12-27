package com.sprint.otboo.weather.domain.vo;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public record Grid(
    @Column(name = "grid_x", nullable = false) int x,
    @Column(name = "grid_y", nullable = false) int y) {}
