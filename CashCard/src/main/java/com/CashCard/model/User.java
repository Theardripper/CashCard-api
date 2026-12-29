package com.CashCard.model;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    @NonNull
    private String login;

    @Column
    @NonNull
    private String password;

    @Column
    @NonNull
    private Owner owner;

    private CashCard cashCard;



}
