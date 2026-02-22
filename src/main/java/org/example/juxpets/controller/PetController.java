package org.example.juxpets.controller;


import lombok.AllArgsConstructor;
import org.example.juxpets.model.*;
import org.example.juxpets.repository.PetRepository;
import org.example.juxpets.service.PetService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@AllArgsConstructor
public class PetController {

    private final PetService petService;
    private final PetRepository petRepository;

    @GetMapping("animals")
    public List<Animal> getAllanimals(){
        return petService.getAllAnimals();
    }

    @GetMapping("animalsinit")
    public List<Animal> getAllanimalsInit(){
        return createSomeAnimals();
    }


    private List<Animal> createSomeAnimals(){

        Animal gnocchi = Cat.builder()
                .race("Black Cat")
                .color(CatColor.BLACK)
                .name("Gnocchi")
                .age(2)
                .build();
        Dog yuzu = Dog.builder()
                .race("Cavalier King Charles")
                .color(DogColor.BICOLOR)
                .name("Yuzu")
                .age(3)
                .build();
        List<Animal> initList = new ArrayList<>();
        initList.add(yuzu);
        initList.add(gnocchi);
        petRepository.saveAll(initList);

        return initList;
    }


}
