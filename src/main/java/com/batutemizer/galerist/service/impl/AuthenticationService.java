package com.batutemizer.galerist.service.impl;

import com.batutemizer.galerist.dto.*;
import com.batutemizer.galerist.exception.BaseException;
import com.batutemizer.galerist.exception.ErrorMessage;
import com.batutemizer.galerist.exception.MessageType;
import com.batutemizer.galerist.jwt.JwtService;
import com.batutemizer.galerist.model.RefreshToken;
import com.batutemizer.galerist.model.User;
import com.batutemizer.galerist.repository.RefreshTokenRepository;
import com.batutemizer.galerist.repository.UserRepository;
import com.batutemizer.galerist.service.IAuthenticationService;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;

@Service
public class AuthenticationService implements IAuthenticationService {

    private final UserRepository userRepository;
    private final AuthenticationProvider authenticationProvider;
    private final JwtService jwtService;
    private final RefreshTokenRepository refreshTokenRepository;

    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public AuthenticationService(UserRepository userRepository, AuthenticationProvider authenticationProvider, JwtService jwtService, RefreshTokenRepository refreshTokenRepository, BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.userRepository = userRepository;
        this.authenticationProvider = authenticationProvider;
        this.jwtService = jwtService;
        this.refreshTokenRepository = refreshTokenRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    private User createUser(AuthRequest input) {
        User user = new User();
        user.setCreateTime(new Date());
        user.setUsername(input.getUsername());
        user.setPassword(bCryptPasswordEncoder.encode(input.getPassword()));
        return user;
    }

    @Override
    public DtoUser register(AuthRequest input) {
        User savedUser = userRepository.save(createUser(input));
        DtoUser dtoUser = new DtoUser();
        dtoUser.setId(savedUser.getId());
        dtoUser.setCreateTime(new Date());
        dtoUser.setUsername(savedUser.getUsername());
        dtoUser.setPassword(savedUser.getPassword());
        return dtoUser;
    }

    private RefreshToken createRefreshToken(User user) {
        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setCreateTime(new Date());
        refreshToken.setExpiredDate(new Date(System.currentTimeMillis()+ 1000*60*60*4));
        refreshToken.setRefreshToken(UUID.randomUUID().toString());
        refreshToken.setUser(user);
        return refreshToken;
    }

    @Override
    public AuthResponse authentication(AuthRequest input) {
        try {

            UsernamePasswordAuthenticationToken  authentication = new UsernamePasswordAuthenticationToken(input.getUsername(), input.getPassword());
            authenticationProvider.authenticate(authentication);

            Optional<User> usernn = userRepository.findByUsername(input.getUsername());
            User user = usernn.get();

            String accessToken = jwtService.generateToken(user);
            RefreshToken savedRefreshToken = refreshTokenRepository.save(createRefreshToken(user));

            return new AuthResponse(accessToken, savedRefreshToken.getRefreshToken());


        } catch (Exception e) {
            throw new BaseException(new ErrorMessage(e.getMessage(), MessageType.USERNAME_OR_PASSWORD_INVALID));
        }

    }

    public boolean isExpired(RefreshToken refreshToken) {
        Date expiredDate = refreshToken.getExpiredDate();
        return expiredDate.before(new Date());
    }

    @Override
    public RefreshTokenResponse refreshToken(RefreshTokenRequest input) {
        Optional<RefreshToken> byRefreshToken = refreshTokenRepository.findByRefreshToken(input.getRefreshToken());
        if (byRefreshToken.isEmpty()) {
            throw new BaseException(new ErrorMessage(input.getRefreshToken(), MessageType.REFRESH_TOKEN_NOT_FOUND));
        }
        RefreshToken refreshToken = byRefreshToken.get();
        if (isExpired(refreshToken)) {
            throw new BaseException(new ErrorMessage(refreshToken.getRefreshToken(), MessageType.REFRESH_TOKEN_EXPIRED));
        }

        User user = refreshToken.getUser();
        String accessToken = jwtService.generateToken(user);
        RefreshToken savedRefrehToken = refreshTokenRepository.save(createRefreshToken(user));

        return new RefreshTokenResponse(accessToken, savedRefrehToken.getRefreshToken());
    }
}
