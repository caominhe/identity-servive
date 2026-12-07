package com.caominh.identity_service.dto.response;

import com.caominh.identity_service.entity.Role;
import jakarta.persistence.ManyToMany;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.util.Set;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserResponse {
        String id;
        String username;
        String firstName;
        String lastName;
        LocalDate dob;

        @ManyToMany
        Set<Role> roles;
}
