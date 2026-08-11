package com.batutemizer.galerist.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "gallerist_car",uniqueConstraints ={@UniqueConstraint(columnNames = {"gallerist_id","car_id"},name = "uq_gallerist_car")})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GalleristCar extends  BaseEntitiy{

    @ManyToOne(fetch = FetchType.LAZY)
    private Gallerist gallerist;

    @ManyToOne(fetch = FetchType.LAZY)
    private Car car;
}
