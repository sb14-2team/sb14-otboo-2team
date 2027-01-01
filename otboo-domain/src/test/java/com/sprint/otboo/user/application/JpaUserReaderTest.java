package com.sprint.otboo.user.application;

import static org.assertj.core.api.Assertions.assertThat;

import com.sprint.otboo.config.JpaAuditingConfig;
import com.sprint.otboo.user.domain.Profile;
import com.sprint.otboo.user.domain.ProfileRepository;
import com.sprint.otboo.user.domain.User;
import com.sprint.otboo.user.domain.UserRepository;
import com.sprint.otboo.user.domain.vo.Email;
import com.sprint.otboo.user.domain.vo.EncodedPassword;
import com.sprint.otboo.user.domain.vo.ProfileImageUrl;
import com.sprint.otboo.user.domain.vo.UserId;
import com.sprint.otboo.user.domain.vo.UserName;
import com.sprint.otboo.user.provided.UserReader;
import com.sprint.otboo.user.provided.UserSummary;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;

@DataJpaTest
@Import({JpaAuditingConfig.class, JpaUserReader.class})
class JpaUserReaderTest {

  @Autowired private UserReader userReader;
  @Autowired private UserRepository userRepository;
  @Autowired private ProfileRepository profileRepository;

  @Test
  @DisplayName("요약 정보를 ID별로 조회하고 없는 사용자는 제외한다")
  void findSummaries() {
    // given
    UUID woodyId = save("woody@otboo.io", "우디");
    UUID buzzId = save("buzz@otboo.io", "버즈");
    save("rex@otboo.io", "렉스");
    Profile profile = Profile.create(UserId.of(woodyId));
    profile.changeProfileImage(ProfileImageUrl.of("https://example.com/woody.png"));
    profileRepository.saveAndFlush(profile);

    // when
    Map<UUID, UserSummary> summaries =
        userReader.findSummaries(List.of(woodyId, buzzId, UUID.randomUUID()));

    // then
    assertThat(summaries)
        .hasSize(2)
        .containsEntry(woodyId, new UserSummary(woodyId, "우디", "https://example.com/woody.png"))
        .containsEntry(buzzId, new UserSummary(buzzId, "버즈", null));
  }

  @Test
  @DisplayName("조회할 ID가 없으면 빈 결과를 반환한다")
  void findSummariesWithEmptyIds() {
    // when
    Map<UUID, UserSummary> summaries = userReader.findSummaries(List.of());

    // then
    assertThat(summaries).isEmpty();
  }

  @Test
  @DisplayName("모든 사용자의 ID를 조회한다")
  void findAllIds() {
    // given
    UUID woodyId = save("woody@otboo.io", "우디");
    UUID buzzId = save("buzz@otboo.io", "버즈");

    // when
    List<UUID> ids = userReader.findAllIds();

    // then
    assertThat(ids).containsExactlyInAnyOrder(woodyId, buzzId);
  }

  private UUID save(String email, String name) {
    return userRepository
        .saveAndFlush(
            User.create(Email.of(email), UserName.of(name), EncodedPassword.of("encoded")))
        .getId();
  }
}
