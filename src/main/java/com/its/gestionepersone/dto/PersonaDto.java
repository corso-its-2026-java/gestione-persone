package com.its.gestionepersone.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PersonaDto {

    private Long id;
    private String nome;
    private String cognome;
    private String eta;
    private String email;
    private String indirizzo;
}
