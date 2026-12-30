package com.CashCard.dto.response;

import com.CashCard.model.CashCard;
import com.CashCard.model.Owner;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class UserResponseDTO {
    private Long id;
    private String login;
    private String password;
    private Owner owner;
    private CashCard cashCard;

}
