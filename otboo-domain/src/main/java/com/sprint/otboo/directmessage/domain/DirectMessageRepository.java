package com.sprint.otboo.directmessage.domain;

import com.sprint.otboo.directmessage.domain.vo.DmKey;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DirectMessageRepository extends JpaRepository<DirectMessage, UUID> {
  List<DirectMessage> findByDmKeyOrderByCreatedAtDescIdDesc(DmKey dmKey, Limit limit);
}
