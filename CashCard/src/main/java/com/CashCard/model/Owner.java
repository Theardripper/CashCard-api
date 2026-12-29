package com.CashCard.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "owners")
public class Owner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    @NonNull
    private String fullName;

    @NonNull
    @Column(unique = true)
    private String cpf;

    @Column
    @NonNull
    private Date dateBirth;

}
