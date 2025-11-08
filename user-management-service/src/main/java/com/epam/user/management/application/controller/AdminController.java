package com.epam.user.management.application.controller;

import com.epam.user.management.application.dto.request.UserRequest;
import com.epam.user.management.application.dto.response.Response;
import com.epam.user.management.application.repository.RoleRepository;
import com.epam.user.management.application.repository.UserRepository;
import com.epam.user.management.application.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;

    @PostMapping("register")
    public Response registerAdmin(@RequestBody UserRequest user, @RequestParam("type") String type) {
        return  userService.register(user,type);
    }

}
