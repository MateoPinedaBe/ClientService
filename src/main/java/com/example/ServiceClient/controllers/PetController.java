package com.example.ServiceClient.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pet")
@Tag(name = "Pet Controller", description = "API to manage pets in a Pet Store.")
public class PetController {

    @Operation(
            summary = "Uploads an image for a registered Pet.",
            description = "Allows to upload an image for a registered Pet, recognized by its ID."
    )
    @PostMapping("/{petId}/uploadImage")
    public String uploadImage(@PathVariable long petId) {
        return "The Image has been uploaded for the specific Pet.";
    }

    @Operation(
            summary = "Adds a new pet for the store inventory.",
            description = "Allows the creation of a new Pet Object for the Store inventory registry."
    )
    @PostMapping
    public String createPet() {
        return "A new Pet has been added to the Store.";
    }

    @Operation(
            summary = "Updates all the information in a Pet register.",
            description = "Allows the modification and posterior update of the information for a specific Pet, given its ID."
    )
    @PutMapping("/{petId}")
    public String updatePet(@PathVariable long petId) {
        return "The Pet has been succesfully updated.";
    }

    @Operation(
            summary = "Finds the desired Pet by its Status.",
            description = "Allows the search of a specific pet by knowing its status beforehand."
    )
    @GetMapping("/findByStatus/{status}")
    public String findPetByStatus(@PathVariable String status) {
        return "The Pet is here and it status is: " + status;
    }
}
