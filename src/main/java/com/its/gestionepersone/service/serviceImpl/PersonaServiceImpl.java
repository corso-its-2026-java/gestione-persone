package com.its.gestionepersone.service.serviceImpl;

import com.its.gestionepersone.dto.PersonaDto;
import com.its.gestionepersone.entity.Persona;
import com.its.gestionepersone.repository.PersonaRepository;
import com.its.gestionepersone.service.PersonaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PersonaServiceImpl implements PersonaService {

    @Autowired
    private PersonaRepository personaRepository;

    @Override
    public List<PersonaDto> getPersone(Long id) {

        List<PersonaDto> listPersoneDto = new ArrayList<>();
        if(id != null) {
            Optional<Persona> personaOpt = personaRepository.findById(id);
            if (personaOpt.isPresent()) {
                Persona persona = personaOpt.get();
                PersonaDto personaDto = entityToDto(persona);
                listPersoneDto.add(personaDto);

            }
        } else{
            List<Persona> persone = personaRepository.findAll();
            for (Persona persona : persone) {
                PersonaDto personaDto = entityToDto(persona);
                listPersoneDto.add(personaDto);
            }
        }
        return listPersoneDto;
    }

    @Override
    public PersonaDto create(PersonaDto personaDto) {
        Persona persona = dtoToEntity(personaDto);
        personaRepository.save(persona);
        personaDto.setId(persona.getId());
        personaDto.setEmail(null);
        personaDto.setIndirizzo(null);
        return personaDto;
    }

    @Override
    public String update(PersonaDto personaDto) {

        Optional<Persona> personaOpt = personaRepository.findById(personaDto.getId());
        if (personaOpt.isPresent()) {
            Persona persona = personaOpt.get();
            persona.setNome(personaDto.getNome());
            persona.setCognome(personaDto.getCognome());
            persona.setEta(personaDto.getEta());
            persona.setEmail(personaDto.getEmail());
            persona.setIndirizzo(personaDto.getIndirizzo());
            personaRepository.save(persona);

            return "persona modificata con successo";
        } else return "persona non trovata";
    }

    @Override
    public String delete(Long id) {
        if (personaRepository.existsById(id)) {
            personaRepository.deleteById(id);
            return "Persona eliminata con successo";
        } else {
            return "Non è stata trovata nessuna persona con questo id";
        }
    }

    private Persona dtoToEntity(PersonaDto personaDto) {

        Persona persona = new Persona();
        persona.setNome(personaDto.getNome());
        persona.setCognome(personaDto.getCognome());
        persona.setEta(personaDto.getEta());
        persona.setIndirizzo(personaDto.getIndirizzo());
        persona.setEmail(personaDto.getEmail());
        return persona;
    }

    private PersonaDto entityToDto(Persona persona) {

        PersonaDto personaDto = new PersonaDto();
        personaDto.setId(persona.getId());
        personaDto.setNome(persona.getNome());
        personaDto.setCognome(persona.getCognome());
        personaDto.setEta(persona.getEta());
        personaDto.setIndirizzo(persona.getIndirizzo());
        personaDto.setEmail(persona.getEmail());
        return personaDto;
    }
}
