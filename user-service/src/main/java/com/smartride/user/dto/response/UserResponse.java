package com.smartride.user.dto.response;

import com.smartride.user.enums.UserRole;
import com.smartride.user.enums.UserStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserResponse {

    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private String mobileNumber;

    private UserRole role;

    private UserStatus status;
}