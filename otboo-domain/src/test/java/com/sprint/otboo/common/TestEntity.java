package com.sprint.otboo.common;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@Getter
public class TestEntity extends BaseUpdatableEntity {

  private String name;

  public TestEntity(String name) {
    this.name = name;
  }

  public void changeName(String name) {
    this.name = name;
  }
}
