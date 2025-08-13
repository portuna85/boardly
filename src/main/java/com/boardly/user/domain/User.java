// src/main/java/com/boardly/user/domain/User.java
package com.boardly.user.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "users")
public class User {

    public enum Role { USER, ADMIN }

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, unique=true, length=50)
    private String username;

    @Column(nullable=false, length=100)
    private String password;

    @Column(nullable=false, length=50)
    private String nickname;

    @Column(unique=true, length=100)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false, length=20)
    private Role role = Role.USER;

    public static User create(String username, String encodedPassword, String nickname, String email) {
        User u = new User();
        u.username = username;
        u.password = encodedPassword;
        u.nickname = nickname;
        u.email = (email == null || email.isBlank()) ? null : email;
        u.role = Role.USER;
        return u;
    }
}
