package com.sprint.otboo.user.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.querydsl.jpa.impl.JPAQueryFactory;
import com.sprint.otboo.config.JpaAuditingConfig;
import com.sprint.otboo.config.QueryDslConfig;
import com.sprint.otboo.user.domain.vo.Email;
import com.sprint.otboo.user.domain.vo.EncodedPassword;
import com.sprint.otboo.user.domain.vo.Location;
import com.sprint.otboo.user.domain.vo.TemperatureSensitivity;
import com.sprint.otboo.user.domain.vo.UserId;
import com.sprint.otboo.user.domain.vo.UserName;
import com.sprint.otboo.user.provided.Gender;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;

@DataJpaTest
@Import({JpaAuditingConfig.class, QueryDslConfig.class})
class UserPersistenceTest {

  @Autowired private UserRepository userRepository;
  @Autowired private ProfileRepository profileRepository;
  @Autowired private JPAQueryFactory queryFactory;
  @Autowired private EntityManager em;

  @Test
  @DisplayName("이메일로 사용자를 조회한다")
  void findByEmail() {
    // given
    User saved = userRepository.saveAndFlush(user("woody@otboo.io"));
    em.clear();

    // when
    Optional<User> found = userRepository.findByEmail(Email.of("WOODY@otboo.io"));

    // then
    assertThat(found).get().extracting(User::getId).isEqualTo(saved.getId());
  }

  @Test
  @DisplayName("이메일이 이미 사용 중인지 확인한다")
  void existsByEmail() {
    // given
    userRepository.saveAndFlush(user("woody@otboo.io"));

    // when
    boolean used = userRepository.existsByEmail(Email.of("woody@otboo.io"));
    boolean unused = userRepository.existsByEmail(Email.of("buzz@otboo.io"));

    // then
    assertThat(used).isTrue();
    assertThat(unused).isFalse();
  }

  @Test
  @DisplayName("사용자의 값 객체를 저장하고 그대로 조회한다")
  void saveUser() {
    // given
    User user = user("woody@otboo.io");
    user.lock();
    userRepository.saveAndFlush(user);
    em.clear();

    // when
    User found = userRepository.findById(user.getId()).orElseThrow();

    // then
    assertThat(found.getName()).isEqualTo(UserName.of("이름"));
    assertThat(found.getPassword()).isEqualTo(EncodedPassword.of("encoded"));
    assertThat(found.isLocked()).isTrue();
  }

  @Test
  @DisplayName("같은 이메일은 중복 저장할 수 없다")
  void duplicateEmail() {
    // given
    userRepository.saveAndFlush(user("woody@otboo.io"));

    // when & then
    assertThatThrownBy(() -> userRepository.saveAndFlush(user("woody@otboo.io")))
        .isInstanceOf(DataIntegrityViolationException.class);
  }

  @Test
  @DisplayName("QueryDSL로 이메일을 부분 검색하고 정렬한다")
  void searchByEmail() {
    // given
    userRepository.saveAllAndFlush(
        List.of(user("woody@otboo.io"), user("buzz@otboo.io"), user("rex@other.io")));

    // when
    List<String> emails =
        queryFactory
            .select(QUser.user.email.value)
            .from(QUser.user)
            .where(QUser.user.email.value.contains("otboo"))
            .orderBy(QUser.user.email.value.asc())
            .fetch();

    // then
    assertThat(emails).containsExactly("buzz@otboo.io", "woody@otboo.io");
  }

  @Test
  @DisplayName("프로필의 위치 정보를 저장하고 조회한다")
  void profileWithLocation() {
    // given
    UserId userId = UserId.of(userRepository.save(user("woody@otboo.io")).getId());
    Location location = new Location(37.5, 127.0, 60, 127, List.of("서울특별시", "강남구"));
    Profile profile = Profile.create(userId);
    profile.update(
        Gender.OTHER, LocalDate.of(1995, 11, 22), location, TemperatureSensitivity.of(4));
    profileRepository.saveAndFlush(profile);
    em.clear();

    // when
    Profile found = profileRepository.findByUserId(userId).orElseThrow();

    // then
    assertThat(found.getLocation()).isEqualTo(location);
    assertThat(found.getGender()).isEqualTo(Gender.OTHER);
    assertThat(found.getBirthDate()).isEqualTo(LocalDate.of(1995, 11, 22));
    assertThat(found.getTemperatureSensitivity()).isEqualTo(TemperatureSensitivity.of(4));
  }

  @Test
  @DisplayName("위치를 설정하지 않은 프로필은 위치가 null로 조회된다")
  void profileWithoutLocation() {
    // given
    UserId userId = UserId.of(userRepository.save(user("woody@otboo.io")).getId());
    profileRepository.saveAndFlush(Profile.create(userId));
    em.clear();

    // when
    Profile found = profileRepository.findByUserId(userId).orElseThrow();

    // then
    assertThat(found.getLocation()).isNull();
  }

  private User user(String email) {
    return User.create(Email.of(email), UserName.of("이름"), EncodedPassword.of("encoded"));
  }
}
