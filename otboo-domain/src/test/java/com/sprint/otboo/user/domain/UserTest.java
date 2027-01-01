package com.sprint.otboo.user.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.sprint.otboo.user.domain.vo.Email;
import com.sprint.otboo.user.domain.vo.EncodedPassword;
import com.sprint.otboo.user.domain.vo.UserName;
import com.sprint.otboo.user.provided.Role;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class UserTest {

  private final Email email = Email.of("woody@otboo.io");
  private final UserName name = UserName.of("우디");
  private final EncodedPassword password = EncodedPassword.of("encoded");

  @Nested
  @DisplayName("생성")
  class Create {

    @Test
    @DisplayName("가입한 사용자는 USER 권한이고 잠겨 있지 않다")
    void create() {
      // when
      User user = User.create(email, name, password);

      // then
      assertThat(user.getEmail()).isEqualTo(email);
      assertThat(user.getName()).isEqualTo(name);
      assertThat(user.getPassword()).isEqualTo(password);
      assertThat(user.getRole()).isEqualTo(Role.USER);
      assertThat(user.isLocked()).isFalse();
    }

    @Test
    @DisplayName("어드민 계정은 ADMIN 권한으로 만들어진다")
    void createAdmin() {
      // when
      User admin = User.createAdmin(email, name, password);

      // then
      assertThat(admin.getRole()).isEqualTo(Role.ADMIN);
    }

    @Test
    @DisplayName("이메일은 필수다")
    void withoutEmail() {
      // when & then
      assertThatThrownBy(() -> User.create(null, name, password))
          .isInstanceOf(NullPointerException.class);
    }

    @Test
    @DisplayName("이름은 필수다")
    void withoutName() {
      // when & then
      assertThatThrownBy(() -> User.create(email, null, password))
          .isInstanceOf(NullPointerException.class);
    }

    @Test
    @DisplayName("비밀번호는 필수다")
    void withoutPassword() {
      // when & then
      assertThatThrownBy(() -> User.create(email, name, null))
          .isInstanceOf(NullPointerException.class);
    }
  }

  @Nested
  @DisplayName("정보 변경")
  class Change {

    private final User user = User.create(email, name, password);

    @Test
    @DisplayName("이름을 변경한다")
    void changeName() {
      // given
      UserName newName = UserName.of("버즈");

      // when
      user.changeName(newName);

      // then
      assertThat(user.getName()).isEqualTo(newName);
    }

    @Test
    @DisplayName("비밀번호를 변경한다")
    void changePassword() {
      // given
      EncodedPassword newPassword = EncodedPassword.of("newEncoded");

      // when
      user.changePassword(newPassword);

      // then
      assertThat(user.getPassword()).isEqualTo(newPassword);
    }

    @Test
    @DisplayName("권한을 변경한다")
    void changeRole() {
      // when
      user.changeRole(Role.ADMIN);

      // then
      assertThat(user.getRole()).isEqualTo(Role.ADMIN);
    }
  }

  @Nested
  @DisplayName("계정 잠금")
  class Lock {

    private final User user = User.create(email, name, password);

    @Test
    @DisplayName("계정을 잠근다")
    void lock() {
      // when
      user.lock();

      // then
      assertThat(user.isLocked()).isTrue();
    }

    @Test
    @DisplayName("잠긴 계정을 해제한다")
    void unlock() {
      // given
      user.lock();

      // when
      user.unlock();

      // then
      assertThat(user.isLocked()).isFalse();
    }
  }
}
