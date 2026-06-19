package com.cts.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cts.dto.PersonRequestDTO;
import com.cts.dto.PersonResponseDTO;
import com.cts.service.PersonService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/persons")
@RequiredArgsConstructor
public class PersonController {

    private final PersonService personService;

    @PostMapping
    public ResponseEntity<PersonResponseDTO>
    createPerson(
            @Valid @RequestBody PersonRequestDTO dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(personService.savePerson(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PersonResponseDTO>
    getPersonById(@PathVariable Long id) {

        return ResponseEntity.ok(
                personService.getPersonById(id));
    }

    @GetMapping
    public ResponseEntity<List<PersonResponseDTO>>
    getAllPersons() {

        return ResponseEntity.ok(
                personService.getAllPersons());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String>
    deletePerson(@PathVariable Long id) {

        personService.deletePerson(id);

        return ResponseEntity.ok(
                "Person deleted successfully");
    }
}
