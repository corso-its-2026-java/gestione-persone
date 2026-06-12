package com.its.gestionepersone.service;

import com.its.gestionepersone.dto.PersonaDto;

import java.util.List;

public interface PersonaService {
    List<PersonaDto> getPersone(Long id);

    PersonaDto create(PersonaDto personaDto);

    PersonaDto update(PersonaDto personaDto);

    String delete(Long id);
}
