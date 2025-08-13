package com.boardly.user.service;

import com.boardly.user.domain.User;
import com.boardly.user.infra.UserRepository;
import com.boardly.user.web.view.dto.SignupRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

class UserServiceTest {

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    private UserService userService;

    @BeforeEach
    void setUp() {
        userRepository = Mockito.mock(UserRepository.class);
        passwordEncoder = Mockito.mock(PasswordEncoder.class);
        userService = new UserService(userRepository, passwordEncoder);
    }

    @Test
    void signup_정상_저장() {
        // given
        SignupRequest req = new SignupRequest("steve", "plainPw", "닉", "a@b.com");
        when(userRepository.existsByUsername("steve")).thenReturn(false);
        when(userRepository.existsByEmail("a@b.com")).thenReturn(false);
        when(passwordEncoder.encode("plainPw")).thenReturn("ENCODED");

        // when
        userService.signup(req);

        // then
        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(userRepository).save(captor.capture());
        User saved = captor.getValue();
        assertThat(saved.getUsername()).isEqualTo("steve");
        assertThat(saved.getPassword()).isEqualTo("ENCODED");
    }

    @Test
    void signup_아이디_중복_예외() {
        SignupRequest req = new SignupRequest("steve", "pw", "닉", "a@b.com");
        when(userRepository.existsByUsername("steve")).thenReturn(true);

        assertThatThrownBy(() -> userService.signup(req))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("아이디");
        verify(userRepository, never()).save(any());
    }

    @Test
    void signup_이메일_중복_예외() {
        SignupRequest req = new SignupRequest("steve", "pw", "닉", "a@b.com");
        when(userRepository.existsByUsername("steve")).thenReturn(false);
        when(userRepository.existsByEmail("a@b.com")).thenReturn(true);

        assertThatThrownBy(() -> userService.signup(req))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("이메일");
        verify(userRepository, never()).save(any());
    }
}
