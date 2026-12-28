package com.CashCard.service.impl;

import com.CashCard.dto.request.CashCardRequestDTO;
import com.CashCard.dto.response.CashCardResponseDTO;
import com.CashCard.exception.ResourceNotFoundException;
import com.CashCard.model.CashCard;
import com.CashCard.repository.CashCardRepository;
import com.CashCard.service.CashCardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CashCardServiceImpl implements CashCardService {

    private final CashCardRepository cashCardRepository;

    @Autowired
    public CashCardServiceImpl(CashCardRepository cashCardRepository){
        this.cashCardRepository = cashCardRepository;
    }

    @Override
    public CashCardResponseDTO create(CashCardResponseDTO dto){
        CashCard cashCard = new CashCard();
        cashCard.setAmount(dto.getAmount());
        cashCard.setOwner(dto.getOwner());

        CashCard salved = cashCardRepository.save(cashCard);
        return toResponseDTO(salved);
    }

    @Override
    public CashCardResponseDTO findById(Long id){
        CashCard cashCard = cashCardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Card not found with ID" + id));
        return toResponseDTO(cashCard);
    }

    @Override
    public List<CashCardResponseDTO> findAll(){
        return cashCardRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CashCardResponseDTO update (Long id, CashCardRequestDTO dto){
        CashCard cashCard = cashCardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("CashCard not found with id " + id));

        cashCard.setAmount(dto.getAmount());
        cashCard.setOwner(dto.getOwner());

        CashCard updated = cashCardRepository.save(cashCard);
        return toResponseDTO(updated);
    }

    @Override
    public void delete(Long id){
        if (!cashCardRepository.existsById(id)){
            throw new ResourceNotFoundException("CashCard not found with id " + id);
        }
        cashCardRepository.deleteById(id);
    }

    private CashCardResponseDTO toResponseDTO(CashCard cashCard){
        return new CashCardResponseDTO(
                cashCard.getId(),
                cashCard.getAmount(),
                cashCard.getOwner()
        );
    }
}
