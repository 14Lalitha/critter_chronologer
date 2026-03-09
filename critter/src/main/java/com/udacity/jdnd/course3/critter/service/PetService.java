package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.entity.Customer;
import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.repository.PetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PetService {

    private final PetRepository petRepository;

    public PetService(PetRepository petRepository) {
        this.petRepository = petRepository;
    }

    public Pet savePet(Pet pet) {

        Pet persistedPet = petRepository.save(pet);

        if (persistedPet.getCustomer() != null) {
            Customer owner = persistedPet.getCustomer();
            owner.getPets().add(persistedPet);
        }

        return persistedPet;
    }

    public Pet getPetById(Long id) {
        return petRepository.findById(id).orElse(null);
    }

    public List<Pet> getPetsByOwnerId(Long ownerId) {
        return petRepository.findByCustomerId(ownerId);
    }

    public List<Pet> getAllPets() {
        return petRepository.findAll();
    }
}
