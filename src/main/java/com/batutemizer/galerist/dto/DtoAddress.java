package com.batutemizer.galerist.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DtoAddress extends DtoBase {

    private String city;


    private String district;


    private String neighborhood;


    private String street;
}
