package com.socialMedia.users.Models;

import com.socialMedia.users.Dtos.UserDto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
@Builder

public class User {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private   long id;
    private String username;
    private   String email;
    private String bio;
    private String profilePicUrl;

    private LocalDateTime createdAt;



    @OneToMany(mappedBy = "follower")
    private Set<Follow> following = new HashSet<>();

    @OneToMany(mappedBy = "following")
    private Set<Follow> followers = new HashSet<>();

    public static UserDto toDTO(User user) {
        return UserDto.builder()
            //    .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .bio(user.getBio())
                .profilePicUrl(user.getProfilePicUrl())
                .createdAt(user.getCreatedAt())
                .build();
    }


}
