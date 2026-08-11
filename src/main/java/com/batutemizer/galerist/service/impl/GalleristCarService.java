package com.batutemizer.galerist.service.impl;

import com.batutemizer.galerist.dto.DtoCar;
import com.batutemizer.galerist.dto.DtoGallerist;
import com.batutemizer.galerist.dto.DtoGalleristCar;
import com.batutemizer.galerist.dto.DtoGalleristCarIU;
import com.batutemizer.galerist.model.Car;
import com.batutemizer.galerist.model.Gallerist;
import com.batutemizer.galerist.model.GalleristCar;
import com.batutemizer.galerist.repository.CarRepository;
import com.batutemizer.galerist.repository.GalleristCarRepository;
import com.batutemizer.galerist.repository.GalleristRepository;
import com.batutemizer.galerist.service.IGalleristCarService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;


@Service
public class GalleristCarService implements IGalleristCarService {

    private final GalleristCarRepository galleristCarRepository;
    private final GalleristRepository galleristRepository;
    private final CarRepository carRepository;

    public GalleristCarService(GalleristCarRepository galleristCarRepository, GalleristRepository galleristRepository, CarRepository carRepository) {
        this.galleristCarRepository = galleristCarRepository;
        this.galleristRepository = galleristRepository;
        this.carRepository = carRepository;
    }

    public GalleristCar createGaleristCar(DtoGalleristCarIU dtoGalleristCarIU){
        GalleristCar galleristCar = new GalleristCar();
        galleristCar.setCreateTime(new Date());
        Car car = new Car();
        Optional<Car> byCarId = carRepository.findById(dtoGalleristCarIU.getCarId());
        if (byCarId.isEmpty()){
            throw new RuntimeException("Car not found");
        }
        car = byCarId.get();

        Gallerist  gallerist = new Gallerist();

        Optional<Gallerist> byGalleristId = galleristRepository.findById(dtoGalleristCarIU.getGalleristId());
        if (byGalleristId.isEmpty()){
            throw new RuntimeException("Gallerist not found");
        }
        gallerist = byGalleristId.get();

        galleristCar.setCreateTime(new Date());
        galleristCar.setCar(car);
        galleristCar.setGallerist(gallerist);

        return galleristCar;
    }


    @Override
    public DtoGalleristCar saveGalleristCar(DtoGalleristCarIU dtoGalleristCarIU) {
        GalleristCar savedGalleristCar = galleristCarRepository.save(createGaleristCar(dtoGalleristCarIU));

        DtoGalleristCar dtoGalleristCar = new DtoGalleristCar();

        DtoGallerist dtoGallerist = new DtoGallerist();
        BeanUtils.copyProperties(savedGalleristCar.getGallerist(),dtoGallerist);

        DtoCar dtoCar = new DtoCar();
        BeanUtils.copyProperties(savedGalleristCar.getCar(),dtoCar);

        dtoGalleristCar.setDtoCar(dtoCar);
        dtoGalleristCar.setDtoGallerist(dtoGallerist);

        return dtoGalleristCar;


    }
}
