package animals.petstore.pet.types;

import animals.AnimalType;
import animals.petstore.pet.Pet;
import animals.petstore.pet.attributes.Breed;
import animals.petstore.pet.attributes.Gender;
import animals.petstore.pet.attributes.PetType;
import animals.petstore.pet.attributes.Skin;
import java.math.BigDecimal;

/**
 * A bird that can be sold in the pet store.
 * <p>
 * Extends {@link Pet} and implements {@link PetImpl}. A bird always has
 * {@link PetType#BIRD} as its pet type and, by default, two legs.
 */
public class Bird extends Pet implements PetImpl{
    /** Number of legs the bird has (2 by default). */
    private int numberOfLegs;

    /** The {@link Breed} of the bird. */
    private Breed breed;

    /**
     * Full constructor. All other constructors chain to this one.
     *
     * @param animalType the {@link AnimalType} (domestic or wild)
     * @param skinType   the {@link Skin} covering the bird
     * @param gender     the {@link Gender} of the bird
     * @param breed      the {@link Breed} of the bird
     * @param cost       the cost of the bird
     * @param petStoreId the pet store id (0 means not registered in the store)
     */
    public Bird(AnimalType animalType, Skin skinType, Gender gender, Breed breed, BigDecimal cost, int petStoreId){
        super(PetType.BIRD, cost, gender, petStoreId);
        this.skinType = skinType;
        this.animalType = animalType;
        this.numberOfLegs = 2;
        this.breed = breed;
    }

    /**
     * Constructor for a bird that is not yet registered in the pet store.
     * The pet store id defaults to 0.
     *
     * @param animalType the {@link AnimalType} (domestic or wild)
     * @param skinType   the {@link Skin} covering the bird
     * @param gender     the {@link Gender} of the bird
     * @param breed      the {@link Breed} of the bird
     * @param cost       the cost of the bird
     */
    public Bird(AnimalType animalType, Skin skinType, Gender gender, Breed breed, BigDecimal cost){
        this(animalType, skinType, gender, breed, cost, 0);
    }

    /**
     * Constructor for a bird with no cost and no pet store id.
     * The cost defaults to 0 and the pet store id defaults to 0.
     *
     * @param animalType the {@link AnimalType} (domestic or wild)
     * @param skinType   the {@link Skin} covering the bird
     * @param gender     the {@link Gender} of the bird
     * @param breed      the {@link Breed} of the bird
     */
    public Bird(AnimalType animalType, Skin skinType, Gender gender, Breed breed){
        this(animalType, skinType, gender, breed, new BigDecimal(0));
    }

    /**
     * Tells whether the bird is hypoallergenic, based on its skin type.
     * Reuses {@link Pet#petHypoallergenic(Skin)} and rewords the message
     * to refer to the bird.
     *
     * @return a message that says if the bird is hypoallergenic
     */
    public String dogHypoallergenic(){
        return super.petHypoallergenic(this.skinType).replaceAll("pet", "big");
    }

    /**
     * Gets the sound the bird makes, which depends on its {@link AnimalType}.
     * <ul>
     *   <li>{@code DOMESTIC}: "tweet! tweet!"</li>
     *   <li>{@code WILD}: "caw! caw!"</li>
     *   <li>any other type: the default sound of {@link PetType#BIRD}</li>
     * </ul>
     *
     * @return a message describing the sound the bird makes
     */
    public String speak(){
        String language;
        switch (animalType){
            case DOMESTIC:
                language = "The bird goes tweet! tweet!";
                break;
            case WILD:
                language = "The bird goes caw! caw!";
                break;
            default:
                language = "The bird goes " + super.getPetType().speak + "! " + super.getPetType().speak + "!";
        }

        return language;
    }

    /**
     * Builds a message with the number of legs the bird has.
     *
     * @return a message such as "Birds have 2 legs"
     */
    private String numberOfLegs(){
        return "Birds have " + numberOfLegs + " legs";
    }

    /**
     * Gets the number of legs of the bird.
     *
     * @return the number of legs
     */
    public int getNumberOfLegs(){
        return numberOfLegs;
    }

    /**
     * Sets the number of legs of the bird.
     *
     * @param numberOfLegs the new number of legs
     */
    public void setNumberOfLegs(int numberOfLegs){
        this.numberOfLegs = numberOfLegs;
    }

    /**
     * Gets the {@link AnimalType} of the bird.
     *
     * @return the animal type (domestic, wild, etc.)
     */
    public AnimalType getAnimalType(){
        return this.animalType;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Breed getBreed(){
        return this.breed;
    }

    /**
     * Builds a description of the bird: the {@link Pet} details followed by the
     * animal type, breed, hypoallergenic message, sound and number of legs.
     *
     * @return a multi-line description of the bird
     */
    @Override
    public String toString(){
        return super.toString() + "The bird is " + super.animalType + "!\n" +
                "The birds breed is " + this.getBreed() + "!\n" +
                this.dogHypoallergenic() + "!\n" +
                this.speak() + "!\n" +
                this.numberOfLegs();
    }
}