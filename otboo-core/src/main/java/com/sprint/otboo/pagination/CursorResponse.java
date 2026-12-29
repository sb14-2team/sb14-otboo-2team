package com.sprint.otboo.pagination;

import java.util.List;
import java.util.UUID;
import java.util.function.Function;

public record CursorResponse<T>(
    List<T> data,
    String nextCursor,
    UUID nextIdAfter,
    boolean hasNext,
    long totalCount,
    String sortBy,
    SortDirection sortDirection) {

  public CursorResponse {
    data = data == null ? List.of() : List.copyOf(data);
  }

  public static <T> CursorResponse<T> of(
      List<T> fetched,
      CursorRequest request,
      Function<T, String> cursorOf,
      Function<T, UUID> idOf,
      long totalCount) {
    int limit = request.limit();
    boolean hasNext = fetched.size() > limit;
    List<T> page = hasNext ? fetched.subList(0, limit) : fetched;

    if (!hasNext) {
      return new CursorResponse<>(
          page, null, null, false, totalCount, request.sortBy(), request.sortDirection());
    }

    T last = page.get(page.size() - 1);
    return new CursorResponse<>(
        page,
        cursorOf.apply(last),
        idOf.apply(last),
        true,
        totalCount,
        request.sortBy(),
        request.sortDirection());
  }

  public <R> CursorResponse<R> map(Function<? super T, ? extends R> mapper) {
    List<R> mapped = data.stream().<R>map(mapper).toList();
    return new CursorResponse<>(
        mapped, nextCursor, nextIdAfter, hasNext, totalCount, sortBy, sortDirection);
  }
}
