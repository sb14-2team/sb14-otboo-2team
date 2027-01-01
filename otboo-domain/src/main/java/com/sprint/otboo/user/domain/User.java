package com.sprint.otboo.user.domain;

import com.sprint.otboo.common.BaseUpdatableEntity;
import com.sprint.otboo.user.domain.vo.AccountLock;
import com.sprint.otboo.user.domain.vo.Email;
import com.sprint.otboo.user.domain.vo.EncodedPassword;
import com.sprint.otboo.user.domain.vo.UserName;
import com.sprint.otboo.user.provided.Role;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.util.Objects;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(
    name = "users",
    uniqueConstraints = @UniqueConstraint(name = "uk_users_email", columnNames = "email"))
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User extends BaseUpdatableEntity {

  private Email email;

  @Column(name = "name", nullable = false)
  private UserName name;

  @Column(name = "password", nullable = false)
  private EncodedPassword password;

  @Enumerated(EnumType.STRING)
  @Column(name = "role", nullable = false, length = 20)
  private Role role;

  @Column(name = "locked", nullable = false)
  private AccountLock accountLock;

  private User(Email email, UserName name, EncodedPassword password, Role role) {
    this.email = Objects.requireNonNull(email, "이메일은 필수입니다.");
    this.name = Objects.requireNonNull(name, "이름은 필수입니다.");
    this.password = Objects.requireNonNull(password, "비밀번호는 필수입니다.");
    this.role = Objects.requireNonNull(role, "권한은 필수입니다.");
    this.accountLock = AccountLock.unlocked();
  }

  public static User create(Email email, UserName name, EncodedPassword password) {
    return new User(email, name, password, Role.USER);
  }

  public static User createAdmin(Email email, UserName name, EncodedPassword password) {
    return new User(email, name, password, Role.ADMIN);
  }

  public void changeName(UserName name) {
    this.name = Objects.requireNonNull(name, "이름은 필수입니다.");
  }

  public void changePassword(EncodedPassword password) {
    this.password = Objects.requireNonNull(password, "비밀번호는 필수입니다.");
  }

  public void changeRole(Role role) {
    this.role = Objects.requireNonNull(role, "권한은 필수입니다.");
  }

  public boolean isLocked() {
    return accountLock.value();
  }

  public void lock() {
    this.accountLock = AccountLock.locked();
  }

  public void unlock() {
    this.accountLock = AccountLock.unlocked();
  }
}
