package com.batutemizer.galerist.controller;

import com.batutemizer.galerist.dto.DtoCustomer;
import com.batutemizer.galerist.dto.DtoCustomerIU;
import com.batutemizer.galerist.service.impl.CustomerService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/api/customer")
public class RestCustomerController extends RestBaseController{

    private final CustomerService customerService;

    public RestCustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/save")
    public RootEntitiy<DtoCustomer> saveCustomer(@Valid @RequestBody DtoCustomerIU dtoCustomerIU){
        return ok(customerService.saveCustomer(dtoCustomerIU));
    }

}
