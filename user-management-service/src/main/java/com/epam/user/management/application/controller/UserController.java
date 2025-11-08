package com.epam.user.management.application.controller;

import com.epam.user.management.application.dto.request.*;
import com.epam.user.management.application.dto.response.Response;
import com.epam.user.management.application.dto.response.UserResponse;
import com.epam.user.management.application.service.TokenService;
import com.epam.user.management.application.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("v1/users")
@RequiredArgsConstructor
public class UserController {

    private final TokenService tokenService;
    private final UserService userService;
    @GetMapping("/test")
    public String test(){
        return "Testing";
    }

    @PostMapping("register")
    @ResponseStatus(HttpStatus.CREATED)
    public Response register(@RequestBody @Valid UserRequest userRequest) {
        return userService.register(userRequest,"USER");
    }

    @PostMapping("/login")
    public Response login(@RequestBody LoginRequest loginRequest) {
        return userService.login(loginRequest);
    }

    @PatchMapping("/update-password")
    public Response updatePassword(@RequestBody @Valid PasswordRequest request) {
       return userService.updatePassword(request.getEmail(), request.getPassword());
    }

    @PatchMapping("update-email")
    public Response updateEmail(@RequestBody EmailRequest emailRequest,@RequestHeader("Authorization") String jwt){
        String email=tokenService.getEmailFromToken(jwt);
        return userService.updateEmail(emailRequest,email);
    }

    @PatchMapping("update-profile")
    public Response updateProfile(@RequestBody @Valid ProfileRequest profileRequest, @RequestHeader("Authorization") String jwt){
        String email=tokenService.getEmailFromToken(jwt);
        return userService.updateUserDetails(profileRequest,email);

    }
    @GetMapping
    @PreAuthorize("hasAuthority('ADMIN')")
    public List<UserResponse> userList(){
        return userService.getUsers();
    }

    @DeleteMapping("{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public Response deleteUser(@PathVariable("id") Long id){
        return userService.deleteUser(id);
    }
}