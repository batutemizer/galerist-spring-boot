package com.batutemizer.galerist.service.impl;

import com.batutemizer.galerist.dto.DtoGallerist;
import com.batutemizer.galerist.dto.DtoGalleristIU;
import com.batutemizer.galerist.model.Address;
import com.batutemizer.galerist.model.Gallerist;
import com.batutemizer.galerist.repository.GalleristRepository;
import com.batutemizer.galerist.service.IGalleristService;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class GalleristService implements IGalleristService {

    private final GalleristRepository galleristRepository;

    public GalleristService(GalleristRepository galleristRepository) {
        this.galleristRepository = galleristRepository;
    }

    public Gallerist createGallerist(DtoGalleristIU dtoGallerist) {
        Gallerist gallerist = new Gallerist();
        gallerist.setCreateTime(new Date());
        gallerist.setFirstName(dtoGallerist.getFirstName());
        gallerist.setLastName(dtoGallerist.getLastName());

        Address address = new Address();
        address.setCreateTime(new Date());
        address.setCity(dtoGallerist.getAddress().getCity());
        address.setDistrict(dtoGallerist.getAddress().getDistrict());
        address.setStreet(dtoGallerist.getAddress().getStreet());
        address.setNeighborhood(dtoGallerist.getAddress().getNeighborhood());

        gallerist.setAddress(address);
        return gallerist;

    }

    @Override
    public DtoGallerist saveGallerist(DtoGalleristIU dtoGalleristIU) {
        Gallerist savedGallerist = galleristRepository.save(createGallerist(dtoGalleristIU));
        DtoGallerist dtoGallerist = new DtoGallerist();
        dtoGallerist.setId(savedGallerist.getId());
        dtoGallerist.setFirstName(savedGallerist.getFirstName());
        dtoGallerist.setLastName(savedGallerist.getLastName());
        dtoGallerist.setCreateTime(savedGallerist.getCreateTime());
        dtoGallerist.setAddress(savedGallerist.getAddress());
        return dtoGallerist;
    }
}
