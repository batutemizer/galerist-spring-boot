package com.batutemizer.galerist.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DtoSaledCar extends DtoBase {

    private DtoCustomer dtoCustomer;
    private DtoGallerist dtoGalleris;
    private DtoCar dtoCar;
}
