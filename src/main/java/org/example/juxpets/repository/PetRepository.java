package org.example.juxpets.repository;

import org.example.juxpets.model.Animal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PetRepository extends JpaRepository<Animal, Long> {
}
