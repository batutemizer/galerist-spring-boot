package com.batutemizer.galerist.service.impl;

import com.batutemizer.galerist.dto.DtoAddress;
import com.batutemizer.galerist.dto.DtoAddressIU;
import com.batutemizer.galerist.exception.BaseException;
import com.batutemizer.galerist.exception.ErrorMessage;
import com.batutemizer.galerist.exception.MessageType;
import com.batutemizer.galerist.model.Address;
import com.batutemizer.galerist.repository.AddressRepository;
import com.batutemizer.galerist.service.IAddressService;
import org.apache.logging.log4j.message.Message;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class AddressService implements IAddressService {

    private final AddressRepository addressRepository;

    public AddressService(AddressRepository addressRepository) {
        this.addressRepository = addressRepository;
    }

    public Address createAddress(DtoAddressIU dtoAddressIU) {
        Address address = new Address();
        address.setStreet(dtoAddressIU.getStreet());
        address.setCity(dtoAddressIU.getCity());
        address.setNeighborhood(dtoAddressIU.getNeighborhood());
        address.setDistrict(dtoAddressIU.getDistrict());
        address.setCreateTime(new Date());
        return address;
    }

    @Override
    public DtoAddress saveAddress(DtoAddressIU dtoAddressIU) {
        Address savedAddress = addressRepository.save(createAddress(dtoAddressIU));
        DtoAddress dtoAddress = new DtoAddress();
        dtoAddress.setId(savedAddress.getId());
        dtoAddress.setStreet(savedAddress.getStreet());
        dtoAddress.setCity(savedAddress.getCity());
        dtoAddress.setNeighborhood(savedAddress.getNeighborhood());
        dtoAddress.setDistrict(savedAddress.getDistrict());
        dtoAddress.setCreateTime(savedAddress.getCreateTime());
        return dtoAddress;
    }
}
