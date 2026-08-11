package com.batutemizer.galerist.controller;

import com.batutemizer.galerist.dto.DtoGallerist;
import com.batutemizer.galerist.dto.DtoGalleristIU;
import com.batutemizer.galerist.service.IGalleristService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/api/gallerist")
public class RestGalleristController extends RestBaseController {

    private final IGalleristService galleristService;

    public RestGalleristController(IGalleristService galleristService) {
        this.galleristService = galleristService;
    }

    @PostMapping("/save")
    public RootEntitiy<DtoGallerist>  saveGallerist(@Valid @RequestBody DtoGalleristIU dtoGalleristIU){
        return ok(galleristService.saveGallerist(dtoGalleristIU));
    }

}
