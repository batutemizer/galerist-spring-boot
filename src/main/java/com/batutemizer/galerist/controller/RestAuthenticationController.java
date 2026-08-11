package com.batutemizer.galerist.controller;

import com.batutemizer.galerist.dto.*;
import com.batutemizer.galerist.service.IAuthenticationService;
import com.batutemizer.galerist.service.impl.AuthenticationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RestAuthenticationController extends RestBaseController {

        private final IAuthenticationService authenticationService;

    public RestAuthenticationController(IAuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping("/register")
        public  RootEntitiy<DtoUser> register(@Valid @RequestBody AuthRequest request){
            return ok(authenticationService.register(request));
        }
    @PostMapping("/authenticate")
    public RootEntitiy<AuthResponse> authenticate(@Valid @RequestBody AuthRequest input){
          return ok(authenticationService.authentication(input));
    }

    @PostMapping("/refreshToken")
    public RootEntitiy<RefreshTokenResponse> refreshToken(@Valid @RequestBody RefreshTokenRequest input){
        return ok(authenticationService.refreshToken(input));
    }

}
