package com.fade.apibarbearia.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "insira um nome")
    private String name;
    @NotBlank(message = "insira um email")
    private String email;
    @NotBlank(message = "insira uma senha")
    private String password;
    private String phone_number;
}
