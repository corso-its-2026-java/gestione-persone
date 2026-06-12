package com.its.gestionepersone.controller;

import com.its.gestionepersone.dto.PersonaDto;
import com.its.gestionepersone.service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/persone")
public class PersonaController {

    @Autowired
    private PersonaService personaService;

    @GetMapping
    public List<PersonaDto> getPersone(@RequestParam(required = false) Long id) {
        return personaService.getPersone(id);
    }

    @PostMapping("salva")
    public PersonaDto createPersona(@RequestBody PersonaDto personaDto) {
        return personaService.create(personaDto);
    }

    @PutMapping("modifica")
    public String updatePersona(@RequestBody PersonaDto personaDto) {
        return personaService.update(personaDto);
    }

    @DeleteMapping("elimina/{id}")
    public String deletePersona(@PathVariable Long id) {
        return personaService.delete(id);
    }
}
