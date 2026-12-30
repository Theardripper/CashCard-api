package com.CashCard.repository;

import com.CashCard.model.Owner;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OwnerRepository extends JpaRepository<Owner, Long> {

    List<Owner> findByNameContainingIgnoreCase(String name);

}
