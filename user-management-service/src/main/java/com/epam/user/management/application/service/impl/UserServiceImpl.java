package com.epam.user.management.application.service.impl;

import com.epam.user.management.application.dto.request.EmailRequest;
import com.epam.user.management.application.dto.request.ProfileRequest;
import com.epam.user.management.application.dto.request.LoginRequest;
import com.epam.user.management.application.dto.request.UserRequest;
import com.epam.user.management.application.dto.response.Response;
import com.epam.user.management.application.dto.response.UserResponse;
import com.epam.user.management.application.entity.Otp;
import com.epam.user.management.application.entity.Role;
import com.epam.user.management.application.entity.User;
import com.epam.user.management.application.exception.UserException;
import com.epam.user.management.application.repository.OtpRepository;
import com.epam.user.management.application.repository.RoleRepository;
import com.epam.user.management.application.repository.UserRepository;
import com.epam.user.management.application.service.TokenService;
import com.epam.user.management.application.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final OtpRepository otpRepository;
    private final PasswordEncoder passwordEncoder;
    private final ObjectMapper mapper;
    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;


    @Override
    public Response register(UserRequest userRequest,String roles) {
        User user = mapper.convertValue(userRequest, User.class);
        Otp storedOtp = otpRepository.findByEmail(user.getEmail())
                .orElseThrow(() -> new UserException("Please request OTP before registration", HttpStatus.BAD_REQUEST));

        if (!storedOtp.isVerified()) {
            throw new UserException("Please verify your email before registration", HttpStatus.BAD_REQUEST);
        }

        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));

        List<Role>rolesList=Arrays.stream(roles.split(",")).map(this::getRole).toList();
        user.setRoles(rolesList);
        userRepository.save(user);
        otpRepository.delete(storedOtp);
        return Response.builder()
                .status(HttpStatus.CREATED)
                .message("User registered successfully")
                .build();
    }

    @Override
    public Response updatePassword(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserException("No user found with this email.",HttpStatus.NOT_FOUND));

        Otp storedOtp = otpRepository.findByEmail(user.getEmail())
                .orElseThrow(() -> new UserException("Please request OTP before registration", HttpStatus.BAD_REQUEST));

        if (!storedOtp.isVerified()) {
            throw new UserException("Please verify your email before updating", HttpStatus.BAD_REQUEST);
        }

        user.setPassword(passwordEncoder.encode(password));
        userRepository.save(user);
        otpRepository.delete(storedOtp);
        return Response.builder()
                .status(HttpStatus.OK)
                .message("Password Updated Successfully")
                .build();
    }



    @Override
    public Response deleteUser(Long id) {
         userRepository.deleteById(id);
         return Response.builder()
                 .status(HttpStatus.OK)
                 .message("deleted user with id: "+id).build();
    }

    @Override
    public List<UserResponse> getUsers() {
        Iterable<User> iterable= userRepository.findAll();
        List<User> users=StreamSupport.stream(iterable.spliterator(), false)
                .toList();

        return users.stream().map(user -> mapper.convertValue(user, UserResponse.class))
                .collect(Collectors.toList());
    }

    private Role getRole(String role) {
        if (role.equals("USER")){
            return roleRepository.findByRoleName("USER")
                    .orElseGet(() -> Role.builder().roleName("USER").build());
        }
        else {
            return roleRepository.findByRoleName(role)
                    .orElseGet(()->Role.builder().roleName(role).build());
        }

    }

    public Response login(LoginRequest loginRequest) {
        Authentication authentication= authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getEmail(),loginRequest.getPassword()));
        return Response.builder()
                .status(HttpStatus.OK)
                .message(tokenService.generateToken(authentication))
                .build();
    }

    public Response updateUserDetails(ProfileRequest profileRequest, String email) {
        User existingUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserException("User not found: " + email,HttpStatus.BAD_REQUEST));

        if (profileRequest.getMobile()==null && profileRequest.getUsername()==null){
            throw new UserException("Provide either mobile or username",HttpStatus.BAD_REQUEST);
        }
        Optional.ofNullable(profileRequest.getMobile()).ifPresent(existingUser::setMobile);
        Optional.ofNullable(profileRequest.getUsername()).ifPresent(existingUser::setUsername);
        userRepository.save(existingUser);
        return Response.builder()
                .status(HttpStatus.OK)
                .message("updated successfully")
                .build();
    }

    @Override
    public Response updateEmail(EmailRequest emailRequest,String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserException("No user found with this email.",HttpStatus.NOT_FOUND));

        Otp storedOtp = otpRepository.findByEmail(emailRequest.getEmail())
                .orElseThrow(() -> new UserException("Please request OTP before update", HttpStatus.BAD_REQUEST));

        if (!storedOtp.isVerified()) {
            throw new UserException("Please verify your new email ", HttpStatus.BAD_REQUEST);
        }

        user.setEmail(emailRequest.getEmail());
        userRepository.save(user);
        otpRepository.delete(storedOtp);
        return Response.builder()
                .status(HttpStatus.OK)
                .message("Email Updated Successfully")
                .build();
    }

}