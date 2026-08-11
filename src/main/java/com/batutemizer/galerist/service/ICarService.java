package com.batutemizer.galerist.service;

import com.batutemizer.galerist.dto.DtoCar;
import com.batutemizer.galerist.dto.DtoCarIU;

public interface ICarService {

    public DtoCar saveCar(DtoCarIU dtoCarIU);
}
