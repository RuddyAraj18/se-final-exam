package tests;

import org.junit.jupiter.api.*;
import animals.AnimalType;
import animals.petstore.pet.attributes.Breed;
import animals.petstore.pet.attributes.Gender;
import animals.petstore.pet.attributes.Skin;
import animals.petstore.pet.types.Bird;
import animals.petstore.pet.attributes.PetType;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
public class BirdTets {

    @Test
    @DisplayName("Testing 6-arguments constructor.")
    public void createAnimals(){
        Bird bird = new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.MALE, Breed.HAWK,
                new BigDecimal("100.00"), 5);
        assertEquals(PetType.BIRD, bird.getPetType());
        assertEquals(5, bird.getPetStoreId());
        assertEquals(Gender.MALE, bird.getGender());
        assertEquals(AnimalType.DOMESTIC, bird.getAnimalType());
        assertEquals(Breed.HAWK, bird.getBreed());
        assertEquals(2, bird.getNumberOfLegs());
        assertEquals(0, new BigDecimal(100).compareTo(bird.getCost()));
    }
}
