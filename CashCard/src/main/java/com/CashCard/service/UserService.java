package com.CashCard.service;

import com.CashCard.dto.request.CashCardRequestDTO;
import com.CashCard.dto.response.CashCardResponseDTO;
import com.CashCard.dto.response.UserResponseDTO;

import java.util.List;

public interface UserService {
    UserResponseDTO create(UserResponseDTO dto);
    UserResponseDTO findById(Long id);
    List<UserResponseDTO> findAll();
    UserResponseDTO update(Long id, UserResponseDTO dto);
    void delete(Long id);

}
