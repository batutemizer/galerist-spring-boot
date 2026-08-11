package com.batutemizer.galerist.controller;

import com.batutemizer.galerist.dto.DtoCar;
import com.batutemizer.galerist.dto.DtoCarIU;
import com.batutemizer.galerist.service.ICarService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/api/car")
public class RestCarController extends RestBaseController{

    private final ICarService carService;

    public RestCarController(ICarService carService) {
        this.carService = carService;
    }

    @PostMapping("/save")
    public  RootEntitiy<DtoCar> saveCar(@Valid @RequestBody DtoCarIU dtoCarIU){
        return ok(carService.saveCar(dtoCarIU));
    }

}
