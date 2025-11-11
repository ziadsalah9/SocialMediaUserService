package com.socialMedia.users.Controllers;

import com.socialMedia.users.Dtos.UserDto;
import com.socialMedia.users.Models.User;
import com.socialMedia.users.Repository.UserRepository;
import jakarta.persistence.Access;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {


    @Autowired
    private  UserRepository userRepository;

     @GetMapping("/findAll")
     public List<UserDto> findAll() {

         return userRepository.findAll().stream().map(User::toDTO).toList();
     }

     @GetMapping("/{id}")
    public UserDto findById(@PathVariable Long id){
         return  User.toDTO(userRepository.findById(id).orElseThrow(()->new RuntimeException("user not found ")));
     }
     @PostMapping
    public UserDto save(@RequestBody UserDto user){

         User userr = userRepository.save(UserDto.toEntity(user));
         return User.toDTO(userr);
     }

     @DeleteMapping("{id}")
    public void delete(@PathVariable Long id){
         userRepository.deleteById(id);
     }


}

