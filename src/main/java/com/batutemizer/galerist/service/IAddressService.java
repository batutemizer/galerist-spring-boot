package com.batutemizer.galerist.service;

import com.batutemizer.galerist.dto.DtoAddress;
import com.batutemizer.galerist.dto.DtoAddressIU;

public interface IAddressService {
        public DtoAddress saveAddress(DtoAddressIU dtoAddressIU);
}
