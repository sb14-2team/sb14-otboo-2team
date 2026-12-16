package com.sprint.otboo;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

class ApiModularityTest {

  @Test
  void verifyModuleDependencies() {
    ApplicationModules.of(OtbooApiApplication.class).verify();
  }
}
