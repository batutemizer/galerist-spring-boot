package com.batutemizer.galerist.service;

import com.batutemizer.galerist.dto.DtoGallerist;
import com.batutemizer.galerist.dto.DtoGalleristCar;
import com.batutemizer.galerist.dto.DtoGalleristCarIU;

public interface IGalleristCarService {
    public DtoGalleristCar saveGalleristCar(DtoGalleristCarIU dtoGalleristCarIU);
}
