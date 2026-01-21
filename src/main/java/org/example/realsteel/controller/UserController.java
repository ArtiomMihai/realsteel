package org.example.realsteel.controller;

import lombok.RequiredArgsConstructor;
import org.example.realsteel.entity.User;
import org.example.realsteel.service.UserService;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.registerUser(user);
    }
}
