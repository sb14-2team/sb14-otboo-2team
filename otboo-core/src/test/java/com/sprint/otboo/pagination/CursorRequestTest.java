package com.sprint.otboo.pagination;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.UUID;
import org.junit.jupiter.api.Test;

class CursorRequestTest {

  @Test
  void 커서가_없으면_첫_페이지다() {
    CursorRequest request =
        new CursorRequest(null, null, 10, "createdAt", SortDirection.DESCENDING);

    assertThat(request.isFirstPage()).isTrue();
  }

  @Test
  void 커서와_idAfter가_있으면_다음_페이지다() {
    CursorRequest request =
        new CursorRequest(
            "2026-12-29T05:11:02Z", UUID.randomUUID(), 10, "createdAt", SortDirection.DESCENDING);

    assertThat(request.isFirstPage()).isFalse();
  }

  @Test
  void 커서만_있고_idAfter가_없으면_첫_페이지로_본다() {
    CursorRequest request =
        new CursorRequest("2026-12-29T05:11:02Z", null, 10, "createdAt", SortDirection.DESCENDING);

    assertThat(request.isFirstPage()).isTrue();
  }

  @Test
  void 조회_개수는_limit보다_하나_많다() {
    CursorRequest request =
        new CursorRequest(null, null, 10, "createdAt", SortDirection.DESCENDING);

    assertThat(request.fetchSize()).isEqualTo(11);
  }

  @Test
  void limit이_0이면_예외가_발생한다() {
    assertThatThrownBy(
            () -> new CursorRequest(null, null, 0, "createdAt", SortDirection.DESCENDING))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  void limit이_음수면_예외가_발생한다() {
    assertThatThrownBy(
            () -> new CursorRequest(null, null, -1, "createdAt", SortDirection.DESCENDING))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  void sortBy가_비어있으면_예외가_발생한다() {
    assertThatThrownBy(() -> new CursorRequest(null, null, 10, " ", SortDirection.DESCENDING))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  void sortDirection이_없으면_예외가_발생한다() {
    assertThatThrownBy(() -> new CursorRequest(null, null, 10, "createdAt", null))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  void sortBy가_null이면_예외가_발생한다() {
    assertThatThrownBy(() -> new CursorRequest(null, null, 10, null, SortDirection.DESCENDING))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  void 커서가_빈_문자열이면_첫_페이지로_본다() {
    CursorRequest request =
        new CursorRequest(" ", UUID.randomUUID(), 10, "createdAt", SortDirection.DESCENDING);

    assertThat(request.isFirstPage()).isTrue();
  }
}
