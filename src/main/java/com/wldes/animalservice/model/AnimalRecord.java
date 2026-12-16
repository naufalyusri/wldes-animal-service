package com.wldes.animalservice.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "animaldata", schema = "public")
public class AnimalRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_animal_gen")
    @SequenceGenerator(name = "seq_animal_gen", sequenceName = "seq_animal", allocationSize = 1)
    @Column(name = "animalid")
    private Integer animalId;

    @Column(name = "speciesid", nullable = false)
    private Integer speciesId;

    @Column(name = "localname")
    private String localName;

    @Column(name = "gender")
    private String gender;

    @Column(name = "dateofbirth")
    private LocalDate dateOfBirth;

    @Column(name = "timeofbirth")
    private String timeOfBirth;

    @Column(name = "microchipno")
    private Long microchipNo;

    @Column(name = "characteristic")
    private String characteristic;

    @Column(name = "initialbodyweight")
    private BigDecimal initialBodyWeight;

    @Column(name = "initialbodylength")
    private BigDecimal initialBodyLength;

    @Column(name = "cage")
    private String cage;

    @Column(name = "donatorid")
    private Integer donatorId;

    public Integer getAnimalId() { return animalId; }
    public void setAnimalId(Integer animalId) { this.animalId = animalId; }

    public Integer getSpeciesId() { return speciesId; }
    public void setSpeciesId(Integer speciesId) { this.speciesId = speciesId; }

    public String getLocalName() { return localName; }
    public void setLocalName(String localName) { this.localName = localName; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getTimeOfBirth() { return timeOfBirth; }
    public void setTimeOfBirth(String timeOfBirth) { this.timeOfBirth = timeOfBirth; }

    public Long getMicrochipNo() { return microchipNo; }
    public void setMicrochipNo(Long microchipNo) { this.microchipNo = microchipNo; }

    public String getCharacteristic() { return characteristic; }
    public void setCharacteristic(String characteristic) { this.characteristic = characteristic; }

    public BigDecimal getInitialBodyWeight() { return initialBodyWeight; }
    public void setInitialBodyWeight(BigDecimal initialBodyWeight) { this.initialBodyWeight = initialBodyWeight; }

    public BigDecimal getInitialBodyLength() { return initialBodyLength; }
    public void setInitialBodyLength(BigDecimal initialBodyLength) { this.initialBodyLength = initialBodyLength; }

    public String getCage() { return cage; }
    public void setCage(String cage) { this.cage = cage; }

    public Integer getDonatorId() { return donatorId; }
    public void setDonatorId(Integer donatorId) { this.donatorId = donatorId; }
}