package com.batutemizer.galerist.service;

import com.batutemizer.galerist.dto.DtoSaledCar;
import com.batutemizer.galerist.dto.DtoSaledCarIU;

public interface ISaledCarService {

    public DtoSaledCar buyCar(DtoSaledCarIU dtoSaledCarIU);
}
