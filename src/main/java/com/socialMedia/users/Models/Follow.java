package com.socialMedia.users.Models;

import com.socialMedia.users.Dtos.FollowDto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "follows")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Follow {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "follower_id")
    private User follower;


    // الشخص اللي بيتابعوه
    @ManyToOne
    @JoinColumn(name = "following_id")
    private User following;

    private LocalDateTime createdAt = LocalDateTime.now();


    public static FollowDto toDto(Follow follow) {
        return FollowDto.builder()
                .id(follow.getId())
                .followerId(follow.getFollower().getId())
                .followerUsername(follow.getFollower().getUsername())
                .followingId(follow.getFollowing().getId())
                .followingUsername(follow.getFollowing().getUsername())
                .createdAt(follow.getCreatedAt())
                .build();
    }
}
