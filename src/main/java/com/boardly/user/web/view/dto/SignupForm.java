// src/main/java/com/boardly/user/web/view/dto/SignupForm.java
package com.boardly.user.web.view.dto;

import jakarta.validation.constraints.*;

public class SignupForm {
    @NotBlank @Size(min = 4, max = 20)
    private String username;

    @NotBlank @Size(min = 8, max = 64)
    private String password;

    @NotBlank @Size(min = 2, max = 20)
    private String nickname;

    @Email @Size(max = 100)
    private String email;

    // getters/setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
