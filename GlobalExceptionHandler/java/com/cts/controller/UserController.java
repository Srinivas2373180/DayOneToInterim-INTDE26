package com.cts.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cts.dto.UserRequestDTO;
import com.cts.dto.UserResponseDTO;
import com.cts.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

	@Autowired
    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserResponseDTO>
    saveUser(@Valid   @RequestBody UserRequestDTO dto) {

        return new ResponseEntity<>(
        		userService.saveUser(dto),
                HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO>
    getUserById(@PathVariable Long id) {

        return ResponseEntity.ok(
        		userService.getUserById(id));
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDTO>>
    getAllUsers() {

        return ResponseEntity.ok(
        		userService.getAllUsers());
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO>
    updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UserRequestDTO dto) {

        return ResponseEntity.ok(
        		userService.updateUser(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String>
    deleteUser(@PathVariable Long id) {

    	userService.deleteUser(id);

        return ResponseEntity.ok(
                "User Deleted Successfully");
    }
}
