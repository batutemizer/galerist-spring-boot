package com.batutemizer.galerist.service;

import com.batutemizer.galerist.dto.DtoCustomer;
import com.batutemizer.galerist.dto.DtoCustomerIU;

public interface ICustomerService {

    public DtoCustomer saveCustomer(DtoCustomerIU dtoCustomerIU);
}
