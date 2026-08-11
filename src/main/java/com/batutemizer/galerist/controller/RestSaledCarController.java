package com.batutemizer.galerist.controller;

import com.batutemizer.galerist.dto.DtoSaledCar;
import com.batutemizer.galerist.dto.DtoSaledCarIU;

import com.batutemizer.galerist.service.ISaledCarService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/api/saled-car")
public class RestSaledCarController extends RestBaseController {

    private final ISaledCarService saledCarService;

    public RestSaledCarController(ISaledCarService saledCarService) {
        this.saledCarService = saledCarService;
    }


    @PostMapping("/save")
    public RootEntitiy<DtoSaledCar> buyCar(@Valid @RequestBody DtoSaledCarIU dtoSaledCarIU){
        return ok(saledCarService.buyCar(dtoSaledCarIU));
    }

}
