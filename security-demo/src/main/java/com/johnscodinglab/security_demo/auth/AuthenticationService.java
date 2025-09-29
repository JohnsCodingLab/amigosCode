package com.johnscodinglab.security_demo.auth;

import com.johnscodinglab.security_demo.enums.Role;
import com.johnscodinglab.security_demo.payload.request.LoginRequest;
import com.johnscodinglab.security_demo.payload.request.RegisterRequest;
import com.johnscodinglab.security_demo.payload.response.LoginResponse;
import com.johnscodinglab.security_demo.security.JwtService;
import com.johnscodinglab.security_demo.user.User;
import com.johnscodinglab.security_demo.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public LoginResponse register(RegisterRequest registerRequest) {
        var user = User.builder()
                .firstname(registerRequest.getFirstname())
                .lastname(registerRequest.getLastname())
                .email(registerRequest.getEmail())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .role(Role.USER)
                .build();

        userRepository.save(user);
        var jwtToken = jwtService.generateJwtToken(user);
        return LoginResponse.builder().token(jwtToken).build();
    }

    public LoginResponse authenticate(LoginRequest authenticationRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        authenticationRequest.getEmail(),
                        authenticationRequest.getPassword()
                )
        );
        var user = userRepository.findByEmail(authenticationRequest.getEmail())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        var jwtToken = jwtService.generateJwtToken(user);
        return LoginResponse.builder().token(jwtToken).build();
    }
}
