package com.socialMedia.users.Service;

import com.socialMedia.users.Dtos.FollowDto;
import com.socialMedia.users.Dtos.UserDto;
import com.socialMedia.users.Models.Follow;
import com.socialMedia.users.Models.User;
import com.socialMedia.users.Repository.FollowRepository;
import com.socialMedia.users.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FollowService {

    @Autowired
    private FollowRepository followRepository;

    @Autowired
    private UserRepository userRepository;


    public FollowDto FollowUser(long followerid, long followingid) {
        User follower = userRepository.findById(followerid).orElseThrow();
        User following = userRepository.findById(followingid).orElseThrow();

        if(followRepository.findByFollowerAndFollowing(follower,following).isPresent()){

            throw new RuntimeException("Already following this user");

        }
        Follow follow = FollowDto.toEntity(new FollowDto(), follower, following);
        Follow saved = followRepository.save(follow);

        // ارجع DTO بعد الحفظ
        return Follow.toDto(saved);


    }

    public void UnFollow(long followerid, long followingid) {

        User follower = userRepository.findById(followerid).orElseThrow();
        User following = userRepository.findById(followingid).orElseThrow();

        Follow follow = followRepository.findByFollowerAndFollowing(follower, following)
                .orElseThrow(() -> new RuntimeException("Not following this user"));
        followRepository.delete(follow);
    }

    public List<FollowDto> GetFollowers(long followerid) {
        User user = userRepository.findById(followerid).orElseThrow();

        return followRepository.findByFollowing(user).stream().map(Follow::toDto).toList();

    }
    public List<FollowDto> GetFollowings(long followingId){

        User user = userRepository.findById(followingId).orElseThrow();
        return followRepository.findByFollower(user)
                .stream()
                .map(Follow::toDto)
                .toList();

    }






}
