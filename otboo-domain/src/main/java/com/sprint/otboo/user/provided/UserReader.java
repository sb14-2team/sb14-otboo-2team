package com.sprint.otboo.user.provided;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public interface UserReader {

  /** 사용자 ID별 요약 정보를 한 번에 조회한다. 존재하지 않는 사용자는 결과에서 제외된다. */
  Map<UUID, UserSummary> findSummaries(Collection<UUID> userIds);

  /** 잠긴 계정을 포함한 모든 사용자의 ID를 조회한다. */
  List<UUID> findAllIds();
}
