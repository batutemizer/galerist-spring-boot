package com.batutemizer.galerist.service;

import com.batutemizer.galerist.dto.DtoAccount;
import com.batutemizer.galerist.dto.DtoAccountIU;

public interface IAccountService {
    public DtoAccount saveAccount(DtoAccountIU dtoAccountIU);
}
