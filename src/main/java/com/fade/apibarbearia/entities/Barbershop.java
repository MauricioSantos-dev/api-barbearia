package com.fade.apibarbearia.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Barbershop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    private String name;
    @NotBlank
    private String address;
    @NotBlank
    private String phone_number;

    @OneToMany(mappedBy = "barbershop_id",cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Barber> barbers = new ArrayList<Barber>();

}
