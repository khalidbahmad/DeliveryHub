package com.deliveryhub.auth.authservice.service;

import com.deliveryhub.auth.authservice.config.SecurityConfig;
import com.deliveryhub.auth.authservice.dto.request.LoginRequest;
import com.deliveryhub.auth.authservice.dto.request.RegisterRequest;
import com.deliveryhub.auth.authservice.dto.request.RoleRequest;
import com.deliveryhub.auth.authservice.dto.responce.AuthResponse;
import com.deliveryhub.auth.authservice.entity.RefreshToken;
import com.deliveryhub.auth.authservice.entity.Role;
import com.deliveryhub.auth.authservice.entity.User;
import com.deliveryhub.auth.authservice.repository.UserRepository;
import com.deliveryhub.auth.authservice.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository  userRepository;
    private final RoleRepository  roleRepository;

    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;

    private final PasswordEncoder passwordEncoder;

    public AuthResponse register(RegisterRequest dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered");
        }

        Role role = roleRepository.findByName(dto.getRole().name())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unknown role"));

        User user = new User();
        user.setEmail(dto.getEmail());
        user.setFullName(dto.getFullName());
        user.setPasswordHash(passwordEncoder.encode(dto.getPassword()));

        //user.setPasswordHash(dto.getPassword());
        user.setRole(role);
        System.out.print("userRepository "+userRepository.save(user));
        System.out.println("refreshTokenService "+refreshTokenService.create(user));
        return buildResponse(userRepository.save(user), refreshTokenService.create(user));
    }

    public AuthResponse login(LoginRequest dto) {
        User user = userRepository.findByEmail(dto.getEmail())
                .filter(u -> passwordEncoder.matches(dto.getPassword(), u.getPasswordHash()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Email or password invalid"));

                // .filter(u -> dto.getPassword().equals(u.getPasswordHash()))
        return buildResponse(user, refreshTokenService.create(user));
    }

    private AuthResponse buildResponse(User user, RefreshToken refreshToken) {
        String roleName = user.getRole().getName();

        String accessToken = jwtService.generateAccessToken(
                user.getId(), user.getEmail(), roleName);

        return new AuthResponse(
                accessToken,
                refreshToken.getToken(),
                "Bearer",
                jwtService.getAccessTokenExpirationMs() / 1000,
                new AuthResponse.UserResponse(
                        user.getId(), user.getEmail(), user.getFullName(), roleName)
        );
    }

    public AuthResponse refresh (String oldRefreshToken) {
        boolean isValid = jwtService.isTokenValid(oldRefreshToken);
        if (!isValid) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Refresh token invalid");
        }

        User user = userRepository.findByEmail(jwtService.extractEmail(oldRefreshToken))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid token"));

        return buildResponse(user, refreshTokenService.create(user));
    }

    public Boolean logout(String token){
        boolean isValid = jwtService.isTokenValid(token);
        if (!isValid) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Token invalid");
        }else{
            userRepository.deleteById(jwtService.extractUserId(token));
            return true;
        }

    }

    private AuthResponse.UserResponse toResponse(User u, RefreshTokenService r) {
        r.create(u);
        return new AuthResponse.UserResponse(u.getId(), u.getEmail(), u.getFullName(), u.getRole().getName());
    }

    public Role createRole(RoleRequest request) {
        String roleName = request.getRoleName().name();

        if (roleRepository.findByName(roleName).isPresent()) {
            throw new IllegalStateException("Role already exists: " + roleName);
        }

        Role role = new Role();
        role.setName(roleName);
        return roleRepository.save(role);
    }
}
