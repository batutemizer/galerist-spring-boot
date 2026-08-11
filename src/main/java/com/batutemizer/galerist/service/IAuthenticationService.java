package com.batutemizer.galerist.service;

import com.batutemizer.galerist.dto.*;

public interface IAuthenticationService {

    public DtoUser register(AuthRequest input);
    public AuthResponse authentication(AuthRequest input);
    public RefreshTokenResponse refreshToken(RefreshTokenRequest input);
}
