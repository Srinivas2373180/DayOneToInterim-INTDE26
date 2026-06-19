package com.cts.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cts.dto.UserRequestDTO;
import com.cts.dto.UserResponseDTO;
import com.cts.exception.ResourceNotFoundException;
import com.cts.model.UserDetails;
import com.cts.repository.UserRepository;

@Service
public class UserService {

@Autowired
	private  UserRepository repository;


 public UserResponseDTO saveUser(UserRequestDTO dto) {

        UserDetails user = UserDetails.builder()
                .userName(dto.getUserName())
                .email(dto.getEmail())
                .password(dto.getPassword())
                .build();

        UserDetails savedUser =
                repository.save(user);

        return mapToResponseDTO(savedUser);
    }

    public UserResponseDTO getUserById(Long userId) {

        UserDetails user = repository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User Not Found : " + userId));

        return mapToResponseDTO(user);
    }


    public List<UserResponseDTO> getAllUsers() {

        return repository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }



    public UserResponseDTO updateUser(
            Long userId,
            UserRequestDTO dto) {

        UserDetails user = repository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User Not Found : " + userId));

        user.setUserName(dto.getUserName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());

        UserDetails updatedUser =
                repository.save(user);

        return mapToResponseDTO(updatedUser);
    }


    public void deleteUser(Long userId) {

        UserDetails user = repository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User Not Found : " + userId));

        repository.delete(user);
    }

    private UserResponseDTO mapToResponseDTO(
            UserDetails user) {

        return UserResponseDTO.builder()
                .userId(user.getUserId())
                .userName(user.getUserName())
                .email(user.getEmail())
                .build();
    }
}

