package com.caominh.identity_service.dto.request;

import com.caominh.identity_service.validateion.DobConstraint;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;
import java.time.LocalDate;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserCreationRequest {
    @Size(min=8, message = "USERNAME_INVALID")
    String username;
    @Size(min=8, max=24, message = "PASSWORD_INVALID")
    String password;
    String firstName;
    String lastName;

    @DobConstraint(min= 18, message = "INVALID_DOB")
    LocalDate dob;
}
