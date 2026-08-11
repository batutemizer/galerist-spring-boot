package com.batutemizer.galerist.dto;

import com.batutemizer.galerist.model.Address;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class DtoGallerist extends DtoBase {
    private String firstName;
    private String lastName;
    private Address address;
}
