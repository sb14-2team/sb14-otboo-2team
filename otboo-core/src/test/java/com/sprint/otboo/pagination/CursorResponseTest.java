package com.sprint.otboo.pagination;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class CursorResponseTest {

  record Item(UUID id, String createdAt) {}

  private final CursorRequest request =
      new CursorRequest(null, null, 2, "createdAt", SortDirection.DESCENDING);

  private Item item(String createdAt) {
    return new Item(UUID.randomUUID(), createdAt);
  }

  @Test
  void limit보다_많이_조회되면_다음_페이지가_있고_마지막_항목으로_커서를_만든다() {
    // given: limit 2, 3개 조회
    Item a = item("t3");
    Item b = item("t2");
    Item c = item("t1");

    // when
    CursorResponse<Item> response =
        CursorResponse.of(List.of(a, b, c), request, Item::createdAt, Item::id, 10);

    // then
    assertThat(response.data()).containsExactly(a, b);
    assertThat(response.hasNext()).isTrue();
    assertThat(response.nextCursor()).isEqualTo("t2");
    assertThat(response.nextIdAfter()).isEqualTo(b.id());
    assertThat(response.totalCount()).isEqualTo(10);
    assertThat(response.sortBy()).isEqualTo("createdAt");
    assertThat(response.sortDirection()).isEqualTo(SortDirection.DESCENDING);
  }

  @Test
  void limit보다_적게_조회되면_마지막_페이지라_커서가_없다() {
    Item a = item("t1");

    CursorResponse<Item> response =
        CursorResponse.of(List.of(a), request, Item::createdAt, Item::id, 1);

    assertThat(response.data()).containsExactly(a);
    assertThat(response.hasNext()).isFalse();
    assertThat(response.nextCursor()).isNull();
    assertThat(response.nextIdAfter()).isNull();
  }

  @Test
  void 딱_limit만큼_조회되면_다음_페이지가_없다() {
    CursorResponse<Item> response =
        CursorResponse.of(List.of(item("t2"), item("t1")), request, Item::createdAt, Item::id, 2);

    assertThat(response.data()).hasSize(2);
    assertThat(response.hasNext()).isFalse();
  }

  @Test
  void 조회_결과가_없으면_빈_목록이다() {
    CursorResponse<Item> response =
        CursorResponse.of(List.of(), request, Item::createdAt, Item::id, 0);

    assertThat(response.data()).isEmpty();
    assertThat(response.hasNext()).isFalse();
  }

  @Test
  void map은_페이지_정보를_유지하고_내용물만_바꾼다() {
    // given
    Item a = item("t3");
    Item b = item("t2");
    CursorResponse<Item> response =
        CursorResponse.of(List.of(a, b, item("t1")), request, Item::createdAt, Item::id, 5);

    // when
    CursorResponse<UUID> mapped = response.map(Item::id);

    // then
    assertThat(mapped.data()).containsExactly(a.id(), b.id());
    assertThat(mapped.hasNext()).isTrue();
    assertThat(mapped.nextCursor()).isEqualTo("t2");
    assertThat(mapped.nextIdAfter()).isEqualTo(b.id());
    assertThat(mapped.totalCount()).isEqualTo(5);
    assertThat(mapped.sortBy()).isEqualTo("createdAt");
  }

  @Test
  void 넘겨준_목록이_바뀌어도_응답은_바뀌지_않는다() {
    List<Item> list = new ArrayList<>(List.of(item("t1")));
    CursorResponse<Item> response =
        new CursorResponse<>(list, null, null, false, 1, "createdAt", SortDirection.DESCENDING);

    list.clear();

    assertThat(response.data()).hasSize(1);
  }

  @Test
  void data가_null이면_빈_목록으로_만든다() {
    CursorResponse<Item> response =
        new CursorResponse<>(null, null, null, false, 0, "createdAt", SortDirection.DESCENDING);

    assertThat(response.data()).isEmpty();
  }
}
