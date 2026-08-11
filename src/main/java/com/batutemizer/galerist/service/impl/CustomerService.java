package com.batutemizer.galerist.service.impl;

import com.batutemizer.galerist.dto.DtoAccount;
import com.batutemizer.galerist.dto.DtoAddress;
import com.batutemizer.galerist.dto.DtoCustomer;
import com.batutemizer.galerist.dto.DtoCustomerIU;
import com.batutemizer.galerist.model.Account;
import com.batutemizer.galerist.model.Address;
import com.batutemizer.galerist.model.Customer;
import com.batutemizer.galerist.repository.AccountRepository;
import com.batutemizer.galerist.repository.AddressRepository;
import com.batutemizer.galerist.repository.CustomerRepository;
import com.batutemizer.galerist.service.ICustomerService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class CustomerService implements ICustomerService {

    private final CustomerRepository customerRepository;
    private final AddressRepository addressRepository;
    private final AccountRepository accountRepository;

    public CustomerService(CustomerRepository customerRepository, AddressRepository addressRepository, AccountRepository accountRepository) {
        this.customerRepository = customerRepository;
        this.addressRepository = addressRepository;
        this.accountRepository = accountRepository;
    }

    public Customer createCustomer(DtoCustomerIU dtoCustomerIU){
        Customer customer = new Customer();

        customer.setFirstName(dtoCustomerIU.getFirstName());
        customer.setLastName(dtoCustomerIU.getLastName());
        customer.setCreateTime(new Date());
        customer.setTckn(dtoCustomerIU.getTckn());
        customer.setDateOfBirth(dtoCustomerIU.getDateOfBirth());
        Address address = addressRepository.getReferenceById(dtoCustomerIU.getAddressId());
        address.setCreateTime(new Date());
        customer.setAddress(address);
        Account account = accountRepository.getReferenceById(dtoCustomerIU.getAccountId());
        account.setCreateTime(new Date());
        customer.setAccount(account);
        return customer;
    }


    @Override
    public DtoCustomer saveCustomer(DtoCustomerIU dtoCustomerIU) {

        Customer savedCustomer = customerRepository.save(createCustomer(dtoCustomerIU));

        DtoCustomer dtoCustomer = new DtoCustomer();
        dtoCustomer.setId(savedCustomer.getId());
        dtoCustomer.setFirstName(savedCustomer.getFirstName());
        dtoCustomer.setLastName(savedCustomer.getLastName());
        dtoCustomer.setTckn(savedCustomer.getTckn());
        dtoCustomer.setDateOfBirth(savedCustomer.getDateOfBirth());

        DtoAddress dtoAddress = new DtoAddress();
        dtoAddress.setId(savedCustomer.getAddress().getId());
        dtoAddress.setCity(savedCustomer.getAddress().getCity());
        dtoAddress.setStreet(savedCustomer.getAddress().getStreet());
        dtoAddress.setDistrict(savedCustomer.getAddress().getDistrict());
        dtoAddress.setNeighborhood(savedCustomer.getAddress().getNeighborhood());

        dtoCustomer.setAddress(dtoAddress);

        DtoAccount dtoAccount = new DtoAccount();
        BeanUtils.copyProperties(savedCustomer.getAccount(), dtoAccount);
        dtoCustomer.setAccount(dtoAccount);

        return dtoCustomer;


    }
}
