package com.sprint.otboo.pagination;

import java.util.UUID;

public record CursorRequest(
    String cursor, UUID idAfter, int limit, String sortBy, SortDirection sortDirection) {

  public CursorRequest {
    if (limit <= 0) {
      throw new IllegalArgumentException("limit은 1 이상이어야 합니다.");
    }
    if (sortBy == null || sortBy.isBlank()) {
      throw new IllegalArgumentException("sortBy는 필수입니다.");
    }
    if (sortDirection == null) {
      throw new IllegalArgumentException("sortDirection은 필수입니다.");
    }
  }

  public boolean isFirstPage() {
    return cursor == null || cursor.isBlank() || idAfter == null;
  }

  public int fetchSize() {
    return limit + 1;
  }
}
