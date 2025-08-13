// src/main/java/com/boardly/user/infra/UserRepository.java
package com.boardly.user.infra;

import com.boardly.user.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}
