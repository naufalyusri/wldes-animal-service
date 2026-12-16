package com.wldes.animalservice.controller;

import com.wldes.animalservice.model.AnimalRecord;
import com.wldes.animalservice.service.AnimalService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/animals")
@CrossOrigin(origins = "*")
public class AnimalController {

    private final AnimalService animalService;

    public AnimalController(AnimalService animalService) {
        this.animalService = animalService;
    }

    @GetMapping
    public List<AnimalRecord> listAnimals() {
        return animalService.getAllAnimals();
    }

    @GetMapping("/{id}")
    public AnimalRecord getAnimalById(@PathVariable Integer id) {
        return animalService.getAnimalById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AnimalRecord addAnimal(@RequestBody AnimalRecord record) {
        return animalService.createAnimal(record);
    }

    @PutMapping("/{id}")
    public AnimalRecord updateAnimal(@PathVariable Integer id, @RequestBody AnimalRecord record) {
        return animalService.updateAnimal(id, record);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAnimal(@PathVariable Integer id) {
        animalService.deleteAnimal(id);
    }
}