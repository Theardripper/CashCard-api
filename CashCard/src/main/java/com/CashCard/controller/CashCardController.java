package com.CashCard.controller;

import com.CashCard.dto.request.CashCardRequestDTO;
import com.CashCard.dto.response.CashCardResponseDTO;
import com.CashCard.service.CashCardService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/cashcards")
public class CashCardController {

    private final CashCardService cashCardService;

    @Autowired
    public CashCardController(CashCardService cashCardService){
        this.cashCardService = cashCardService;
    }

    @PostMapping
    public ResponseEntity<CashCardResponseDTO> create(@Valid @RequestBody CashCardResponseDTO dto){
        CashCardResponseDTO created = cashCardService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<CashCardResponseDTO>> findAll(){
        return ResponseEntity.ok(cashCardService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CashCardResponseDTO> findById(@PathVariable Long id){
        return ResponseEntity.ok(cashCardService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CashCardResponseDTO> update(@PathVariable Long id, @Valid @RequestBody
                                                      CashCardRequestDTO dto){
        return ResponseEntity.ok(cashCardService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        cashCardService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
