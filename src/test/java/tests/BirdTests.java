package tests;

import org.junit.jupiter.api.*;
import animals.AnimalType;
import animals.petstore.pet.attributes.Breed;
import animals.petstore.pet.attributes.Gender;
import animals.petstore.pet.attributes.Skin;
import animals.petstore.pet.types.Bird;
import animals.petstore.pet.attributes.PetType;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class BirdTests {

    @Test
    @DisplayName("Testing 6-arguments constructor.")
    public void createAnimals6argsConstr(){
        Bird bird = new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.MALE, Breed.HAWK,
                new BigDecimal("100.00"), 5);
        assertEquals(PetType.BIRD, bird.getPetType());
        assertEquals(5, bird.getPetStoreId());
        assertEquals(Gender.MALE, bird.getGender());
        assertEquals(AnimalType.DOMESTIC, bird.getAnimalType());
        assertEquals(Breed.HAWK, bird.getBreed());
        assertEquals(2, bird.getNumberOfLegs());
        assertEquals(0, new BigDecimal("100").compareTo(bird.getCost()));
    }

    @Test
    @DisplayName("Testing 5-arguments constructor.")
    public void createAnimals5argsConstr(){
        Bird bird = new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.MALE, Breed.HAWK,
                new BigDecimal("100.00"));
        assertEquals(PetType.BIRD, bird.getPetType());
        assertEquals(0, bird.getPetStoreId());
        assertEquals(Gender.MALE, bird.getGender());
        assertEquals(AnimalType.DOMESTIC, bird.getAnimalType());
        assertEquals(Breed.HAWK, bird.getBreed());
        assertEquals(2, bird.getNumberOfLegs());
        assertEquals(0, new BigDecimal("100.00").compareTo(bird.getCost()));
    }

    @Test
    @DisplayName("Testing 4-arguments constructor.")
    public void createAnimals4argsConstr(){
        Bird bird = new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.MALE, Breed.HAWK);
        assertEquals(PetType.BIRD, bird.getPetType());
        assertEquals(0, bird.getPetStoreId());
        assertEquals(Gender.MALE, bird.getGender());
        assertEquals(AnimalType.DOMESTIC, bird.getAnimalType());
        assertEquals(Breed.HAWK, bird.getBreed());
        assertEquals(2, bird.getNumberOfLegs());
        assertEquals(0, BigDecimal.ZERO.compareTo(bird.getCost()));
    }

    @Test
    @DisplayName("Testing speak() function with AnimalType.DOMESTIC")
    public void testingSpeakDomestic() {
        Bird bird = new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.MALE, Breed.HAWK);
        assertEquals("The bird goes tweet! tweet!", bird.speak());
    }

    @Test
    @DisplayName("Testing speak() function with AnimalType.WILD")
    public void testingSpeakWild() {
        Bird bird = new Bird(AnimalType.WILD, Skin.FEATHERS, Gender.MALE, Breed.HAWK);
        assertEquals("The bird goes caw! caw!", bird.speak());
    }

    @Test
    @DisplayName("Testing speak() function with AnimalType.UNKNOWN")
    public void testingSpeakUNKNOWN() {
        Bird bird = new Bird(AnimalType.UNKNOWN, Skin.FEATHERS, Gender.MALE, Breed.HAWK);
        assertEquals("The bird goes Chirp! Chirp!", bird.speak());
    }

    @Test
    @DisplayName("Testing hypoallergenic function Skin.FEATHERS")
    public void testingHypoallergenicFeathers() {
        Bird bird = new Bird(AnimalType.UNKNOWN, Skin.FEATHERS, Gender.MALE, Breed.HAWK);
        assertEquals("The bird is not hyperallergetic!", bird.birdHypoallergenic());
    }

    @Test
    @DisplayName("Testing hypoallergenic function Skin.SCALES")
    public void testingHypoallergenicScales() {
        Bird bird = new Bird(AnimalType.UNKNOWN, Skin.SCALES, Gender.MALE, Breed.HAWK);
        assertEquals("The bird is hyperallergetic!", bird.birdHypoallergenic());
    }

    @Test
    @DisplayName("Testing hypoallergenic function Skin.UNKNOWN")
    public void testingHypoallergenicUNKNOWN() {
        Bird bird = new Bird(AnimalType.UNKNOWN, Skin.UNKNOWN, Gender.MALE, Breed.HAWK);
        assertTrue(bird.birdHypoallergenic().contains("UNKNOWN"));
    }

    @Test
    @DisplayName("Testing Leg setter")
    public void testingSetterLegs(){
        Bird bird = new Bird(AnimalType.UNKNOWN, Skin.UNKNOWN, Gender.MALE, Breed.HAWK);
        bird.setNumberOfLegs(1);
        assertEquals(1, bird.getNumberOfLegs());
    }

    @Test
    @DisplayName("Testing toString() method with a 6-arg constructor")
    public void toString6args(){
        Bird bird = new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.MALE, Breed.HAWK,
                new BigDecimal("100.00"), 5);
        assertTrue(bird.toString().contains("pet store id is 5"));
    }

    @Test
    @DisplayName("Testing toString() method with a 4-arg constructor")
    public void toString4args(){
        Bird bird = new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.MALE, Breed.HAWK);
        assertFalse(bird.toString().contains("pet store id"));
    }
}
