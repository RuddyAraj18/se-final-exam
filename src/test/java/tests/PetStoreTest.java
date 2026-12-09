package tests;

import animals.AnimalType;
import animals.petstore.pet.attributes.Breed;
import animals.petstore.pet.attributes.Gender;
import animals.petstore.pet.attributes.Skin;
import animals.petstore.pet.types.Bird;
import animals.petstore.pet.types.Cat;
import animals.petstore.pet.types.Dog;
import animals.petstore.store.DuplicatePetStoreRecordException;
import animals.petstore.store.PetNotFoundSaleException;
import animals.petstore.store.PetStore;
import number.Numbers;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.DynamicContainer.dynamicContainer;
import static org.junit.jupiter.api.DynamicTest.dynamicTest;

/**
 * Unit tests for {@link PetStore}.
 * <p>
 * Covers selling dogs, cats and birds, the exceptions thrown for invalid or
 * duplicate pet store records, and the inventory loaded by {@code init()}
 * (3 dogs, 2 cats and 4 birds).
 *
 * @author Ruddy Araujo Ramirez
 */
public class PetStoreTest
{
    private static PetStore petStore;

    @BeforeEach
    public void loadThePetStoreInventory()
    {
        petStore = new PetStore();
        petStore.init();
    }

    /**
     * Verifies the inventory loaded by {@code init()}.
     * <p>
     * Updated from 5 to 9 pets after four birds were added to the default inventory.
     */
    @Test
    @DisplayName("Inventory Count Test")
    public void validateInventory()
    {
        assertEquals(9, petStore.getPetsForSale().size(),"Inventory counts are off!");
    }

    @Test
    @DisplayName("Print Inventory Test")
    public void printInventoryTest()
    {
        petStore.printInventory();
    }

    /**
     * Verifies that selling a pet that is not registered in the pet store fails.
     * <p>
     * A pet whose pet store id is 0 is treated as "not part of the store", so
     * {@link PetStore#soldPetItem(animals.petstore.pet.Pet)} must throw a
     * {@link PetNotFoundSaleException} with the expected message, and the
     * inventory (9 pets loaded by {@code init()}) must remain unchanged.
     * <p>
     * Also covers the {@code petStoreId == 0} branch of {@code soldPetItem},
     * which no earlier test reached.
     *
     * @author Ruddy Araujo Ramirez (12/5/2026)
     * @see PetStore#soldPetItem(animals.petstore.pet.Pet)
     */
    @Test
    @DisplayName("Sale of Pet Not In Store Exception Test")
    public void petNotInStoreSaleExceptionTest(){
        Dog notInStore = new Dog(AnimalType.WILD, Skin.HAIR, Gender.FEMALE, Breed.GERMAN_SHEPARD, new BigDecimal(0),
                0);

        String expectedMess = "The Pet is not part of the pet store!!";

        Exception exception = assertThrows(PetNotFoundSaleException.class, () -> petStore.soldPetItem(notInStore));
        assertEquals(expectedMess,exception.getMessage(), "PetNotFoundSaleException message did not match.");
        assertEquals(9, petStore.getPetsForSale().size(), "Inventory should be unchanged after failed sale");
    }

    @Test
    @DisplayName("Sale of Poodle Remove Item Test")
    public void poodleSoldTest() throws DuplicatePetStoreRecordException, PetNotFoundSaleException {
        int inventorySize = petStore.getPetsForSale().size() - 1;
        Dog poodle = new Dog(AnimalType.DOMESTIC, Skin.FUR, Gender.MALE, Breed.POODLE,
                new BigDecimal("650.00"), 1);

        // Validation
        petStore.soldPetItem(poodle);
        assertEquals(inventorySize, petStore.getPetsForSale().size(), "Expected inventory does not match actual");
    }

    @Test
    @DisplayName("Poodle Duplicate Record Exception Test")
    public void poodleDupRecordExceptionTest() {
        petStore.addPetInventoryItem(new Dog(AnimalType.DOMESTIC, Skin.FUR, Gender.MALE, Breed.POODLE,
                new BigDecimal("650.00"), 1));
        Dog poodle = new Dog(AnimalType.DOMESTIC, Skin.FUR, Gender.MALE, Breed.POODLE,
                new BigDecimal("650.00"), 1);

        // Validation
        String expectedMessage = "Duplicate Dog record store id [1]";
        Exception exception = assertThrows(DuplicatePetStoreRecordException.class, () ->{
            petStore.soldPetItem(poodle);});
        assertEquals(expectedMessage, exception.getMessage(), "DuplicateRecordExceptionTest was NOT encountered!");

    }

    @Test
    @DisplayName("Sale of Sphynx Remove Item Test")
    public void sphynxSoldTest() throws DuplicatePetStoreRecordException, PetNotFoundSaleException {
        int inventorySize = petStore.getPetsForSale().size() - 1;

        Cat sphynx = new Cat(AnimalType.DOMESTIC, Skin.UNKNOWN, Gender.FEMALE, Breed.SPHYNX,
                new BigDecimal("100.00"),2);
        Cat removedItem = (Cat) petStore.soldPetItem(sphynx);

        // Validation
        assertEquals(inventorySize, petStore.getPetsForSale().size(), "Expected inventory does not match actual");
        assertEquals(sphynx.getPetStoreId(), removedItem.getPetStoreId(), "The cat items are identical");
    }

    /**
     * Limitations to test factory as it does not instantiate before all
     * @return list of {@link DynamicNode} that contains the test results
     * @throws DuplicatePetStoreRecordException if duplicate pet record is found
     * @throws PetNotFoundSaleException if pet is not found
     */
    @TestFactory
    @DisplayName("Sale of Sphynx Remove Item Test2")
    public Stream<DynamicNode> sphynxSoldTest2() throws DuplicatePetStoreRecordException, PetNotFoundSaleException {
        int inventorySize = petStore.getPetsForSale().size() - 1;

        Cat sphynx = new Cat(AnimalType.DOMESTIC, Skin.UNKNOWN, Gender.FEMALE, Breed.SPHYNX,
                new BigDecimal("100.00"),2);
        Cat removedItem = (Cat) petStore.soldPetItem(sphynx);

        // Validation
        List<DynamicNode> nodes = new ArrayList<>();
        List<DynamicTest> dynamicTests = Arrays.asList(
                dynamicTest("Inventory Check Size Test ", () -> assertEquals(inventorySize,
                        petStore.getPetsForSale().size())),
                dynamicTest("The cat objects match ", () -> assertEquals(sphynx.toString(),
                        removedItem.toString()))
        );
        nodes.add(dynamicContainer("Cat Item 2 Test", dynamicTests));//dynamicNode("", dynamicContainers);

        return nodes.stream();
    }

    /**
     * Verifies that selling a bird removes it from the inventory and returns it.
     * <p>
     * Sells the Blue Jay (pet store id 5) and checks that the inventory shrinks
     * by one and that the returned bird has the same pet store id.
     * Covers the {@code Bird} branch of {@code soldPetItem}, the successful
     * path of {@code identifySoldBirdFromInventory} and the bird case of
     * {@code removePetFromInventoryByPetId}.
     *
     * @throws DuplicatePetStoreRecordException if a duplicate bird record is found
     * @throws PetNotFoundSaleException if the bird is not part of the pet store
     */
    @Test
    @DisplayName("Selling of Blue Jay Remove Item Test")
    public void blueJaySoldTest() throws DuplicatePetStoreRecordException, PetNotFoundSaleException{
        int inventorySize = petStore.getPetsForSale().size() - 1;
        Bird blueJay = new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.FEMALE, Breed.BLUE_JAY,
                new BigDecimal("80.00"),5);
        Bird removeItem = (Bird) petStore.soldPetItem(blueJay);
        assertEquals(inventorySize, petStore.getPetsForSale().size(), "Expected inventory does not match actual");
        assertEquals(blueJay.getPetStoreId(), removeItem.getPetStoreId(), "Returned bird id does not match the sold bird");
    }

    /**
     * Verifies that selling a bird only removes that bird.
     * <p>
     * Counts dogs, cats and birds before and after the sale: the dog and cat
     * counts must be unchanged and the bird count must drop by exactly one.
     * Guards the list rebuild in {@code removePetFromInventoryByPetId}.
     *
     * @throws DuplicatePetStoreRecordException if a duplicate bird record is found
     * @throws PetNotFoundSaleException if the bird is not part of the pet store
     */
    @Test
    @DisplayName("Sale of Bird Keeps Other Pets Test")
    public void birdSaleKeepsOtherPetsTest() throws DuplicatePetStoreRecordException, PetNotFoundSaleException {

        long dogsBefore  = petStore.getPetsForSale().stream().filter(p -> p instanceof Dog).count();
        long catsBefore  = petStore.getPetsForSale().stream().filter(p -> p instanceof Cat).count();
        long birdsBefore = petStore.getPetsForSale().stream().filter(p -> p instanceof Bird).count();

        Bird blueJay = new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.FEMALE, Breed.BLUE_JAY,
                new BigDecimal("80.00"),5);
        petStore.soldPetItem(blueJay);

        long dogsAfter  = petStore.getPetsForSale().stream().filter(p -> p instanceof Dog).count();
        long catsAfter  = petStore.getPetsForSale().stream().filter(p -> p instanceof Cat).count();
        long birdsAfter = petStore.getPetsForSale().stream().filter(p -> p instanceof Bird).count();

        assertEquals(dogsBefore,  dogsAfter,  "Dogs were lost in a bird sale");
        assertEquals(catsBefore,  catsAfter,  "Cats were lost in a bird sale");
        assertEquals(birdsBefore - 1, birdsAfter, "Exactly one bird should be removed");
    }

    /**
     * Verifies that selling a bird whose pet store id is duplicated in the
     * inventory fails.
     * <p>
     * Uses {@code initAddDuplicateItem} on a new {@link PetStore} to add a second
     * Blue Jay with id 5. {@code soldPetItem} must throw a
     * {@link DuplicatePetStoreRecordException} with the expected message, and the
     * inventory must remain unchanged. Also covers {@code initAddDuplicateItem}
     * and the duplicate path of {@code identifySoldBirdFromInventory}.
     */
    @Test
    @DisplayName("Blue Jay Duplicate Record Exception Test")
    public void blueJayDupRecordExceptionTest() {
        PetStore store = new PetStore();                       // new store, not the shared one
        Bird duplicate = new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.FEMALE, Breed.BLUE_JAY,
                new BigDecimal("80.00"), 5);
        store.initAddDuplicateItem(duplicate);                 // init() + a second Blue Jay, id 5
        int sizeBefore = store.getPetsForSale().size();
        Exception exception = assertThrows(DuplicatePetStoreRecordException.class,
                () -> store.soldPetItem(duplicate));
        assertEquals("Duplicate Bird record store id [5]", exception.getMessage(), "Duplicate bird message did not match");
        assertEquals(sizeBefore, store.getPetsForSale().size(), "Inventory should be unchanged after a failed sale");
    }

    /**
     * Verifies that selling a bird that is not in the inventory fails.
     * <p>
     * A bird with pet store id 7 matches no stocked bird. The match count is 0
     * instead of 1, so {@code identifySoldBirdFromInventory} throws a
     * {@link DuplicatePetStoreRecordException}, which is the existing behavior
     * for any count other than one. The inventory must remain unchanged.
     */
    @Test
    @DisplayName("Sale of Bird Not In Inventory Exception Test")
    public void birdNotInInventoryExceptionTest() {
        int sizeBefore = petStore.getPetsForSale().size();
        Bird missing = new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.MALE, Breed.ROBIN,
                new BigDecimal("60.00"), 7);
        Exception exception = assertThrows(DuplicatePetStoreRecordException.class, () -> petStore.soldPetItem(missing));
        assertEquals("Duplicate Bird record store id [7]", exception.getMessage(), "Exception message did not match");
        assertEquals(sizeBefore, petStore.getPetsForSale().size(), "Inventory should be unchanged after a failed sale");
    }


    /**
     * Example of parameterized test
     * @param number to be tested
     */
    @ParameterizedTest
    @ValueSource(ints = {2, 4, 6, -10, 128, Integer.MIN_VALUE}) // six numbers
    void isNumberEven(int number)
    {
        assertTrue(Numbers.isEven(number));
    }

}