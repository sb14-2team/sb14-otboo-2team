package com.sprint.otboo.directmessage.domain.vo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.UUID;
import org.junit.jupiter.api.Test;

public class DmKeyTest {
  private final UUID small = UUID.fromString("11111111-1111-1111-1111-111111111111");
  private final UUID large = UUID.fromString("ffffffff-ffff-ffff-ffff-ffffffffffff");

  @Test
  void 작은_ID가_앞에_온다() {
    assertThat(DmKey.of(large, small).value()).isEqualTo(small + "_" + large);
  }

  @Test
  void 순서를_바꿔도_같은_키가_나온다() {
    assertThat(DmKey.of(small, large)).isEqualTo(DmKey.of(large, small));
  }

  @Test
  void 사용자_ID가_없으면_만들_수_없다() {
    assertThatThrownBy(() -> DmKey.of(null, large)).isInstanceOf(IllegalArgumentException.class);
  }
}
