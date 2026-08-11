package com.batutemizer.galerist.service.impl;

import com.batutemizer.galerist.dto.*;
import com.batutemizer.galerist.enums.CarStatusType;
import com.batutemizer.galerist.exception.BaseException;
import com.batutemizer.galerist.exception.ErrorMessage;
import com.batutemizer.galerist.exception.MessageType;
import com.batutemizer.galerist.model.Car;
import com.batutemizer.galerist.model.Customer;
import com.batutemizer.galerist.model.Gallerist;
import com.batutemizer.galerist.model.SaledCar;
import com.batutemizer.galerist.repository.CarRepository;
import com.batutemizer.galerist.repository.CustomerRepository;
import com.batutemizer.galerist.repository.GalleristRepository;
import com.batutemizer.galerist.repository.SaledCarRepository;
import com.batutemizer.galerist.service.ICurrenctRatesService;
import com.batutemizer.galerist.service.ISaledCarService;
import com.batutemizer.galerist.utils.DateUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.Optional;

@Service
public class SaledCarService implements ISaledCarService {

    private final CustomerRepository customerRepository;
    private final GalleristRepository galleristRepository;
    private final CarRepository carRepository;
    private final ICurrenctRatesService currenctRatesService;
    private final SaledCarRepository saledCarRepository;

    public SaledCarService(
            CustomerRepository customerRepository,
            GalleristRepository galleristRepository,
            CarRepository carRepository,
            ICurrenctRatesService currenctRatesService,
            SaledCarRepository saledCarRepository) {

        this.customerRepository = customerRepository;
        this.galleristRepository = galleristRepository;
        this.carRepository = carRepository;
        this.currenctRatesService = currenctRatesService;
        this.saledCarRepository = saledCarRepository;
    }

    public BigDecimal convertCustomerAmountToUSD(Customer customer) {

        CurrencyRatesResponse response =
                currenctRatesService.getCurrenciesRates(
                        DateUtils.getCurrencyDate(new Date()),
                        DateUtils.getCurrencyDate(new Date())
                );

        BigDecimal usdRate =
                new BigDecimal(
                        response.getItems()
                                .get(0)
                                .getUsd()
                );

        BigDecimal customerTL =
                customer.getAccount().getAmount();

        BigDecimal customerUSD =
                customerTL.divide(
                        usdRate,
                        5,
                        RoundingMode.HALF_UP
                );

        System.out.println("MUSTERI TL = " + customerTL);
        System.out.println("USD KURU = " + usdRate);
        System.out.println("MUSTERI USD = " + customerUSD);

        return customerUSD;
    }

    public boolean checkAmount(DtoSaledCarIU dtoSaledCarIU) {

        Optional<Customer> opCustomer =
                customerRepository.findById(
                        dtoSaledCarIU.getCustomerId()
                );

        if (opCustomer.isEmpty()) {
            throw new BaseException(
                    new ErrorMessage(
                            dtoSaledCarIU.getCustomerId().toString(),
                            MessageType.NO_RECORD_EXIST
                    )
            );
        }

        Optional<Car> opCar =
                carRepository.findById(
                        dtoSaledCarIU.getCarId()
                );

        if (opCar.isEmpty()) {
            throw new BaseException(
                    new ErrorMessage(
                            dtoSaledCarIU.getCarId().toString(),
                            MessageType.NO_RECORD_EXIST
                    )
            );
        }

        Customer customer = opCustomer.get();
        Car car = opCar.get();

        BigDecimal customerUSD =
                convertCustomerAmountToUSD(customer);

        BigDecimal carPriceUSD =
                car.getPrice();

        System.out.println("CUSTOMER USD = " + customerUSD);
        System.out.println("CAR AMOUNT USD = " + carPriceUSD);

        return customerUSD.compareTo(carPriceUSD) >= 0;
    }

    private SaledCar createSaledCar(
            Customer customer,
            Gallerist gallerist,
            Car car) {

        SaledCar saledCar = new SaledCar();

        saledCar.setCreateTime(new Date());
        saledCar.setCustomer(customer);
        saledCar.setGallerist(gallerist);
        saledCar.setCar(car);

        return saledCar;
    }

    public BigDecimal remaningCustomerAmount(
            Customer customer,
            Car car) {

        CurrencyRatesResponse response =
                currenctRatesService.getCurrenciesRates(
                        DateUtils.getCurrencyDate(new Date()),
                        DateUtils.getCurrencyDate(new Date())
                );

        BigDecimal usdRate =
                new BigDecimal(
                        response.getItems()
                                .get(0)
                                .getUsd()
                );

        BigDecimal customerTL =
                customer.getAccount().getAmount();

        BigDecimal customerUSD =
                customerTL.divide(
                        usdRate,
                        5,
                        RoundingMode.HALF_UP
                );

        BigDecimal remainingUSD =
                customerUSD.subtract(car.getPrice());

        BigDecimal remainingTL =
                remainingUSD.multiply(usdRate);

        return remainingTL.setScale(
                2,
                RoundingMode.HALF_UP
        );
    }

    public boolean checkCarStatus(
            DtoSaledCarIU dtoSaledCarIU) {

        Optional<Car> opCar =
                carRepository.findById(
                        dtoSaledCarIU.getCarId()
                );

        if (opCar.isEmpty()) {
            throw new BaseException(
                    new ErrorMessage(
                            dtoSaledCarIU.getCarId().toString(),
                            MessageType.NO_RECORD_EXIST
                    )
            );
        }

        Car car = opCar.get();

        if (CarStatusType.SALED.equals(
                car.getCarStatusType())) {

            return false;
        }

        return true;
    }

    public DtoSaledCar toDtoSaledCar(
            SaledCar saledCar) {

        DtoSaledCar dtoSaledCar =
                new DtoSaledCar();

        DtoCar dtoCar =
                new DtoCar();

        DtoGallerist dtoGallerist =
                new DtoGallerist();

        DtoCustomer dtoCustomer =
                new DtoCustomer();

        BeanUtils.copyProperties(
                saledCar,
                dtoSaledCar
        );

        BeanUtils.copyProperties(
                saledCar.getCar(),
                dtoCar
        );

        BeanUtils.copyProperties(
                saledCar.getGallerist(),
                dtoGallerist
        );

        BeanUtils.copyProperties(
                saledCar.getCustomer(),
                dtoCustomer
        );

        dtoSaledCar.setId(
                saledCar.getId()
        );

        dtoSaledCar.setCreateTime(
                saledCar.getCreateTime()
        );

        dtoSaledCar.setDtoCar(dtoCar);
        dtoSaledCar.setDtoCustomer(dtoCustomer);
        dtoSaledCar.setDtoGalleris(dtoGallerist);

        return dtoSaledCar;
    }

    @Override
    @Transactional
    public DtoSaledCar buyCar(
            DtoSaledCarIU dtoSaledCarIU) {

        Optional<Car> opCar =
                carRepository.findById(
                        dtoSaledCarIU.getCarId()
                );

        if (opCar.isEmpty()) {
            throw new BaseException(
                    new ErrorMessage(
                            dtoSaledCarIU.getCarId().toString(),
                            MessageType.NO_RECORD_EXIST
                    )
            );
        }

        Car car = opCar.get();

        if (CarStatusType.SALED.equals(
                car.getCarStatusType())) {

            throw new BaseException(
                    new ErrorMessage(
                            dtoSaledCarIU.getCarId().toString(),
                            MessageType.CAR_IS_SALED
                    )
            );
        }

        Optional<Customer> opCustomer =
                customerRepository.findById(
                        dtoSaledCarIU.getCustomerId()
                );

        if (opCustomer.isEmpty()) {
            throw new BaseException(
                    new ErrorMessage(
                            dtoSaledCarIU.getCustomerId().toString(),
                            MessageType.NO_RECORD_EXIST
                    )
            );
        }

        Customer customer = opCustomer.get();

        Optional<Gallerist> opGallerist =
                galleristRepository.findById(
                        dtoSaledCarIU.getGalleristId()
                );

        if (opGallerist.isEmpty()) {
            throw new BaseException(
                    new ErrorMessage(
                            dtoSaledCarIU.getGalleristId().toString(),
                            MessageType.NO_RECORD_EXIST
                    )
            );
        }

        Gallerist gallerist = opGallerist.get();

        BigDecimal customerUSD =
                convertCustomerAmountToUSD(customer);

        BigDecimal carPriceUSD =
                car.getPrice();

        if (customerUSD.compareTo(carPriceUSD) < 0) {
            throw new BaseException(
                    new ErrorMessage(
                            dtoSaledCarIU.getCustomerId().toString(),
                            MessageType.CUSTOMER_AMOUNT_IS_NOT_ENOUGH
                    )
            );
        }

        SaledCar saledCar =
                createSaledCar(
                        customer,
                        gallerist,
                        car
                );

        SaledCar savedSaledCar =
                saledCarRepository.save(
                        saledCar
                );

        car.setCarStatusType(
                CarStatusType.SALED
        );

        carRepository.save(car);

        BigDecimal remainingAmount =
                remaningCustomerAmount(
                        customer,
                        car
                );

        customer.getAccount().setAmount(
                remainingAmount
        );

        customerRepository.save(customer);

        return toDtoSaledCar(
                savedSaledCar
        );
    }
}

