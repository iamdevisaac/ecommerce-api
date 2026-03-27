package com.tajiriecommerce.store.controllers;

import com.tajiriecommerce.store.dtos.UserDto;
import com.tajiriecommerce.store.mappers.UserMapper;
import com.tajiriecommerce.store.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@AllArgsConstructor
@RequestMapping("/users")
public class UserController {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    @GetMapping
    public List<UserDto> getAllUsers(){
        var users = userRepository.findAll();
        List<UserDto> realUsers = users.stream()
                .map(userMapper::toDto)
                .toList();
        return realUsers;
    }

//    public List<UserDto> getAllUsersStream(){
//        var users = userRepository.findAll();
//        List<UserDto> fetchedUsers = users.stream()
//                .map(u-> new UserDto ( u.getId(),u.getName(),u.getEmail()))
//                .collect(Collectors.toList());
//        Map<String, List<UserDto>> groupedUsers = fetchedUsers.stream()
//                .collect(Collectors.groupingBy(UserDto::getName));
//        return groupedUsers;
//    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable Long id){
//        var user = userRepository.findById(id)
//                .map(userMapper::toDto)
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
        var user = userRepository.findById(id).orElse(null);
        if(user==null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(userMapper.toDto(user));
    }
}

//Streaming to return users example, using map()
//public List<UserDto> getAllUsers() {
//    return userRepository.findAll()
//            .stream()
//            .map(user -> new UserDto(
//                    user.getId(),
//                    user.getName(),
//                    user.getEmail()
//            ))
//            .collect(Collectors.toList());
//}
