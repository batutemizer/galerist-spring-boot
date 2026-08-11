package com.batutemizer.galerist.controller;

import com.batutemizer.galerist.dto.DtoAccount;
import com.batutemizer.galerist.dto.DtoAccountIU;
import com.batutemizer.galerist.service.impl.AccountService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("rest/api/account")
public class RestAccountController extends RestBaseController{

    @Autowired
    private AccountService accountService;

    @PostMapping("/save")
    public RootEntitiy<DtoAccount> saveAccount(@Valid @RequestBody DtoAccountIU dtoAccountIU){
        return ok(accountService.saveAccount(dtoAccountIU));
    }

}
