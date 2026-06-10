package com.mes.factorybrain.auth;

import com.mes.factorybrain.entity.User;
import com.mes.factorybrain.mapper.UserMapper;
import com.mes.factorybrain.security.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final UserDetailsService userDetailsService;
    private final UserMapper userMapper;

    @Value("${app.jwt.expiration}")
    private long jwtExpiration;

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );
        User user = (User) userDetailsService.loadUserByUsername(request.getUsername());
        String jwtToken = jwtUtils.generateToken(user);
        String refreshToken = jwtUtils.generateRefreshToken(user);
        return AuthResponse.builder()
                .accessToken(jwtToken)
                .refreshToken(refreshToken)
                .expiresIn(jwtExpiration / 1000)
                .user(userMapper.toDto(user))
                .build();
    }

    public AuthResponse refresh(RefreshRequest request) {
        String username = jwtUtils.extractUsername(request.getRefreshToken());
        User user = (User) userDetailsService.loadUserByUsername(username);
        if (jwtUtils.isTokenValid(request.getRefreshToken(), user)) {
            String accessToken = jwtUtils.generateToken(user);
            return AuthResponse.builder()
                    .accessToken(accessToken)
                    .refreshToken(request.getRefreshToken())
                    .expiresIn(jwtExpiration / 1000)
                    .user(userMapper.toDto(user))
                    .build();
        }
        throw new RuntimeException("Invalid refresh token");
    }
}
