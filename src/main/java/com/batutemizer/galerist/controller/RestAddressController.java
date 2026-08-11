package com.batutemizer.galerist.controller;

import com.batutemizer.galerist.dto.DtoAddress;
import com.batutemizer.galerist.dto.DtoAddressIU;
import com.batutemizer.galerist.service.impl.AddressService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/api/address")
public class RestAddressController extends RestBaseController{

    private final AddressService addressService;

    public RestAddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    @PostMapping("/save")
    public RootEntitiy<DtoAddress> saveAddress(@Valid @RequestBody DtoAddressIU dtoAddressIU) {
        return ok(addressService.saveAddress(dtoAddressIU));

    }

}


