package com.socialMedia.users.Dtos;

import com.socialMedia.users.Models.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {

   // private Long id;
    private String username;
    private String email;
    private String bio;
    private String profilePicUrl;
    private LocalDateTime createdAt;



    public static User toEntity(UserDto dto) {
        return User.builder()
//.id(dto.getId())
                .username(dto.getUsername())
                .email(dto.getEmail())
                .bio(dto.getBio())
                .profilePicUrl(dto.getProfilePicUrl())
                .createdAt(dto.getCreatedAt() != null ? dto.getCreatedAt() : LocalDateTime.now())
                .build();
    }

}
