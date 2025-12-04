package com.sportlogic.gestiondeportiva.model.dto;

import com.sportlogic.gestiondeportiva.model.enums.RoleEnum;

import lombok.Data;

@Data
public class RegistroRequest {
    private String username;
    private String password;
    private RoleEnum rol;
}
