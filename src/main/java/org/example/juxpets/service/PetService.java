package org.example.juxpets.service;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.example.juxpets.model.Animal;
import org.example.juxpets.repository.PetRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class PetService {

    private final PetRepository petRepository;

    public List<Animal> getAllAnimals (){
        return petRepository.findAll();
    }

}
