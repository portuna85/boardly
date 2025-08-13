// src/main/java/com/boardly/user/service/UserService.java
package com.boardly.user.service;

import com.boardly.user.domain.User;
import com.boardly.user.infra.UserRepository;
import com.boardly.user.web.view.dto.SignupRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /** 컨트롤러에서 호출 */
    public void signup(SignupRequest req) {
        // 0) 정규화
        String username = req.username() == null ? null : req.username().trim().toLowerCase();
        String email = req.email() == null ? null : req.email().trim().toLowerCase();
        String nickname = req.nickname() == null ? null : req.nickname().trim();

        // 1) 중복 체크
        if (userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("이미 사용 중인 아이디입니다.");
        }
        if (email != null && !email.isBlank() && userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("이미 사용 중인 이메일입니다.");
        }

        // 2) 비밀번호 해싱
        String encodedPw = passwordEncoder.encode(req.password());

        // 3) 저장
        User user = User.create(username, encodedPw, nickname, email);
        userRepository.save(user);
    }
}
