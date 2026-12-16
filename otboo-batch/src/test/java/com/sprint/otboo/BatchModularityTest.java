package com.sprint.otboo;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

public class BatchModularityTest {

  @Test
  void verifyModuleDependencies() {
    ApplicationModules.of(OtbooBatchApplication.class).verify();
  }
}
