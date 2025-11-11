package com.socialMedia.users.Dtos;

import com.socialMedia.users.Models.Follow;
import com.socialMedia.users.Models.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FollowDto {
    private Long id;
    private Long followerId;
    private String followerUsername;
    private Long followingId;
    private String followingUsername;
    private LocalDateTime createdAt;


    public static Follow toEntity(FollowDto dto, User follower, User following) {
        return Follow.builder()
                .id(dto.getId())
                .follower(follower)
                .following(following)
                .createdAt(dto.getCreatedAt() != null ? dto.getCreatedAt() : LocalDateTime.now())
                .build();
    }

}
