package com.batutemizer.galerist.service;

import com.batutemizer.galerist.dto.DtoGallerist;
import com.batutemizer.galerist.dto.DtoGalleristIU;

public interface IGalleristService {

    public DtoGallerist saveGallerist(DtoGalleristIU dtoGalleristIU);
}
