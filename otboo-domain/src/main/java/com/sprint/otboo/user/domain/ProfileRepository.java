package com.sprint.otboo.user.domain;

import com.sprint.otboo.user.domain.vo.UserId;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileRepository extends JpaRepository<Profile, UUID> {

  Optional<Profile> findByUserId(UserId userId);

  List<Profile> findAllByUserIdIn(Collection<UserId> userIds);
}
