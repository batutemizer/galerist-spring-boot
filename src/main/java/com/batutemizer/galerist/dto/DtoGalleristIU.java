package com.batutemizer.galerist.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class DtoGalleristIU {
    @NotBlank
    private String firstName;
    @NotBlank
    private String lastName;
    @NotNull
    private DtoAddressIU address;

}
