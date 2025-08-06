package org.example.walmartinterview.controller;



import org.example.walmartinterview.entity.User;
import org.example.walmartinterview.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/db1")
    public List<User> getUsersFromDb1() {
        System.out.println("Fetching users from DB1...");
        return userService.getAllFromDb1();
    }

    @GetMapping("/db2")
    public List<User> getUsersFromDb2() {
        System.out.println("Fetching users from DB2...");
        return userService.getAllFromDb2();
    }
}

