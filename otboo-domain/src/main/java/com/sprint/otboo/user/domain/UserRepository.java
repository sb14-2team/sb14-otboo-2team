package com.sprint.otboo.user.domain;

import com.sprint.otboo.user.domain.vo.Email;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface UserRepository extends JpaRepository<User, UUID> {

  Optional<User> findByEmail(Email email);

  boolean existsByEmail(Email email);

  @Query("select u.id from User u")
  List<UUID> findAllIds();
}
