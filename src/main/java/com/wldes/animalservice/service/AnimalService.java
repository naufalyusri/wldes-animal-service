package com.wldes.animalservice.service;

import com.wldes.animalservice.model.AnimalRecord;
import com.wldes.animalservice.repository.AnimalRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AnimalService {

    private final AnimalRepository animalRepository;

    public AnimalService(AnimalRepository animalRepository) {
        this.animalRepository = animalRepository;
    }

    public List<AnimalRecord> getAllAnimals() {
        return animalRepository.findAll();
    }

    public AnimalRecord getAnimalById(Integer id) {
        return animalRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Animal not found with id: " + id));
    }

    public AnimalRecord createAnimal(AnimalRecord record) {
        record.setAnimalId(null); // let seq_animal generate the primary key
        return animalRepository.save(record);
    }

    public AnimalRecord updateAnimal(Integer id, AnimalRecord updated) {
        AnimalRecord existing = getAnimalById(id);
        existing.setSpeciesId(updated.getSpeciesId());
        existing.setLocalName(updated.getLocalName());
        existing.setGender(updated.getGender());
        existing.setDateOfBirth(updated.getDateOfBirth());
        existing.setTimeOfBirth(updated.getTimeOfBirth());
        existing.setMicrochipNo(updated.getMicrochipNo());
        existing.setCharacteristic(updated.getCharacteristic());
        existing.setInitialBodyWeight(updated.getInitialBodyWeight());
        existing.setInitialBodyLength(updated.getInitialBodyLength());
        existing.setCage(updated.getCage());
        existing.setDonatorId(updated.getDonatorId());
        return animalRepository.save(existing);
    }

    public void deleteAnimal(Integer id) {
        AnimalRecord existing = getAnimalById(id);
        animalRepository.delete(existing);
    }
}