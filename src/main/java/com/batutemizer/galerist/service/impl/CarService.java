package com.batutemizer.galerist.service.impl;

import com.batutemizer.galerist.dto.DtoCar;
import com.batutemizer.galerist.dto.DtoCarIU;
import com.batutemizer.galerist.model.Car;
import com.batutemizer.galerist.repository.CarRepository;
import com.batutemizer.galerist.service.ICarService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

@Service
public class CarService implements ICarService {

    private final CarRepository carRepository;

    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    public Car createCar(DtoCarIU dtoCarIU){
        Car car = new Car();
        car.setCreateTime(new Date());
        BeanUtils.copyProperties(dtoCarIU, car);
        return car;
    }

    @Override
    public DtoCar saveCar(DtoCarIU dtoCarIU) {
        Car savedCar = carRepository.save(createCar(dtoCarIU));
        DtoCar dtoCar = new DtoCar();
        BeanUtils.copyProperties(savedCar, dtoCar);
        return dtoCar;
    }
}
