package com.batutemizer.galerist.service.impl;

import com.batutemizer.galerist.dto.DtoAccount;
import com.batutemizer.galerist.dto.DtoAccountIU;
import com.batutemizer.galerist.enums.CurrencyType;
import com.batutemizer.galerist.model.Account;
import com.batutemizer.galerist.repository.AccountRepository;
import com.batutemizer.galerist.service.IAccountService;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class AccountService implements IAccountService {

    private final AccountRepository accountRepository;
    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }


    public Account createAccount(DtoAccountIU dtoAccountIU) {
        Account account = new Account();
        account.setAccountNo(dtoAccountIU.getAccountNo());
        account.setIban(dtoAccountIU.getIban());
        account.setAmount(dtoAccountIU.getAmount());
        account.setCreateTime(new Date());
        CurrencyType currencyType = dtoAccountIU.getCurrencyType();
        account.setCurrencyType(currencyType);
        return account;
    }

    @Override
    public DtoAccount saveAccount(DtoAccountIU dtoAccountIU) {
        Account savedAccount = accountRepository.save(createAccount(dtoAccountIU));
        DtoAccount dtoAccount = new DtoAccount();
        dtoAccount.setId(savedAccount.getId());
        dtoAccount.setAccountNo(savedAccount.getAccountNo());
        dtoAccount.setIban(savedAccount.getIban());
        dtoAccount.setAmount(savedAccount.getAmount());
        dtoAccount.setCurrencyType(savedAccount.getCurrencyType());
        dtoAccount.setCreateTime(savedAccount.getCreateTime());
        return dtoAccount;
    }
}
