package com.udacity.jdnd.course3.critter.pet;

import com.udacity.jdnd.course3.critter.entity.Customer;
import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.service.CustomerService;
import com.udacity.jdnd.course3.critter.service.PetService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/pet")
public class PetController {

    private final PetService petService;
    private final CustomerService customerService;

    @Autowired
    public PetController(PetService petService, CustomerService customerService) {
        this.petService = petService;
        this.customerService = customerService;
    }

    @PostMapping
    public PetDTO savePet(@RequestBody PetDTO petDTO) {

        Pet petEntity = new Pet();
        BeanUtils.copyProperties(petDTO, petEntity);

        if (petDTO.getOwnerId() != 0) {
            Customer owner = customerService.getCustomerById(petDTO.getOwnerId());
            petEntity.setCustomer(owner);
        }

        Pet persistedPet = petService.savePet(petEntity);
        return convertToDTO(persistedPet);
    }

    @GetMapping("/{petId}")
    public PetDTO getPet(@PathVariable long petId) {

        Pet pet = petService.getPetById(petId);
        if (pet == null) {
            return null;
        }

        return convertToDTO(pet);
    }

    @GetMapping
    public List<PetDTO> getPets() {

        return petService.getAllPets()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/owner/{ownerId}")
    public List<PetDTO> getPetsByOwner(@PathVariable long ownerId) {

        return petService.getPetsByOwnerId(ownerId)
                .stream()
                .map(pet -> {
                    PetDTO dto = new PetDTO();
                    BeanUtils.copyProperties(pet, dto);
                    dto.setOwnerId(ownerId);
                    return dto;
                })
                .collect(Collectors.toList());
    }

    private PetDTO convertToDTO(Pet pet) {

        PetDTO dto = new PetDTO();
        BeanUtils.copyProperties(pet, dto);

        if (pet.getCustomer() != null) {
            dto.setOwnerId(pet.getCustomer().getId());
        }

        return dto;
    }
}
