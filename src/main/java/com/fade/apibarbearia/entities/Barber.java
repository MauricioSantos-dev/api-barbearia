package com.fade.apibarbearia.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Barber {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @NotBlank
    private String nome;
    @NotBlank
    private String email;
    @NotBlank
    private String senha;
    private String phone_number;

    @ManyToOne
    @JoinColumn(name = "barbershop_id")
    private Barbershop barbershop_id;


}
