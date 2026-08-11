package com.batutemizer.galerist.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import org.springframework.stereotype.Service;

@Getter
@Service

public class AuthRequest {
    @NotEmpty
    private String username;
    @NotEmpty
    private String password;
}
