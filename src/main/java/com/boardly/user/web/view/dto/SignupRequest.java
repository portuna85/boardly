// src/main/java/com/boardly/user/web/view/dto/SignupRequest.java
package com.boardly.user.web.view.dto;

public record SignupRequest(String username, String password, String nickname, String email) {}
