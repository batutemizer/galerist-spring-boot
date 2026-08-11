package com.batutemizer.galerist.controller;

import com.batutemizer.galerist.dto.DtoGalleristCar;
import com.batutemizer.galerist.dto.DtoGalleristCarIU;
import com.batutemizer.galerist.service.IGalleristCarService;
import com.batutemizer.galerist.service.impl.GalleristCarService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/api/galleristCar")
public class RestGalleristCarController extends RestBaseController{

    private final IGalleristCarService galleristCarService;

    public RestGalleristCarController(IGalleristCarService galleristCarService) {
        this.galleristCarService = galleristCarService;
    }

    @PostMapping("/save")
    public RootEntitiy<DtoGalleristCar> saveGalleristCar(@Valid @RequestBody DtoGalleristCarIU dtoGalleristCarIU){
        return ok(galleristCarService.saveGalleristCar(dtoGalleristCarIU));
    }

}
