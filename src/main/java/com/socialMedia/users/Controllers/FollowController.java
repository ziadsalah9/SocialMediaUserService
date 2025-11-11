package com.socialMedia.users.Controllers;

import com.socialMedia.users.Dtos.FollowDto;
import com.socialMedia.users.Models.Follow;
import com.socialMedia.users.Models.User;
import com.socialMedia.users.Repository.FollowRepository;
import com.socialMedia.users.Repository.UserRepository;
import com.socialMedia.users.Service.FollowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/follow")
public class FollowController {

    @Autowired
    private FollowService followService;

    @PostMapping("/{followerid}/follow/{followingid}")
    public void Follow(@PathVariable Long followerid, @PathVariable Long followingid){

        followService.FollowUser(followerid,followingid);

    }

    @PostMapping ("/{followerid}/unfollow/{followingid}")
    public void UnFollow(@PathVariable Long followerid, @PathVariable Long followingid){
        followService.UnFollow(followerid,followingid);
    }

    @GetMapping("/{userid}/following")
    public List<FollowDto> getFollowing(@PathVariable Long userid){

        var list =followService.GetFollowings(userid);

        return list;
    }

    @GetMapping("/{userid}/followers")
    public List<FollowDto> getFollowers(@PathVariable Long userid){
        var list =followService.GetFollowers(userid);
        return list;
    }



}
