package com.CashCard.dto.request;

import com.CashCard.model.CashCard;
import com.CashCard.model.Owner;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRequestDTO {

    @NotBlank(message = "Login é obrigatório!")
    private String login;

    @NotBlank(message = "Senha é Obrigatório!")
    private String password;

    private Owner owner;
    private CashCard cashCard;
}
