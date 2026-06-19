package com.cts.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cts.dto.PersonRequestDTO;
import com.cts.dto.PersonResponseDTO;
import com.cts.entity.Passport;
import com.cts.entity.Person;
import com.cts.repository.PersonRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PersonService {

	@Autowired
    private final PersonRepository personRepository;


    public PersonResponseDTO savePerson(PersonRequestDTO dto) {

        Passport passport = new Passport();
        passport.setPassportNumber(dto.passportNumber());
        passport.setCountry(dto.country());

        Person person = new Person();
        person.setPersonName(dto.personName());
        person.setEmail(dto.email());
        person.setPassport(passport);

        Person savedPerson =
                personRepository.save(person);

        return mapToDTO(savedPerson);
    }

    public PersonResponseDTO getPersonById(Long id) {

        Person person =
                personRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Person not found"));

        return mapToDTO(person);
    }


    public List<PersonResponseDTO> getAllPersons() {

        return personRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }


    public void deletePerson(Long id) {

        personRepository.deleteById(id);
    }

    private PersonResponseDTO mapToDTO(Person person) {

        return new PersonResponseDTO(
                person.getPersonId(),
                person.getPersonName(),
                person.getEmail(),
                person.getPassport().getPassportNumber(),
                person.getPassport().getCountry()
        );
    }
}
